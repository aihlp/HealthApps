package com.medmonitoring

import com.medmonitoring.core.analytics.AnalyticsEngine
import com.medmonitoring.core.domain.model.ActionEvent
import com.medmonitoring.core.domain.model.FindingSeverity
import com.medmonitoring.core.domain.model.Observation
import com.medmonitoring.core.domain.model.TagEntry
import com.medmonitoring.core.domain.model.UserRecord
import com.medmonitoring.program.lisinopril.LisinoprilDefinitions
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.Instant

class LisinoprilAnalyticsTest {
    @Test
    fun adherenceIsCalculatedFromTakenAndMissedRecords() {
        val records = (1..15).map { record("t$it", "taken") } +
            (1..5).map { record("m$it", "missed") }

        val config = LisinoprilDefinitions.analyticsConfig.copy(
            thresholds = LisinoprilDefinitions.analyticsConfig.thresholds.copy(maxFindingCards = 12)
        )
        val analytics = AnalyticsEngine().calculate(records, config)

        assertEquals("75", analytics.dashboardMetrics.first { it.id == "dashboard_adherence" }.value)
        assertEquals("5", analytics.dashboardMetrics.first { it.id == "dashboard_missed_medication" }.value)
        assertEquals("20", analytics.dashboardMetrics.first { it.id == "dashboard_records" }.value)
    }

    @Test
    fun frequencyAnalyticsReturnsMostCommonTagsAsFindings() {
        val records = (1..10).map {
            record(
                id = "r$it",
                status = "taken",
                tags = listOfNotNull(
                    if (it <= 6) TagEntry("symptoms", "headache", "Headache") else null,
                    if (it <= 4) TagEntry("side_effects", "dry_cough", "Dry Cough") else null,
                    if (it <= 5) TagEntry("unhealthy", "poor_sleep", "Poor Sleep") else null
                )
            )
        }

        val config = LisinoprilDefinitions.analyticsConfig.copy(
            thresholds = LisinoprilDefinitions.analyticsConfig.thresholds.copy(maxFindingCards = 12)
        )
        val analytics = AnalyticsEngine().calculate(records, config)

        assertTrue(analytics.findings.any { it.message.contains("Headache appeared in 6 of 10 records.") })
        assertTrue(analytics.findings.any { it.message.contains("Dry Cough appeared in 4 of 10 records.") })
        assertTrue(analytics.findings.any { it.message.contains("Poor Sleep appeared in 5 of 10 records.") })
    }

    @Test
    fun findingsAppearAfterFiveRecordsForLisinopril() {
        val records = (1..5).map {
            record(
                id = "r$it",
                status = if (it == 5) "missed" else "taken",
                tags = if (it <= 3) listOf(TagEntry("symptoms", "headache", "Headache")) else emptyList()
            )
        }

        val analytics = AnalyticsEngine().calculate(records, LisinoprilDefinitions.analyticsConfig)

        assertEquals("5", analytics.dashboardMetrics.first { it.id == "dashboard_records" }.value)
        assertTrue(analytics.findings.isNotEmpty())
        assertTrue(analytics.findings.any { it.message.contains("Headache appeared in 3 of 5 records.") })
    }

    @Test
    fun symptomAndUnhealthyFindingsAreRiskColoredByAnalyticsResult() {
        val records = (1..5).map {
            record(
                id = "r$it",
                status = "taken",
                tags = listOfNotNull(
                    if (it <= 3) TagEntry("symptoms", "headache", "Headache") else null,
                    if (it <= 3) TagEntry("unhealthy", "poor_sleep", "Poor Sleep") else null,
                    if (it <= 3) TagEntry("healthy", "walking", "Walking") else null
                )
            )
        }

        val config = LisinoprilDefinitions.analyticsConfig.copy(
            thresholds = LisinoprilDefinitions.analyticsConfig.thresholds.copy(maxFindingCards = 12)
        )
        val analytics = AnalyticsEngine().calculate(records, config)

        assertEquals(FindingSeverity.Risk, analytics.findings.first { it.sourceRuleId == "frequent_tag_symptoms" }.severity)
        assertEquals(FindingSeverity.Risk, analytics.findings.first { it.sourceRuleId == "frequent_tag_unhealthy" }.severity)
        assertEquals(FindingSeverity.Positive, analytics.findings.first { it.sourceRuleId == "frequent_tag_healthy" }.severity)
    }

    @Test
    fun riskFindingsArePrioritizedBeforeNeutralCards() {
        val records = (1..8).map {
            record(
                id = "r$it",
                status = if (it <= 4) "missed" else "taken",
                sys = if (it <= 4) 140.0 else 124.0,
                tags = listOfNotNull(
                    if (it <= 5) TagEntry("other_medications", "aspirin", "Aspirin") else null,
                    if (it <= 5) TagEntry("symptoms", "headache", "Headache") else null
                )
            )
        }

        val analytics = AnalyticsEngine().calculate(records, LisinoprilDefinitions.analyticsConfig)

        assertEquals(FindingSeverity.Risk, analytics.findings.first().severity)
    }

    @Test
    fun actionComparisonUsesSeverityFromRuleResult() {
        val records = (1..8).map { record("t$it", "taken", sys = 126.0) } +
            (1..8).map { record("m$it", "missed", sys = 138.0) }

        val analytics = AnalyticsEngine().calculate(records, LisinoprilDefinitions.analyticsConfig)

        val comparison = analytics.findings.first { it.sourceRuleId == "sys_by_medication_status" }
        assertEquals(FindingSeverity.Risk, comparison.severity)
    }

    private fun record(
        id: String,
        status: String,
        sys: Double = if (status == "missed") 138.0 else 126.0,
        tags: List<TagEntry> = emptyList()
    ) = UserRecord(
        id = id,
        timestamp = Instant.now(),
        observations = listOf(
            Observation("sys", sys, "mmHg", group = "blood_pressure"),
            Observation("dia", 80.0, "mmHg", group = "blood_pressure"),
            Observation("pulse", 90.0, "bpm")
        ),
        actions = listOf(ActionEvent("medication", "Lisinopril", status, if (status == "taken") 10.0 else null, "mg")),
        tags = tags,
        note = null
    )
}
