package com.medmonitoring.core.normalization

import com.medmonitoring.core.domain.model.LisinoprilRecord
import com.medmonitoring.core.domain.model.MedicationObservation
import com.medmonitoring.core.domain.model.MedicationStatus
import com.medmonitoring.core.domain.repository.EventRepository
import kotlinx.serialization.json.*
import java.time.Instant
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NormalizerService @Inject constructor(
    private val repository: EventRepository
) {
    private val json = Json { ignoreUnknownKeys = true }

    suspend fun processPendingEvents() {
        for (event in repository.getUnprocessedRawEvents()) {
            try {
                val observation = normalizeLisinoprilRecord(event.payloadJson, event.capturedAt)
                repository.upsertRecord(observation.record)
                repository.markRawEventProcessed(event.id, null)
            } catch (e: Exception) {
                repository.markRawEventProcessed(event.id, e.message ?: "Unknown normalization error")
            }
        }
    }

    private fun normalizeLisinoprilRecord(payloadJson: String, fallbackTimestamp: Instant): MedicationObservation {
        val root = json.parseToJsonElement(payloadJson).jsonObject
        val now = Instant.now()
        val timestamp = root["timestamp"]?.jsonPrimitive?.longOrNull?.let(Instant::ofEpochMilli) ?: fallbackTimestamp
        val status = MedicationStatus.valueOf(root["medicationStatus"]?.jsonPrimitive?.content ?: MedicationStatus.TAKEN.name)
        val record = LisinoprilRecord(
            id = root["id"]?.jsonPrimitive?.content ?: java.util.UUID.randomUUID().toString(),
            timestamp = timestamp,
            medicationName = root["medicationName"]?.jsonPrimitive?.content ?: "Lisinopril",
            medicationStatus = status,
            doseValue = root["doseValue"]?.jsonPrimitive?.doubleOrNull,
            doseUnit = root["doseUnit"]?.jsonPrimitive?.content ?: "mg",
            systolic = root["systolic"]?.jsonPrimitive?.intOrNull,
            diastolic = root["diastolic"]?.jsonPrimitive?.intOrNull,
            pulse = root["pulse"]?.jsonPrimitive?.intOrNull,
            healthyTags = root.stringList("healthyTags"),
            unhealthyTags = root.stringList("unhealthyTags"),
            symptomTags = root.stringList("symptomTags"),
            otherMedicationTags = root.stringList("otherMedicationTags"),
            sideEffectTags = root.stringList("sideEffectTags"),
            customTags = root.stringList("customTags"),
            note = root["note"]?.jsonPrimitive?.contentOrNull?.ifBlank { null },
            createdAt = root["createdAt"]?.jsonPrimitive?.longOrNull?.let(Instant::ofEpochMilli) ?: now,
            updatedAt = now
        )
        return MedicationObservation(record)
    }

    private fun JsonObject.stringList(name: String): List<String> {
        return this[name]?.jsonArray?.map { it.jsonPrimitive.content } ?: emptyList()
    }
}
