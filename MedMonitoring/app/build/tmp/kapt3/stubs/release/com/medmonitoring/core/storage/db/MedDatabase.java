package com.medmonitoring.core.storage.db;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\'\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&\u00a8\u0006\f"}, d2 = {"Lcom/medmonitoring/core/storage/db/MedDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "rawEventDao", "Lcom/medmonitoring/core/storage/db/RawEventDao;", "lisinoprilRecordDao", "Lcom/medmonitoring/core/storage/db/LisinoprilRecordDao;", "customTagDao", "Lcom/medmonitoring/core/storage/db/CustomTagDao;", "reminderDao", "Lcom/medmonitoring/core/storage/db/ReminderDao;", "app_release"})
@androidx.room.Database(entities = {com.medmonitoring.core.storage.entity.RawEventEntity.class, com.medmonitoring.core.storage.entity.LisinoprilRecordEntity.class, com.medmonitoring.core.storage.entity.CustomTagEntity.class, com.medmonitoring.core.storage.entity.ReminderEntity.class}, version = 2, exportSchema = false)
public abstract class MedDatabase extends androidx.room.RoomDatabase {
    
    public MedDatabase() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.medmonitoring.core.storage.db.RawEventDao rawEventDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.medmonitoring.core.storage.db.LisinoprilRecordDao lisinoprilRecordDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.medmonitoring.core.storage.db.CustomTagDao customTagDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.medmonitoring.core.storage.db.ReminderDao reminderDao();
}