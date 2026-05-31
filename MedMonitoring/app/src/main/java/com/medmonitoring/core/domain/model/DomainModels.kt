package com.medmonitoring.core.domain.model

import com.medmonitoring.core.analytics.AnalyticsRule
import java.time.Instant

enum class SourceType { MANUAL }
enum class MedicationStatus { TAKEN, MISSED }
enum class MetricType { BLOOD_PRESSURE, PULSE, MEDICATION_ADHERENCE }
enum class WidgetType {
    GraphWidget,
    DateTimeWidget,
    MedicationStatusWidget,
    DoseWidget,
    BloodPressureWidget,
    PulseWidget,
    BloodPressurePulseWidget,
    TagGroupsWidget,
    NoteWidget,
    SaveButtonWidget,
    AnalyticsSummaryWidget,
    AnalyticsDetailsWidget,
    HistoryWidget
}
enum class SettingsSectionType {
    DevicesSection,
    HealthConnectSection,
    UnitsSection,
    RemindersSection,
    DataExportImportSection,
    AboutSection
}
enum class RecordField {
    Id,
    Timestamp,
    MedicationName,
    MedicationStatus,
    DoseValue,
    DoseUnit,
    Systolic,
    Diastolic,
    Pulse,
    HealthyTags,
    UnhealthyTags,
    SymptomTags,
    OtherMedicationTags,
    SideEffectTags,
    CustomTags,
    Note,
    CreatedAt,
    UpdatedAt
}
enum class DataActionType {
    ExportCsv,
    ImportCsv
}
enum class TagColorRole {
    Healthy,
    Unhealthy,
    Symptom,
    Medication,
    Neutral
}
enum class GraphSeriesType {
    Line,
    Bar,
    PointOrLine,
    EventMarker
}
enum class AxisScaleStrategy {
    FromZero,
    DataRange,
    PaddedDataRange,
    FixedRange,
    PerMetricAxis,
    LogScale
}

data class MetricComponent(
    val id: String,
    val label: String,
    val unit: String
)

data class TagGroupDefinition(
    val id: String,
    val title: String,
    val icon: String,
    val colorRole: TagColorRole,
    val colorHex: String,
    val tags: List<String>,
    val otherEnabled: Boolean
)

data class GraphSeriesDefinition(
    val metricId: String,
    val label: String,
    val type: GraphSeriesType
)

data class GraphDefinition(
    val metrics: List<String>,
    val series: List<GraphSeriesDefinition>,
    val yAxisStrategy: AxisScaleStrategy = AxisScaleStrategy.PaddedDataRange,
    val minPadding: Int = 10,
    val maxPadding: Int = 10,
    val visibleRecordCount: Int = 7,
    val recordSlotWidthDp: Int = 64,
    val horizontalPastScroll: Boolean,
    val showGrid: Boolean,
    val showAxisLabels: Boolean,
    val showLegend: Boolean,
    val showTapMarker: Boolean,
    val showValueLabels: Boolean = true,
    val eventMarkerSizeDp: Int = 20,
    val eventLaneGapDp: Int = 2,
    val pulseBarsInBackground: Boolean = true
)

data class SaveActionDefinition(
    val previewPattern: String,
    val fallbackText: String
)

data class RecordBlockDefinition(
    val type: WidgetType,
    val configId: String = type.name
)

data class AnalyticsRuleDefinition(
    val id: String,
    val label: String
)

enum class StatisticRole {
    Primary,
    Secondary,
    Count,
    Percent
}

data class MetricConfig(
    val key: String,
    val label: String,
    val unit: String,
    val role: StatisticRole = StatisticRole.Secondary,
    val meaningfulDifference: Double? = null
)

data class ActionConfig(
    val key: String,
    val statuses: List<String>
)

data class TagGroupConfig(
    val key: String,
    val label: String
)

data class AnalyticsThresholds(
    val minRecordsForDashboard: Int = 3,
    val minRecordsForFindings: Int = 7,
    val minOccurrencesForTag: Int = 3,
    val minOccurrencesForCombination: Int = 3,
    val minGroupSizeForComparison: Int = 3,
    val minDifferencePercent: Double = 8.0,
    val maxFindingCards: Int = 50
)

data class AnalyticsConfig(
    val metrics: List<MetricConfig>,
    val actions: List<ActionConfig>,
    val tagGroups: List<TagGroupConfig>,
    val rules: List<AnalyticsRule>,
    val dashboardMetricOrder: List<String> = emptyList(),
    val thresholds: AnalyticsThresholds = AnalyticsThresholds()
)

data class ReminderTypeDefinition(
    val id: String,
    val label: String
)

data class DataActionDefinition(
    val type: DataActionType,
    val label: String
)

data class LisinoprilProgramDefinition(
    val programId: String,
    val displayName: String,
    val medicationName: String,
    val defaultDose: Double,
    val metrics: List<MetricType>,
    val metricComponents: List<MetricComponent>,
    val recordSchema: List<RecordField>,
    val tagGroups: List<TagGroupDefinition>,
    val recordScreenBlocks: List<WidgetType>,
    val statisticsScreenBlocks: List<WidgetType>,
    val settingsSections: List<SettingsSectionType>,
    val analyticsRules: List<AnalyticsRuleDefinition>,
    val reminderTypes: List<ReminderTypeDefinition>,
    val dataActions: List<DataActionDefinition>,
    val graphDefinition: GraphDefinition,
    val saveActionDefinition: SaveActionDefinition
)

data class LisinoprilUiDefinition(
    val recordScreenBlocks: List<WidgetType>,
    val statisticsScreenBlocks: List<WidgetType>,
    val settingsSections: List<SettingsSectionType>,
    val recordBlocks: List<RecordBlockDefinition> = recordScreenBlocks.map { RecordBlockDefinition(it) }
)

data class RawSourceEvent(
    val id: String,
    val sourceType: SourceType,
    val payloadJson: String,
    val capturedAt: Instant,
    val sourceTimestamp: Instant?,
    val schemaVersion: Int,
    val error: String?
)

data class LisinoprilRecord(
    val id: String,
    val timestamp: Instant,
    val medicationName: String,
    val medicationStatus: MedicationStatus,
    val doseValue: Double?,
    val doseUnit: String,
    val systolic: Int?,
    val diastolic: Int?,
    val pulse: Int?,
    val healthyTags: List<String>,
    val unhealthyTags: List<String>,
    val symptomTags: List<String>,
    val otherMedicationTags: List<String>,
    val sideEffectTags: List<String>,
    val customTags: List<String>,
    val note: String?,
    val createdAt: Instant,
    val updatedAt: Instant
)

data class MedicationObservation(
    val record: LisinoprilRecord
)

data class UserRecord(
    val id: String,
    val timestamp: Instant,
    val observations: List<Observation>,
    val actions: List<ActionEvent>,
    val tags: List<TagEntry>,
    val note: String?,
    val metadata: Map<String, String> = emptyMap()
)

data class Observation(
    val key: String,
    val value: Double,
    val unit: String,
    val group: String? = null
)

data class ActionEvent(
    val key: String,
    val name: String,
    val status: String,
    val amount: Double?,
    val unit: String?
)

data class TagEntry(
    val group: String,
    val key: String,
    val label: String
)

data class StatisticMetric(
    val id: String,
    val label: String,
    val value: String,
    val unit: String? = null,
    val role: StatisticRole,
    val sourceRuleId: String
)

data class FindingCardModel(
    val id: String,
    val title: String,
    val message: String,
    val metrics: List<StatisticMetric>,
    val basis: String,
    val severity: FindingSeverity,
    val sourceRuleId: String
)

enum class FindingSeverity {
    Positive,
    Neutral,
    Risk
}

data class AnalyticsState(
    val dashboardMetrics: List<StatisticMetric>,
    val findings: List<FindingCardModel>
)
