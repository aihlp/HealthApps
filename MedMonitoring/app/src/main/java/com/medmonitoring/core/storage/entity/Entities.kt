package com.medmonitoring.core.storage.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "raw_events")
data class RawEventEntity(
    @PrimaryKey val id: String,
    val sourceType: String,
    val payloadJson: String,
    val capturedAt: Long,
    val sourceTimestamp: Long?,
    val schemaVersion: Int,
    val error: String?,
    val processed: Boolean = false
)

@Entity(tableName = "lisinopril_records")
data class LisinoprilRecordEntity(
    @PrimaryKey val id: String,
    val timestamp: Long,
    val medicationName: String,
    val medicationStatus: String,
    val doseValue: Double?,
    val doseUnit: String,
    val systolic: Int?,
    val diastolic: Int?,
    val pulse: Int?,
    val healthyTagsJson: String,
    val unhealthyTagsJson: String,
    val symptomTagsJson: String,
    val otherMedicationTagsJson: String,
    val sideEffectTagsJson: String,
    val customTagsJson: String,
    val note: String?,
    val createdAt: Long,
    val updatedAt: Long
)

@Entity(tableName = "custom_tags")
data class CustomTagEntity(
    @PrimaryKey val id: String,
    val groupId: String,
    val label: String,
    val createdAt: Long
)

@Entity(tableName = "reminders")
data class ReminderEntity(
    @PrimaryKey val id: String,
    val type: String,
    val label: String,
    val hour: Int,
    val minute: Int,
    val repeat: String,
    val enabled: Boolean
)
