package com.medmonitoring.core.domain.repository

import com.medmonitoring.core.domain.model.LisinoprilRecord
import com.medmonitoring.core.domain.model.RawSourceEvent
import com.medmonitoring.core.storage.entity.CustomTagEntity
import com.medmonitoring.core.storage.entity.ReminderEntity
import kotlinx.coroutines.flow.Flow

interface EventRepository {
    suspend fun insertRawEvent(event: RawSourceEvent)
    suspend fun getUnprocessedRawEvents(): List<RawSourceEvent>
    suspend fun markRawEventProcessed(eventId: String, error: String? = null)

    suspend fun upsertRecord(record: LisinoprilRecord)
    suspend fun replaceRecords(records: List<LisinoprilRecord>)
    fun observeRecords(): Flow<List<LisinoprilRecord>>
    suspend fun getRecords(): List<LisinoprilRecord>
    suspend fun deleteRecord(id: String)

    suspend fun upsertCustomTag(groupId: String, label: String)
    fun observeCustomTags(): Flow<List<CustomTagEntity>>
    suspend fun getCustomTags(): List<CustomTagEntity>

    suspend fun upsertReminder(reminder: ReminderEntity)
    fun observeReminders(): Flow<List<ReminderEntity>>
    suspend fun getReminders(): List<ReminderEntity>
    suspend fun deleteReminder(id: String)

    suspend fun clearAll()
}
