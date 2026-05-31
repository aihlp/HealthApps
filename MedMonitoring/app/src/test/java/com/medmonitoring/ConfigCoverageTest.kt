package com.medmonitoring

import com.medmonitoring.core.config.ConfigRegistry
import com.medmonitoring.core.config.ConfigAudit
import com.medmonitoring.core.config.ConfigStrictMode
import com.medmonitoring.core.domain.model.*
import com.medmonitoring.program.lisinopril.LisinoprilDefinitions
import org.junit.Assert.*
import org.junit.Test
import java.io.File

class ConfigCoverageTest {
    private val program = LisinoprilDefinitions.program
    private val ui = LisinoprilDefinitions.ui

    @Test
    fun configAuditHasNoErrors() {
        assertEquals(emptyList<String>(), ConfigAudit.validate(program, ui))
    }

    @Test
    fun everyUiWidgetExistsInRendererRegistry() {
        ui.recordScreenBlocks.forEach {
            assertTrue("Missing record renderer for $it", ConfigRegistry.recordWidgetRenderers.contains(it))
        }
        ui.statisticsScreenBlocks.forEach {
            assertTrue("Missing statistics renderer for $it", ConfigRegistry.statisticsWidgetRenderers.contains(it))
        }
    }

    @Test
    fun tagGroupsAreFullyDeclaredAndSupportOtherPolicy() {
        assertTrue(program.tagGroups.isNotEmpty())
        program.tagGroups.forEach { group ->
            assertTrue(group.id.isNotBlank())
            assertTrue(group.title.isNotBlank())
            assertNotNull(group.tags)
            assertTrue("Every MVP tag group must enable Other", group.otherEnabled)
        }
    }

    @Test
    fun analyticsSettingsDataActionsAndReminderTypesHaveRenderers() {
        program.analyticsRules.forEach {
            assertTrue("Missing analytics renderer for ${it.id}", ConfigRegistry.analyticsRuleRenderers.contains(it.id))
        }
        ui.settingsSections.forEach {
            assertTrue("Missing settings renderer for $it", ConfigRegistry.settingsSectionRenderers.contains(it))
        }
        program.dataActions.forEach {
            assertTrue("Missing data action renderer for ${it.type}", ConfigRegistry.dataActionRenderers.contains(it.type))
        }
        program.reminderTypes.forEach {
            assertTrue("Reminder type id is required", it.id.isNotBlank())
            assertTrue("Reminder type label is required", it.label.isNotBlank())
        }
    }

    @Test
    fun inputBlocksAndFactFieldsHaveRawEventMappings() {
        val inputBlocks = ui.recordScreenBlocks.filter {
            it in setOf(
                WidgetType.DateTimeWidget,
                WidgetType.MedicationStatusWidget,
                WidgetType.DoseWidget,
                WidgetType.BloodPressureWidget,
                WidgetType.PulseWidget,
                WidgetType.BloodPressurePulseWidget,
                WidgetType.TagGroupsWidget,
                WidgetType.NoteWidget
            )
        }
        inputBlocks.forEach {
            assertTrue("Missing RawEvent mapper for $it", ConfigRegistry.inputBlockRawEventMappers.contains(it))
        }
        program.recordSchema.forEach {
            assertTrue("Missing Fact field mapping for $it", ConfigRegistry.factFieldMappings.contains(it))
        }
        assertEquals("Schema must cover all required record fields", RecordField.entries.toSet(), program.recordSchema.toSet())
    }

    @Test
    fun metricsComeFromProgramDefinition() {
        assertEquals(
            setOf(MetricType.BLOOD_PRESSURE, MetricType.PULSE, MetricType.MEDICATION_ADHERENCE),
            program.metrics.toSet()
        )
        assertTrue(program.metricComponents.map { it.id }.containsAll(listOf("systolic", "diastolic", "pulse", "dose")))
    }

    @Test
    fun strictModeFailsForUndeclaredElementsInDebug() {
        ConfigStrictMode.isDebug = true
        val uiWithoutDetails = ui.copy(statisticsScreenBlocks = listOf(WidgetType.AnalyticsSummaryWidget, WidgetType.HistoryWidget))
        assertThrows(IllegalStateException::class.java) {
            ConfigStrictMode.assertStatisticsWidgetAllowed(uiWithoutDetails, WidgetType.AnalyticsDetailsWidget)
        }
        val programWithoutSideEffects = program.copy(tagGroups = program.tagGroups.filterNot { it.id == "side_effects" })
        assertThrows(IllegalStateException::class.java) {
            ConfigStrictMode.assertTagGroupAllowed(programWithoutSideEffects, "side_effects")
        }
        val uiWithoutReminders = ui.copy(settingsSections = ui.settingsSections.filterNot { it == SettingsSectionType.RemindersSection })
        assertThrows(IllegalStateException::class.java) {
            ConfigStrictMode.assertSettingsSectionAllowed(uiWithoutReminders, SettingsSectionType.RemindersSection)
        }
    }

    @Test
    fun removingRemindersSectionRemovesSettingsRendererWithoutHardcode() {
        val uiWithoutReminders = ui.copy(settingsSections = ui.settingsSections.filterNot { it == SettingsSectionType.RemindersSection })

        assertFalse(uiWithoutReminders.settingsSections.contains(SettingsSectionType.RemindersSection))
        assertEquals(emptyList<String>(), ConfigAudit.validate(program, uiWithoutReminders))
        ConfigStrictMode.isDebug = true
        assertThrows(IllegalStateException::class.java) {
            ConfigStrictMode.assertSettingsSectionAllowed(uiWithoutReminders, SettingsSectionType.RemindersSection)
        }
    }

    @Test
    fun removingAnalyticsDetailsWidgetRemovesStatisticsRendererWithoutHardcode() {
        val uiWithoutDetails = ui.copy(statisticsScreenBlocks = ui.statisticsScreenBlocks.filterNot { it == WidgetType.AnalyticsDetailsWidget })

        assertFalse(uiWithoutDetails.statisticsScreenBlocks.contains(WidgetType.AnalyticsDetailsWidget))
        assertTrue(uiWithoutDetails.statisticsScreenBlocks.contains(WidgetType.AnalyticsSummaryWidget))
        assertEquals(emptyList<String>(), ConfigAudit.validate(program, uiWithoutDetails))
        ConfigStrictMode.isDebug = true
        assertThrows(IllegalStateException::class.java) {
            ConfigStrictMode.assertStatisticsWidgetAllowed(uiWithoutDetails, WidgetType.AnalyticsDetailsWidget)
        }
    }

    @Test
    fun removingSideEffectsTagGroupRemovesRecordHistoryAndCustomTagCreationPath() {
        val programWithoutSideEffects = program.copy(tagGroups = program.tagGroups.filterNot { it.id == "side_effects" })

        assertFalse(programWithoutSideEffects.tagGroups.any { it.id == "side_effects" })
        assertEquals(emptyList<String>(), ConfigAudit.validate(programWithoutSideEffects, ui))
        ConfigStrictMode.isDebug = true
        assertThrows(IllegalStateException::class.java) {
            ConfigStrictMode.assertTagGroupAllowed(programWithoutSideEffects, "side_effects")
        }
    }

    @Test
    fun unknownWidgetFailsConfigCoverageAndIsHiddenInReleaseStrictMode() {
        val uiWithWrongStatisticsWidget = ui.copy(statisticsScreenBlocks = ui.statisticsScreenBlocks + WidgetType.SaveButtonWidget)

        assertTrue(ConfigAudit.validate(program, uiWithWrongStatisticsWidget).any { it.contains("Missing statistics renderer") })
        ConfigStrictMode.isDebug = true
        assertThrows(IllegalStateException::class.java) {
            ConfigStrictMode.assertStatisticsWidgetAllowed(ui, WidgetType.SaveButtonWidget)
        }
        ConfigStrictMode.isDebug = false
        val releaseLogs = mutableListOf<String>()
        ConfigStrictMode.localLogger = { releaseLogs += it }
        assertFalse(ConfigStrictMode.assertStatisticsWidgetAllowed(ui, WidgetType.SaveButtonWidget))
        assertTrue(releaseLogs.any { it.contains("not declared") })
        ConfigStrictMode.isDebug = true
        ConfigStrictMode.localLogger = {}
    }

    @Test
    fun invalidTagGroupFailsConfigCoverage() {
        val invalidProgram = program.copy(
            tagGroups = program.tagGroups + TagGroupDefinition(
                id = "fake",
                title = "",
                icon = "fake",
                colorRole = TagColorRole.Neutral,
                tags = emptyList(),
                otherEnabled = true
            )
        )

        val errors = ConfigAudit.validate(invalidProgram, ui)
        assertTrue(errors.any { it.contains("blank title") })
        assertTrue(errors.any { it.contains("no chips") })
    }

    @Test
    fun analyticsRuleWithoutRendererFailsConfigCoverage() {
        val invalidProgram = program.copy(
            analyticsRules = program.analyticsRules + AnalyticsRuleDefinition("fake_rule", "Fake Rule")
        )

        assertTrue(ConfigAudit.validate(invalidProgram, ui).any { it.contains("Missing analytics renderer: fake_rule") })
    }

    @Test
    fun userUiDoesNotContainForbiddenPlatformLabels() {
        val uiSource = File("src/main/java/com/medmonitoring/app/MainActivity.kt").readText()
        val forbidden = listOf(
            "Program Selector",
            "Disease Selector",
            "Diabetes",
            "Hypertension",
            "Pregnancy",
            "Multi-program",
            "SourceType",
            "MANUAL",
            "BLE",
            "HEALTH_CONNECT",
            "CSV_IMPORT",
            "Raw event",
            "RawEvent",
            "Fact id",
            "FactId",
            "Confidence"
        )
        forbidden.forEach {
            assertFalse("Forbidden UI label found: $it", uiSource.contains(it))
        }
    }
}
