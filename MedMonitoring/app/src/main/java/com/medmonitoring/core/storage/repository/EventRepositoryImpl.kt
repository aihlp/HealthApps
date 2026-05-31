package com.medmonitoring.core.storage.repository

import com.medmonitoring.core.domain.model.*
import com.medmonitoring.core.domain.repository.EventRepository
import com.medmonitoring.core.storage.db.MedDatabase
import com.medmonitoring.core.storage.entity.CustomTagEntity
import com.medmonitoring.core.storage.entity.LisinoprilRecordEntity
import com.medmonitoring.core.storage.entity.RawEventEntity
import com.medmonitoring.core.storage.entity.ReminderEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.json.*
import java.time.Instant
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class EventRepositoryImpl @Inject constructor(
    private val db: MedDatabase
) : EventRepository {
    private val json = Json { ignoreUnknownKeys = true }

    override suspend fun insertRawEvent(event: RawSourceEvent) {
        db.rawEventDao().insert(
            RawEventEntity(
                id = event.id,
                sourceType = event.sourceType.name,
                payloadJson = event.payloadJson,
                capturedAt = event.capturedAt.toEpochMilli(),
                sourceTimestamp = event.sourceTimestamp?.toEpochMilli(),
                schemaVersion = event.schemaVersion,
                error = event.error,
                processed = false
            )
        )
    }

    override suspend fun getUnprocessedRawEvents(): List<RawSourceEvent> {
        return db.rawEventDao().getUnprocessed().map {
            RawSourceEvent(
                id = it.id,
                sourceType = SourceType.valueOf(it.sourceType),
                payloadJson = it.payloadJson,
                capturedAt = Instant.ofEpochMilli(it.capturedAt),
                sourceTimestamp = it.sourceTimestamp?.let(Instant::ofEpochMilli),
                schemaVersion = it.schemaVersion,
                error = it.error
            )
        }
    }

    override suspend fun markRawEventProcessed(eventId: String, error: String?) {
        db.rawEventDao().updateProcessedState(eventId, true, error)
    }

    override suspend fun upsertRecord(record: LisinoprilRecord) {
        db.lisinoprilRecordDao().upsert(record.toEntity())
    }

    override suspend fun replaceRecords(records: List<LisinoprilRecord>) {
        db.lisinoprilRecordDao().clear()
        records.forEach { db.lisinoprilRecordDao().upsert(it.toEntity()) }
    }

    override fun observeRecords(): Flow<List<LisinoprilRecord>> {
        return db.lisinoprilRecordDao().observeRecords().map { it.map(::toRecord) }
    }

    override suspend fun getRecords(): List<LisinoprilRecord> {
        return db.lisinoprilRecordDao().getRecords().map(::toRecord)
    }

    override suspend fun deleteRecord(id: String) {
        db.lisinoprilRecordDao().delete(id)
    }

    override suspend fun upsertCustomTag(groupId: String, label: String) {
        val normalized = label.trim()
        if (normalized.isEmpty()) return
        db.customTagDao().upsert(
            CustomTagEntity(
                id = "${groupId}_${normalized.lowercase().replace(" ", "_")}",
                groupId = groupId,
                label = normalized,
                createdAt = System.currentTimeMillis()
            )
        )
    }

    override fun observeCustomTags(): Flow<List<CustomTagEntity>> = db.customTagDao().observeTags()
    override suspend fun getCustomTags(): List<CustomTagEntity> = db.customTagDao().getTags()

    override suspend fun upsertReminder(reminder: ReminderEntity) {
        db.reminderDao().upsert(reminder)
    }

    override fun observeReminders(): Flow<List<ReminderEntity>> = db.reminderDao().observeReminders()
    override suspend fun getReminders(): List<ReminderEntity> = db.reminderDao().getReminders()
    override suspend fun deleteReminder(id: String) = db.reminderDao().delete(id)

    override suspend fun clearAll() {
        db.rawEventDao().clear()
        db.lisinoprilRecordDao().clear()
        db.customTagDao().clear()
    }

    private fun LisinoprilRecord.toEntity(): LisinoprilRecordEntity {
        return LisinoprilRecordEntity(
            id = id,
            timestamp = timestamp.toEpochMilli(),
            medicationName = medicationName,
            medicationStatus = medicationStatus.name,
            doseValue = doseValue,
            doseUnit = doseUnit,
            systolic = systolic,
            diastolic = diastolic,
            pulse = pulse,
            healthyTagsJson = healthyTags.toJsonArray(),
            unhealthyTagsJson = unhealthyTags.toJsonArray(),
            symptomTagsJson = symptomTags.toJsonArray(),
            otherMedicationTagsJson = otherMedicationTags.toJsonArray(),
            sideEffectTagsJson = sideEffectTags.toJsonArray(),
            customTagsJson = customTags.toJsonArray(),
            note = note,
            createdAt = createdAt.toEpochMilli(),
            updatedAt = updatedAt.toEpochMilli()
        )
    }

    private fun toRecord(entity: LisinoprilRecordEntity): LisinoprilRecord {
        return LisinoprilRecord(
            id = entity.id,
            timestamp = Instant.ofEpochMilli(entity.timestamp),
            medicationName = entity.medicationName,
            medicationStatus = MedicationStatus.valueOf(entity.medicationStatus),
            doseValue = entity.doseValue,
            doseUnit = entity.doseUnit,
            systolic = entity.systolic,
            diastolic = entity.diastolic,
            pulse = entity.pulse,
            healthyTags = entity.healthyTagsJson.toStringList(),
            unhealthyTags = entity.unhealthyTagsJson.toStringList(),
            symptomTags = entity.symptomTagsJson.toStringList(),
            otherMedicationTags = entity.otherMedicationTagsJson.toStringList(),
            sideEffectTags = entity.sideEffectTagsJson.toStringList(),
            customTags = entity.customTagsJson.toStringList(),
            note = entity.note,
            createdAt = Instant.ofEpochMilli(entity.createdAt),
            updatedAt = Instant.ofEpochMilli(entity.updatedAt)
        )
    }

    private fun List<String>.toJsonArray(): String {
        return buildJsonArray { forEach { add(it) } }.toString()
    }

    private fun String.toStringList(): List<String> {
        return try {
            json.parseToJsonElement(this).jsonArray.map { it.jsonPrimitive.content }
        } catch (_: Exception) {
            emptyList()
        }
    }
}
