package com.medmonitoring.program.lisinopril

import com.medmonitoring.core.analytics.AdherenceRule
import com.medmonitoring.core.analytics.AverageMetricRule
import com.medmonitoring.core.analytics.CountActionStatusRule
import com.medmonitoring.core.analytics.ExtremeValueRule
import com.medmonitoring.core.analytics.FrequentTagCombinationRule
import com.medmonitoring.core.analytics.FrequentTagRule
import com.medmonitoring.core.analytics.MetricByActionStatusRule
import com.medmonitoring.core.analytics.MetricByTagRule
import com.medmonitoring.core.domain.model.*

object LisinoprilDefinitions {
    val program = LisinoprilProgramDefinition(
        programId = "lisinopril-monitor",
        displayName = "Lisinopril Monitor",
        medicationName = "Lisinopril",
        defaultDose = 10.0,
        metrics = listOf(
            MetricType.BLOOD_PRESSURE,
            MetricType.PULSE,
            MetricType.MEDICATION_ADHERENCE
        ),
        metricComponents = listOf(
            MetricComponent("systolic", "SYS", "mmHg"),
            MetricComponent("diastolic", "DIA", "mmHg"),
            MetricComponent("pulse", "Pulse", "bpm"),
            MetricComponent("dose", "Dose", "mg")
        ),
        recordSchema = RecordField.entries,
        tagGroups = listOf(
            TagGroupDefinition(
                id = "healthy",
                title = "Healthy",
                icon = "activity",
                colorRole = TagColorRole.Healthy,
                tags = listOf("Walking", "Cardio", "Stretching", "Good Sleep", "Low Salt Diet", "Breathing Exercises", "Vegetables"),
                otherEnabled = true
            ),
            TagGroupDefinition(
                id = "unhealthy",
                title = "Unhealthy",
                icon = "warning",
                colorRole = TagColorRole.Unhealthy,
                tags = listOf("Alcohol", "Smoking", "Fast Food", "Salt", "Irregular Eating", "Energy Drinks", "Poor Sleep", "Long Sitting"),
                otherEnabled = true
            ),
            TagGroupDefinition(
                id = "symptoms",
                title = "Symptoms / Side effects",
                icon = "symptoms",
                colorRole = TagColorRole.Symptom,
                tags = listOf("Headache", "Dizziness", "Fatigue", "Fast Heartbeat", "Coordination Problems", "Weakness", "Nausea", "Itchy Skin", "Dry Cough", "Swelling"),
                otherEnabled = true
            ),
            TagGroupDefinition(
                id = "other_medications",
                title = "Other Medications",
                icon = "medication",
                colorRole = TagColorRole.Medication,
                tags = listOf("Aspirin", "Statin", "Beta Blocker", "Diuretic", "Calcium Channel Blocker", "Other Medication"),
                otherEnabled = true
            ),
            TagGroupDefinition(
                id = "side_effects",
                title = "Side Effects",
                icon = "symptoms",
                colorRole = TagColorRole.Symptom,
                tags = listOf("Dry Cough", "Dizziness", "Fatigue", "Itchy Skin", "Swelling", "Nausea"),
                otherEnabled = true
            ),
            TagGroupDefinition(
                id = "custom",
                title = "Custom",
                icon = "custom",
                colorRole = TagColorRole.Neutral,
                tags = emptyList(),
                otherEnabled = true
            )
        ),
        recordScreenBlocks = listOf(
            WidgetType.GraphWidget,
            WidgetType.DateTimeWidget,
            WidgetType.MedicationStatusWidget,
            WidgetType.DoseWidget,
            WidgetType.BloodPressureWidget,
            WidgetType.PulseWidget,
            WidgetType.TagGroupsWidget,
            WidgetType.NoteWidget,
            WidgetType.SaveButtonWidget
        ),
        statisticsScreenBlocks = listOf(
            WidgetType.AnalyticsSummaryWidget,
            WidgetType.AnalyticsDetailsWidget,
            WidgetType.HistoryWidget
        ),
        settingsSections = listOf(
            SettingsSectionType.DevicesSection,
            SettingsSectionType.HealthConnectSection,
            SettingsSectionType.UnitsSection,
            SettingsSectionType.RemindersSection,
            SettingsSectionType.DataExportImportSection,
            SettingsSectionType.AboutSection
        ),
        analyticsRules = listOf(
            AnalyticsRuleDefinition("adherence", "Medication adherence"),
            AnalyticsRuleDefinition("averages", "Average blood pressure and pulse"),
            AnalyticsRuleDefinition("frequencies", "Most frequent symptoms and factors"),
            AnalyticsRuleDefinition("missed_sys", "Missed dose blood pressure comparison")
        ),
        reminderTypes = listOf(
            ReminderTypeDefinition("medication", "Medication"),
            ReminderTypeDefinition("measurement", "Measurement"),
            ReminderTypeDefinition("diary", "Diary")
        ),
        dataActions = listOf(
            DataActionDefinition(DataActionType.ExportCsv, "Export CSV"),
            DataActionDefinition(DataActionType.ImportCsv, "Import CSV")
        ),
        graphDefinition = GraphDefinition(
            metrics = listOf("sys", "dia", "pulse"),
            series = listOf(
                GraphSeriesDefinition("sys", "SYS", GraphSeriesType.Line),
                GraphSeriesDefinition("dia", "DIA", GraphSeriesType.Line),
                GraphSeriesDefinition("pulse", "Pulse", GraphSeriesType.Bar),
                GraphSeriesDefinition("medicationStatus", "Medication", GraphSeriesType.EventMarker)
            ),
            yAxisStrategy = AxisScaleStrategy.PaddedDataRange,
            minPadding = 10,
            maxPadding = 10,
            visibleRecordCount = 5,
            recordSlotWidthDp = 92,
            horizontalPastScroll = true,
            showGrid = true,
            showAxisLabels = true,
            showLegend = true,
            showTapMarker = true,
            showValueLabels = true,
            eventMarkerSizeDp = 22,
            eventLaneGapDp = 2,
            pulseBarsInBackground = true
        ),
        saveActionDefinition = SaveActionDefinition(
            previewPattern = "{sys}/{dia} \u2764 {pulse} SAVE",
            fallbackText = "SAVE"
        )
    )

    val ui = LisinoprilUiDefinition(
        recordScreenBlocks = program.recordScreenBlocks,
        statisticsScreenBlocks = program.statisticsScreenBlocks,
        settingsSections = program.settingsSections
    )

    val analyticsConfig = AnalyticsConfig(
        metrics = listOf(
            MetricConfig("sys", "SYS", "mmHg", role = StatisticRole.Primary, meaningfulDifference = 5.0),
            MetricConfig("dia", "DIA", "mmHg", role = StatisticRole.Primary, meaningfulDifference = 3.0),
            MetricConfig("pulse", "Pulse", "bpm", role = StatisticRole.Secondary, meaningfulDifference = 5.0)
        ),
        actions = listOf(
            ActionConfig("medication", statuses = listOf("taken", "missed"))
        ),
        tagGroups = listOf(
            TagGroupConfig("healthy", "Healthy"),
            TagGroupConfig("unhealthy", "Unhealthy"),
            TagGroupConfig("symptoms", "Symptoms"),
            TagGroupConfig("side_effects", "Side Effects"),
            TagGroupConfig("other_medications", "Other Medications"),
            TagGroupConfig("custom", "Custom")
        ),
        rules = listOf(
            AverageMetricRule(metricKey = "sys"),
            AverageMetricRule(metricKey = "dia"),
            AverageMetricRule(metricKey = "pulse"),
            CountActionStatusRule(actionKey = "medication", status = "missed"),
            AdherenceRule(actionKey = "medication", positiveStatus = "taken", negativeStatus = "missed"),
            FrequentTagRule(groupKey = "symptoms"),
            FrequentTagRule(groupKey = "side_effects"),
            FrequentTagRule(groupKey = "healthy"),
            FrequentTagRule(groupKey = "unhealthy"),
            FrequentTagRule(groupKey = "other_medications"),
            FrequentTagCombinationRule(groups = listOf("unhealthy", "symptoms")),
            MetricByTagRule(metricKey = "sys", tagGroupKey = "unhealthy"),
            MetricByActionStatusRule(metricKey = "sys", actionKey = "medication", statuses = listOf("taken", "missed")),
            ExtremeValueRule(metricKey = "sys", mode = "highest"),
            ExtremeValueRule(metricKey = "sys", mode = "lowest"),
            ExtremeValueRule(metricKey = "pulse", mode = "highest")
        ),
        thresholds = AnalyticsThresholds(
            minRecordsForDashboard = 3,
            minRecordsForFindings = 5,
            minOccurrencesForTag = 3,
            minOccurrencesForCombination = 3,
            minGroupSizeForComparison = 2,
            minDifferencePercent = 8.0,
            maxFindingCards = 6
        )
    )
}
