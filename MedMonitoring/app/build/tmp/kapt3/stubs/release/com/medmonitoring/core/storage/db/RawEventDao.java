package com.medmonitoring.core.storage.db;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bH\u00a7@\u00a2\u0006\u0002\u0010\tJ(\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u00a7@\u00a2\u0006\u0002\u0010\u0010J\u000e\u0010\u0011\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\t\u00a8\u0006\u0012\u00c0\u0006\u0003"}, d2 = {"Lcom/medmonitoring/core/storage/db/RawEventDao;", "", "insert", "", "raw", "Lcom/medmonitoring/core/storage/entity/RawEventEntity;", "(Lcom/medmonitoring/core/storage/entity/RawEventEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUnprocessed", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateProcessedState", "id", "", "processed", "", "error", "(Ljava/lang/String;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clear", "app_release"})
@androidx.room.Dao()
public abstract interface RawEventDao {
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insert(@org.jetbrains.annotations.NotNull()
    com.medmonitoring.core.storage.entity.RawEventEntity raw, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM raw_events WHERE processed = 0 ORDER BY capturedAt ASC")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getUnprocessed(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.medmonitoring.core.storage.entity.RawEventEntity>> $completion);
    
    @androidx.room.Query(value = "UPDATE raw_events SET processed = :processed, error = :error WHERE id = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateProcessedState(@org.jetbrains.annotations.NotNull()
    java.lang.String id, boolean processed, @org.jetbrains.annotations.Nullable()
    java.lang.String error, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM raw_events")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object clear(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}