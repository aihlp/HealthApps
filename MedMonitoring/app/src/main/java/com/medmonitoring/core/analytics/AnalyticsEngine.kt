package com.medmonitoring.core.analytics

import com.medmonitoring.core.domain.model.*
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.math.abs
import kotlin.math.roundToInt

sealed interface AnalyticsRule {
    val id: String
    fun evaluate(records: List<UserRecord>, config: AnalyticsConfig): List<FindingCardModel>
}

@Singleton
class AnalyticsEngine @Inject constructor() {
    fun calculate(records: List<UserRecord>, config: AnalyticsConfig): AnalyticsState {
        val dashboardMetrics = buildDashboardMetrics(records, config)
        val findings = config.rules
            .flatMap { it.evaluate(records, config) }
            .sortedWith(compareBy<FindingCardModel> { it.severity.priority }.thenBy { it.id })
            .take(config.thresholds.maxFindingCards)
        return AnalyticsState(dashboardMetrics = dashboardMetrics, findings = findings)
    }

    private fun buildDashboardMetrics(records: List<UserRecord>, config: AnalyticsConfig): List<StatisticMetric> {
        val metrics = mutableListOf<StatisticMetric>()
        val medication = config.actions.firstOrNull { it.key == "medication" }
        if (medication != null) {
            val taken = records.countActions(medication.key, "taken")
            val missed = records.countActions(medication.key, "missed")
            val total = taken + missed
            metrics += StatisticMetric(
                id = "dashboard_adherence",
                label = "Adherence",
                value = if (total == 0) "0" else ((taken.toDouble() / total) * 100.0).roundToInt().toString(),
                unit = "%",
                role = StatisticRole.Percent,
                sourceRuleId = "dashboard"
            )
            metrics += StatisticMetric(
                id = "dashboard_missed_medication",
                label = "Missed",
                value = missed.toString(),
                role = StatisticRole.Count,
                sourceRuleId = "dashboard"
            )
        }
        config.metrics.forEach { metric ->
            val average = records.metricValues(metric.key).averageOrNull()
            metrics += StatisticMetric(
                id = "dashboard_avg_${metric.key}",
                label = "Avg ${metric.label}",
                value = if (records.size < config.thresholds.minRecordsForDashboard || average == null) "-" else average.roundToInt().toString(),
                unit = metric.unit,
                role = metric.role,
                sourceRuleId = "dashboard"
            )
        }
        metrics += StatisticMetric(
            id = "dashboard_records",
            label = "Records",
            value = records.size.toString(),
            role = StatisticRole.Count,
            sourceRuleId = "dashboard"
        )
        if (config.dashboardMetricOrder.isEmpty()) return metrics
        val order = config.dashboardMetricOrder.withIndex().associate { it.value to it.index }
        return metrics.sortedBy { order[it.id] ?: Int.MAX_VALUE }
    }
}

data class AverageMetricRule(private val metricKey: String) : AnalyticsRule {
    override val id = "average_$metricKey"

    override fun evaluate(records: List<UserRecord>, config: AnalyticsConfig): List<FindingCardModel> = emptyList()
}

data class CountActionStatusRule(private val actionKey: String, private val status: String) : AnalyticsRule {
    override val id = "count_${actionKey}_$status"

    override fun evaluate(records: List<UserRecord>, config: AnalyticsConfig): List<FindingCardModel> = emptyList()
}

data class AdherenceRule(
    private val actionKey: String,
    private val positiveStatus: String,
    private val negativeStatus: String
) : AnalyticsRule {
    override val id = "adherence_$actionKey"

    override fun evaluate(records: List<UserRecord>, config: AnalyticsConfig): List<FindingCardModel> {
        if (records.size < config.thresholds.minRecordsForFindings) return emptyList()
        val positive = records.countActions(actionKey, positiveStatus)
        val negative = records.countActions(actionKey, negativeStatus)
        val total = positive + negative
        if (total == 0) return emptyList()
        val percent = ((positive.toDouble() / total) * 100.0).roundToInt()
        return listOf(
            FindingCardModel(
                id = id,
                title = "Medication adherence",
                message = "$percent% of medication records were marked as $positiveStatus.",
                metrics = listOf(
                    StatisticMetric("${id}_percent", "Adherence", percent.toString(), "%", StatisticRole.Percent, id),
                    StatisticMetric("${id}_missed", "Missed", negative.toString(), null, StatisticRole.Count, id)
                ),
                basis = "Based on $total medication records.",
                severity = if (negative == 0) FindingSeverity.Positive else FindingSeverity.Risk,
                sourceRuleId = id
            )
        )
    }
}

data class FrequentTagRule(private val groupKey: String) : AnalyticsRule {
    override val id = "frequent_tag_$groupKey"

    override fun evaluate(records: List<UserRecord>, config: AnalyticsConfig): List<FindingCardModel> {
        if (records.size < config.thresholds.minRecordsForFindings) return emptyList()
        val top = records.flatMap { record -> record.tags.filter { it.group == groupKey } }
            .groupingBy { it.label }
            .eachCount()
            .entries
            .filter { it.value >= config.thresholds.minOccurrencesForTag }
            .maxWithOrNull(compareBy<Map.Entry<String, Int>> { it.value }.thenByDescending { it.key })
            ?: return emptyList()
        val groupLabel = config.tagGroups.firstOrNull { it.key == groupKey }?.label ?: groupKey
        return listOf(
            FindingCardModel(
                id = "${id}_${top.key.sanitizeId()}",
                title = "Frequent ${groupLabel.lowercase()}",
                message = "${top.key} appeared in ${top.value} of ${records.size} records.",
                metrics = listOf(StatisticMetric("${id}_count", "Occurrences", top.value.toString(), null, StatisticRole.Count, id)),
                basis = "Based on ${records.size} records.",
                severity = groupKey.tagSeverity(),
                sourceRuleId = id
            )
        )
    }
}

data class FrequentTagCombinationRule(private val groups: List<String>) : AnalyticsRule {
    override val id = "frequent_combination_${groups.joinToString("_")}"

    override fun evaluate(records: List<UserRecord>, config: AnalyticsConfig): List<FindingCardModel> {
        if (records.size < config.thresholds.minRecordsForFindings) return emptyList()
        val combinations = records.flatMap { record ->
            val perGroup = groups.map { group -> record.tags.filter { it.group == group }.map { it.label }.distinct() }
            if (perGroup.any { it.isEmpty() }) emptyList() else perGroup.cartesianProduct().map { it.joinToString(" + ") }
        }
        val top = combinations.groupingBy { it }
            .eachCount()
            .entries
            .filter { it.value >= config.thresholds.minOccurrencesForCombination }
            .maxWithOrNull(compareBy<Map.Entry<String, Int>> { it.value }.thenByDescending { it.key })
            ?: return emptyList()
        return listOf(
            FindingCardModel(
                id = "${id}_${top.key.sanitizeId()}",
                title = "Frequent combination",
                message = "${top.key} appeared together in ${top.value} records.",
                metrics = listOf(StatisticMetric("${id}_count", "Together", top.value.toString(), null, StatisticRole.Count, id)),
                basis = "Based on ${records.size} records.",
                severity = if (groups.any { it.tagSeverity() == FindingSeverity.Risk }) FindingSeverity.Risk else FindingSeverity.Neutral,
                sourceRuleId = id
            )
        )
    }
}

data class MetricByTagRule(private val metricKey: String, private val tagGroupKey: String) : AnalyticsRule {
    override val id = "${metricKey}_by_$tagGroupKey"

    override fun evaluate(records: List<UserRecord>, config: AnalyticsConfig): List<FindingCardModel> {
        if (records.size < config.thresholds.minRecordsForFindings) return emptyList()
        val metric = config.metrics.firstOrNull { it.key == metricKey } ?: return emptyList()
        val tagged = records.filter { record -> record.tags.any { it.group == tagGroupKey } }.metricValues(metricKey)
        val untagged = records.filter { record -> record.tags.none { it.group == tagGroupKey } }.metricValues(metricKey)
        if (tagged.size < config.thresholds.minGroupSizeForComparison || untagged.size < config.thresholds.minGroupSizeForComparison) return emptyList()
        return comparisonFinding(
            id = id,
            title = "${metric.label} with ${tagGroupKey.replace('_', ' ')}",
            leftLabel = "Tagged",
            rightLabel = "Other",
            leftAverage = tagged.average(),
            rightAverage = untagged.average(),
            unit = metric.unit,
            config = config,
            basis = "Based on ${tagged.size} tagged and ${untagged.size} other records."
        )
    }
}

data class MetricByActionStatusRule(
    private val metricKey: String,
    private val actionKey: String,
    private val statuses: List<String>
) : AnalyticsRule {
    override val id = "${metricKey}_by_${actionKey}_status"

    override fun evaluate(records: List<UserRecord>, config: AnalyticsConfig): List<FindingCardModel> {
        if (records.size < config.thresholds.minRecordsForFindings || statuses.size < 2) return emptyList()
        val metric = config.metrics.firstOrNull { it.key == metricKey } ?: return emptyList()
        val leftStatus = statuses[0]
        val rightStatus = statuses[1]
        val left = records.filter { it.hasActionStatus(actionKey, leftStatus) }.metricValues(metricKey)
        val right = records.filter { it.hasActionStatus(actionKey, rightStatus) }.metricValues(metricKey)
        if (left.size < config.thresholds.minGroupSizeForComparison || right.size < config.thresholds.minGroupSizeForComparison) return emptyList()
        return comparisonFinding(
            id = id,
            title = "${metric.label}: $rightStatus vs $leftStatus",
            leftLabel = leftStatus.replaceFirstChar { it.uppercase() },
            rightLabel = rightStatus.replaceFirstChar { it.uppercase() },
            leftAverage = left.average(),
            rightAverage = right.average(),
            unit = metric.unit,
            config = config,
            basis = "Based on ${left.size} $leftStatus and ${right.size} $rightStatus records."
        )
    }
}

data class ExtremeValueRule(private val metricKey: String, private val mode: String) : AnalyticsRule {
    override val id = "${mode}_$metricKey"

    override fun evaluate(records: List<UserRecord>, config: AnalyticsConfig): List<FindingCardModel> {
        if (records.size < config.thresholds.minRecordsForFindings) return emptyList()
        val metric = config.metrics.firstOrNull { it.key == metricKey } ?: return emptyList()
        val values = records.mapNotNull { record -> record.observation(metricKey)?.let { record to it } }
        val selected = when (mode) {
            "lowest" -> values.minByOrNull { it.second.value }
            else -> values.maxByOrNull { it.second.value }
        } ?: return emptyList()
        val value = selected.second.value.roundToInt()
        val label = if (mode == "lowest") "Lowest" else "Highest"
        return listOf(
            FindingCardModel(
                id = id,
                title = "$label ${metric.label} recorded",
                message = "$label ${metric.label} was $value ${metric.unit}.",
                metrics = listOf(StatisticMetric("${id}_value", metric.label, value.toString(), metric.unit, metric.role, id)),
                basis = "Based on ${records.size} records.",
                severity = if (mode == "highest") FindingSeverity.Risk else FindingSeverity.Neutral,
                sourceRuleId = id
            )
        )
    }
}

private fun comparisonFinding(
    id: String,
    title: String,
    leftLabel: String,
    rightLabel: String,
    leftAverage: Double,
    rightAverage: Double,
    unit: String,
    config: AnalyticsConfig,
    basis: String
): List<FindingCardModel> {
    val absoluteDifference = abs(rightAverage - leftAverage)
    val percentDifference = if (leftAverage == 0.0) 0.0 else (absoluteDifference / leftAverage) * 100.0
    val metricKey = id.substringBefore("_by_")
    val meaningfulDifference = config.metrics.firstOrNull { it.key == metricKey }?.meaningfulDifference ?: 0.0
    if (absoluteDifference < meaningfulDifference && percentDifference < config.thresholds.minDifferencePercent) return emptyList()
    val rightRounded = rightAverage.roundToInt()
    val leftRounded = leftAverage.roundToInt()
    return listOf(
        FindingCardModel(
            id = id,
            title = title,
            message = "$rightLabel average was $rightRounded $unit vs $leftRounded $unit for $leftLabel.",
            metrics = listOf(
                StatisticMetric("${id}_right", rightLabel, rightRounded.toString(), unit, StatisticRole.Primary, id),
                StatisticMetric("${id}_left", leftLabel, leftRounded.toString(), unit, StatisticRole.Primary, id)
            ),
            basis = basis,
            severity = if (rightAverage > leftAverage) FindingSeverity.Risk else FindingSeverity.Positive,
            sourceRuleId = id
        )
    )
}

private fun UserRecord.observation(metricKey: String): Observation? = observations.firstOrNull { it.key == metricKey }

private fun UserRecord.hasActionStatus(actionKey: String, status: String): Boolean {
    return actions.any { it.key == actionKey && it.status.equals(status, ignoreCase = true) }
}

private fun List<UserRecord>.metricValues(metricKey: String): List<Double> {
    return mapNotNull { it.observation(metricKey)?.value }
}

private fun List<UserRecord>.countActions(actionKey: String, status: String): Int {
    return count { it.hasActionStatus(actionKey, status) }
}

private fun List<Double>.averageOrNull(): Double? = if (isEmpty()) null else average()

private fun List<List<String>>.cartesianProduct(): List<List<String>> {
    return fold(listOf(emptyList())) { acc, values -> acc.flatMap { prefix -> values.map { prefix + it } } }
}

private fun String.sanitizeId(): String {
    return lowercase().replace(Regex("[^a-z0-9]+"), "_").trim('_')
}

private val FindingSeverity.priority: Int
    get() = when (this) {
        FindingSeverity.Risk -> 0
        FindingSeverity.Positive -> 1
        FindingSeverity.Neutral -> 2
    }

private fun String.tagSeverity(): FindingSeverity {
    return when (this) {
        "healthy" -> FindingSeverity.Positive
        "unhealthy", "symptoms" -> FindingSeverity.Risk
        else -> FindingSeverity.Neutral
    }
}
