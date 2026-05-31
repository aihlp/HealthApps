package com.medmonitoring.core.storage.db

import androidx.room.*
import com.medmonitoring.core.storage.entity.CustomTagEntity
import com.medmonitoring.core.storage.entity.LisinoprilRecordEntity
import com.medmonitoring.core.storage.entity.RawEventEntity
import com.medmonitoring.core.storage.entity.ReminderEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface RawEventDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(raw: RawEventEntity)

    @Query("SELECT * FROM raw_events WHERE processed = 0 ORDER BY capturedAt ASC")
    suspend fun getUnprocessed(): List<RawEventEntity>

    @Query("UPDATE raw_events SET processed = :processed, error = :error WHERE id = :id")
    suspend fun updateProcessedState(id: String, processed: Boolean, error: String?)

    @Query("DELETE FROM raw_events")
    suspend fun clear()
}

@Dao
interface LisinoprilRecordDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(record: LisinoprilRecordEntity)

    @Query("SELECT * FROM lisinopril_records ORDER BY timestamp DESC")
    fun observeRecords(): Flow<List<LisinoprilRecordEntity>>

    @Query("SELECT * FROM lisinopril_records ORDER BY timestamp DESC")
    suspend fun getRecords(): List<LisinoprilRecordEntity>

    @Query("DELETE FROM lisinopril_records WHERE id = :id")
    suspend fun delete(id: String)

    @Query("DELETE FROM lisinopril_records")
    suspend fun clear()
}

@Dao
interface CustomTagDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(tag: CustomTagEntity)

    @Query("SELECT * FROM custom_tags ORDER BY createdAt ASC")
    fun observeTags(): Flow<List<CustomTagEntity>>

    @Query("SELECT * FROM custom_tags ORDER BY createdAt ASC")
    suspend fun getTags(): List<CustomTagEntity>

    @Query("DELETE FROM custom_tags")
    suspend fun clear()
}

@Dao
interface ReminderDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(reminder: ReminderEntity)

    @Query("SELECT * FROM reminders ORDER BY hour, minute")
    fun observeReminders(): Flow<List<ReminderEntity>>

    @Query("SELECT * FROM reminders ORDER BY hour, minute")
    suspend fun getReminders(): List<ReminderEntity>

    @Query("DELETE FROM reminders WHERE id = :id")
    suspend fun delete(id: String)
}

@Database(
    entities = [
        RawEventEntity::class,
        LisinoprilRecordEntity::class,
        CustomTagEntity::class,
        ReminderEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class MedDatabase : RoomDatabase() {
    abstract fun rawEventDao(): RawEventDao
    abstract fun lisinoprilRecordDao(): LisinoprilRecordDao
    abstract fun customTagDao(): CustomTagDao
    abstract fun reminderDao(): ReminderDao
}
