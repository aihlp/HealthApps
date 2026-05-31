package com.medmonitoring.core.config

import com.medmonitoring.core.domain.model.LisinoprilProgramDefinition
import com.medmonitoring.core.domain.model.LisinoprilUiDefinition
import com.medmonitoring.core.domain.model.RecordField
import com.medmonitoring.core.domain.model.WidgetType

object ConfigAudit {
    fun validate(program: LisinoprilProgramDefinition, ui: LisinoprilUiDefinition): List<String> {
        val errors = mutableListOf<String>()
        ui.recordScreenBlocks.forEach {
            if (!ConfigRegistry.recordWidgetRenderers.contains(it)) errors += "Missing record renderer: $it"
        }
        ui.statisticsScreenBlocks.forEach {
            if (!ConfigRegistry.statisticsWidgetRenderers.contains(it)) errors += "Missing statistics renderer: $it"
        }
        ui.settingsSections.forEach {
            if (!ConfigRegistry.settingsSectionRenderers.contains(it)) errors += "Missing settings section renderer: $it"
        }
        program.tagGroups.forEach {
            if (it.id.isBlank()) errors += "Tag group has blank id"
            if (it.title.isBlank()) errors += "Tag group has blank title: ${it.id}"
            if (!it.colorHex.matches(Regex("^#[0-9A-Fa-f]{6}([0-9A-Fa-f]{2})?$"))) errors += "Tag group has invalid color: ${it.id}"
            if (it.tags.isEmpty() && it.id != "custom") errors += "Tag group has no chips: ${it.id}"
        }
        ui.recordBlocks.forEach {
            if (!ui.recordScreenBlocks.contains(it.type)) errors += "Record block ${it.type} is not declared in recordScreenBlocks"
        }
        if (program.graphDefinition.metrics.any { it.isBlank() }) errors += "Graph metric id is blank"
        if (program.graphDefinition.series.any { it.metricId.isBlank() || it.label.isBlank() }) errors += "Graph series is incomplete"
        if (program.saveActionDefinition.previewPattern.isBlank()) errors += "Save preview pattern is blank"
        if (program.saveActionDefinition.fallbackText.isBlank()) errors += "Save fallback text is blank"
        program.analyticsRules.forEach {
            if (!ConfigRegistry.analyticsRuleRenderers.contains(it.id)) errors += "Missing analytics renderer: ${it.id}"
        }
        program.dataActions.forEach {
            if (!ConfigRegistry.dataActionRenderers.contains(it.type)) errors += "Missing data action renderer: ${it.type}"
        }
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
            if (!ConfigRegistry.inputBlockRawEventMappers.contains(it)) errors += "Missing RawEvent mapper: $it"
        }
        if (program.recordSchema.toSet() != RecordField.entries.toSet()) {
            errors += "Record schema does not cover required fields"
        }
        program.recordSchema.forEach {
            if (!ConfigRegistry.factFieldMappings.contains(it)) errors += "Missing fact field mapping: $it"
        }
        return errors
    }
}
