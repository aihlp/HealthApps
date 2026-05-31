package com.medmonitoring.app.ui

import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.medmonitoring.core.analytics.AnalyticsEngine
import com.medmonitoring.core.config.ConfigStrictMode
import com.medmonitoring.core.domain.model.*
import com.medmonitoring.core.domain.repository.EventRepository
import com.medmonitoring.core.ingestion.IngestionManager
import com.medmonitoring.core.reports.CsvRecordCodec
import com.medmonitoring.core.storage.entity.ReminderEntity
import com.medmonitoring.program.lisinopril.LisinoprilDefinitions
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlinx.serialization.json.*
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.UUID
import javax.inject.Inject

data class RecordInputState(
    val timestamp: Instant = Instant.now(),
    val medicationStatus: MedicationStatus = MedicationStatus.TAKEN,
    val doseText: String = "10",
    val systolic: Int? = 120,
    val diastolic: Int? = 80,
    val pulse: Int? = 90,
    val note: String = ""
)

@HiltViewModel
class MedViewModel @Inject constructor(
    private val repository: EventRepository,
    private val ingestionManager: IngestionManager,
    private val analyticsEngine: AnalyticsEngine
) : ViewModel() {
    val program = LisinoprilDefinitions.program
    val uiDefinition = LisinoprilDefinitions.ui
    val input = mutableStateOf(RecordInputState())
    val selectedTags = mutableStateMapOf<String, Set<String>>()
    val otherInputs = mutableStateMapOf<String, String>()

    val records = repository.observeRecords().stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
    val customTags = repository.observeCustomTags().stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
    val reminders = repository.observeReminders().stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    @OptIn(ExperimentalCoroutinesApi::class)
    val analytics = records.map { analyticsEngine.calculate(it.map { record -> record.toUserRecord() }, LisinoprilDefinitions.analyticsConfig) }
        .stateIn(viewModelScope, SharingStarted.Lazily, analyticsEngine.calculate(emptyList(), LisinoprilDefinitions.analyticsConfig))

    fun setTimestamp(timestamp: Instant) {
        input.value = input.value.copy(timestamp = timestamp)
    }

    fun setMedicationStatus(status: MedicationStatus) {
        input.value = input.value.copy(medicationStatus = status)
    }

    fun setDose(text: String) {
        input.value = input.value.copy(doseText = text.filter { it.isDigit() || it == '.' })
    }

    fun setBloodPressure(sys: Int?, dia: Int?, pulse: Int?) {
        input.value = input.value.copy(systolic = sys, diastolic = dia, pulse = pulse)
    }

    fun setNote(note: String) {
        input.value = input.value.copy(note = note)
    }

    fun toggleTag(groupId: String, tag: String) {
        if (!ConfigStrictMode.assertTagGroupAllowed(program, groupId)) return
        val current = selectedTags[groupId].orEmpty()
        selectedTags[groupId] = if (current.contains(tag)) current - tag else current + tag
    }

    fun setOtherInput(groupId: String, value: String) {
        if (!ConfigStrictMode.assertTagGroupAllowed(program, groupId)) return
        otherInputs[groupId] = value
    }

    fun confirmOtherTag(groupId: String) {
        if (!ConfigStrictMode.assertTagGroupAllowed(program, groupId)) return
        val label = otherInputs[groupId]?.trim().orEmpty()
        if (label.isBlank()) return
        selectedTags[groupId] = selectedTags[groupId].orEmpty() + label
        otherInputs[groupId] = ""
        viewModelScope.launch { repository.upsertCustomTag(groupId, label) }
    }

    fun saveRecord() {
        viewModelScope.launch {
            val state = input.value
            val payload = buildJsonObject {
                put("id", UUID.randomUUID().toString())
                put("timestamp", state.timestamp.toEpochMilli())
                put("medicationName", program.medicationName)
                put("medicationStatus", state.medicationStatus.name)
                state.doseText.toDoubleOrNull()?.let { put("doseValue", it) }
                put("doseUnit", "mg")
                state.systolic?.let { put("systolic", it) }
                state.diastolic?.let { put("diastolic", it) }
                state.pulse?.let { put("pulse", it) }
                put("healthyTags", selectedTags["healthy"].orEmpty().toJsonArray())
                put("unhealthyTags", selectedTags["unhealthy"].orEmpty().toJsonArray())
                put("symptomTags", selectedTags["symptoms"].orEmpty().toJsonArray())
                put("otherMedicationTags", selectedTags["other_medications"].orEmpty().toJsonArray())
                put("sideEffectTags", selectedTags["side_effects"].orEmpty().toJsonArray())
                put("customTags", selectedTags["custom"].orEmpty().toJsonArray())
                put("note", state.note)
                put("createdAt", Instant.now().toEpochMilli())
            }
            ingestionManager.ingestData(payload.toString(), SourceType.MANUAL)
            selectedTags.clear()
            input.value = RecordInputState(doseText = program.defaultDose.toInt().toString())
        }
    }

    fun deleteRecord(id: String) {
        viewModelScope.launch { repository.deleteRecord(id) }
    }

    fun upsertReminder(reminder: ReminderEntity) {
        viewModelScope.launch { repository.upsertReminder(reminder) }
    }

    fun deleteReminder(id: String) {
        viewModelScope.launch { repository.deleteReminder(id) }
    }

    fun exportCsvText(): String {
        if (!ConfigStrictMode.assertDataActionAllowed(program, DataActionType.ExportCsv)) return ""
        return CsvRecordCodec.encode(records.value)
    }

    fun importCsv(csv: String) {
        if (!ConfigStrictMode.assertDataActionAllowed(program, DataActionType.ImportCsv)) return
        viewModelScope.launch {
            repository.replaceRecords(CsvRecordCodec.decode(csv))
        }
    }

    fun formattedTimestamp(): String {
        return DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm")
            .withZone(ZoneId.systemDefault())
            .format(input.value.timestamp)
    }

    private fun Set<String>.toJsonArray(): JsonArray = buildJsonArray { forEach { add(it) } }
}

private fun LisinoprilRecord.toUserRecord(): UserRecord {
    return UserRecord(
        id = id,
        timestamp = timestamp,
        observations = listOfNotNull(
            systolic?.let { Observation("sys", it.toDouble(), "mmHg", group = "blood_pressure") },
            diastolic?.let { Observation("dia", it.toDouble(), "mmHg", group = "blood_pressure") },
            pulse?.let { Observation("pulse", it.toDouble(), "bpm") }
        ),
        actions = listOf(
            ActionEvent(
                key = "medication",
                name = medicationName,
                status = medicationStatus.name.lowercase(),
                amount = doseValue,
                unit = doseUnit
            )
        ),
        tags = listOf(
            healthyTags.toTagEntries("healthy"),
            unhealthyTags.toTagEntries("unhealthy"),
            symptomTags.toTagEntries("symptoms"),
            otherMedicationTags.toTagEntries("other_medications"),
            sideEffectTags.toTagEntries("side_effects"),
            customTags.toTagEntries("custom")
        ).flatten(),
        note = note,
        metadata = mapOf("program" to "lisinopril")
    )
}

private fun List<String>.toTagEntries(group: String): List<TagEntry> {
    return map { label -> TagEntry(group = group, key = label.lowercase().replace(Regex("[^a-z0-9]+"), "_").trim('_'), label = label) }
}
