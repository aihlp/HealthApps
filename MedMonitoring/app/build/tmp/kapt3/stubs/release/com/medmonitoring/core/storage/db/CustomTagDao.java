package com.medmonitoring.core.storage.db;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\bH\'J\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\tH\u00a7@\u00a2\u0006\u0002\u0010\u000bJ\u000e\u0010\f\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u000b\u00a8\u0006\r\u00c0\u0006\u0003"}, d2 = {"Lcom/medmonitoring/core/storage/db/CustomTagDao;", "", "upsert", "", "tag", "Lcom/medmonitoring/core/storage/entity/CustomTagEntity;", "(Lcom/medmonitoring/core/storage/entity/CustomTagEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeTags", "Lkotlinx/coroutines/flow/Flow;", "", "getTags", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clear", "app_release"})
@androidx.room.Dao()
public abstract interface CustomTagDao {
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object upsert(@org.jetbrains.annotations.NotNull()
    com.medmonitoring.core.storage.entity.CustomTagEntity tag, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM custom_tags ORDER BY createdAt ASC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.medmonitoring.core.storage.entity.CustomTagEntity>> observeTags();
    
    @androidx.room.Query(value = "SELECT * FROM custom_tags ORDER BY createdAt ASC")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTags(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.medmonitoring.core.storage.entity.CustomTagEntity>> $completion);
    
    @androidx.room.Query(value = "DELETE FROM custom_tags")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object clear(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}