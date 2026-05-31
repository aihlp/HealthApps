package com.medmonitoring.core.storage.repository;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0096@\u00a2\u0006\u0002\u0010\fJ\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000eH\u0096@\u00a2\u0006\u0002\u0010\u000fJ \u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096@\u00a2\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0017H\u0096@\u00a2\u0006\u0002\u0010\u0018J\u001c\u0010\u0019\u001a\u00020\t2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u000eH\u0096@\u00a2\u0006\u0002\u0010\u001bJ\u0014\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u000e0\u001dH\u0016J\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00170\u000eH\u0096@\u00a2\u0006\u0002\u0010\u000fJ\u0016\u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u0012H\u0096@\u00a2\u0006\u0002\u0010!J\u001e\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\u0012H\u0096@\u00a2\u0006\u0002\u0010\u0014J\u0014\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\u000e0\u001dH\u0016J\u0014\u0010\'\u001a\b\u0012\u0004\u0012\u00020&0\u000eH\u0096@\u00a2\u0006\u0002\u0010\u000fJ\u0016\u0010(\u001a\u00020\t2\u0006\u0010)\u001a\u00020*H\u0096@\u00a2\u0006\u0002\u0010+J\u0014\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\u000e0\u001dH\u0016J\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020*0\u000eH\u0096@\u00a2\u0006\u0002\u0010\u000fJ\u0016\u0010.\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u0012H\u0096@\u00a2\u0006\u0002\u0010!J\u000e\u0010/\u001a\u00020\tH\u0096@\u00a2\u0006\u0002\u0010\u000fJ\f\u00100\u001a\u000201*\u00020\u0017H\u0002J\u0010\u00102\u001a\u00020\u00172\u0006\u00103\u001a\u000201H\u0002J\u0012\u00104\u001a\u00020\u0012*\b\u0012\u0004\u0012\u00020\u00120\u000eH\u0002J\u0012\u00105\u001a\b\u0012\u0004\u0012\u00020\u00120\u000e*\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00066"}, d2 = {"Lcom/medmonitoring/core/storage/repository/EventRepositoryImpl;", "Lcom/medmonitoring/core/domain/repository/EventRepository;", "db", "Lcom/medmonitoring/core/storage/db/MedDatabase;", "<init>", "(Lcom/medmonitoring/core/storage/db/MedDatabase;)V", "json", "Lkotlinx/serialization/json/Json;", "insertRawEvent", "", "event", "Lcom/medmonitoring/core/domain/model/RawSourceEvent;", "(Lcom/medmonitoring/core/domain/model/RawSourceEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUnprocessedRawEvents", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "markRawEventProcessed", "eventId", "", "error", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upsertRecord", "record", "Lcom/medmonitoring/core/domain/model/LisinoprilRecord;", "(Lcom/medmonitoring/core/domain/model/LisinoprilRecord;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "replaceRecords", "records", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeRecords", "Lkotlinx/coroutines/flow/Flow;", "getRecords", "deleteRecord", "id", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upsertCustomTag", "groupId", "label", "observeCustomTags", "Lcom/medmonitoring/core/storage/entity/CustomTagEntity;", "getCustomTags", "upsertReminder", "reminder", "Lcom/medmonitoring/core/storage/entity/ReminderEntity;", "(Lcom/medmonitoring/core/storage/entity/ReminderEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeReminders", "getReminders", "deleteReminder", "clearAll", "toEntity", "Lcom/medmonitoring/core/storage/entity/LisinoprilRecordEntity;", "toRecord", "entity", "toJsonArray", "toStringList", "app_release"})
public final class EventRepositoryImpl implements com.medmonitoring.core.domain.repository.EventRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.medmonitoring.core.storage.db.MedDatabase db = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.serialization.json.Json json = null;
    
    @javax.inject.Inject()
    public EventRepositoryImpl(@org.jetbrains.annotations.NotNull()
    com.medmonitoring.core.storage.db.MedDatabase db) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object insertRawEvent(@org.jetbrains.annotations.NotNull()
    com.medmonitoring.core.domain.model.RawSourceEvent event, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object getUnprocessedRawEvents(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.medmonitoring.core.domain.model.RawSourceEvent>> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object markRawEventProcessed(@org.jetbrains.annotations.NotNull()
    java.lang.String eventId, @org.jetbrains.annotations.Nullable()
    java.lang.String error, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object upsertRecord(@org.jetbrains.annotations.NotNull()
    com.medmonitoring.core.domain.model.LisinoprilRecord record, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object replaceRecords(@org.jetbrains.annotations.NotNull()
    java.util.List<com.medmonitoring.core.domain.model.LisinoprilRecord> records, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.medmonitoring.core.domain.model.LisinoprilRecord>> observeRecords() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object getRecords(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.medmonitoring.core.domain.model.LisinoprilRecord>> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object deleteRecord(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object upsertCustomTag(@org.jetbrains.annotations.NotNull()
    java.lang.String groupId, @org.jetbrains.annotations.NotNull()
    java.lang.String label, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.medmonitoring.core.storage.entity.CustomTagEntity>> observeCustomTags() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object getCustomTags(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.medmonitoring.core.storage.entity.CustomTagEntity>> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object upsertReminder(@org.jetbrains.annotations.NotNull()
    com.medmonitoring.core.storage.entity.ReminderEntity reminder, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.medmonitoring.core.storage.entity.ReminderEntity>> observeReminders() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object getReminders(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.medmonitoring.core.storage.entity.ReminderEntity>> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object deleteReminder(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object clearAll(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    private final com.medmonitoring.core.storage.entity.LisinoprilRecordEntity toEntity(com.medmonitoring.core.domain.model.LisinoprilRecord $this$toEntity) {
        return null;
    }
    
    private final com.medmonitoring.core.domain.model.LisinoprilRecord toRecord(com.medmonitoring.core.storage.entity.LisinoprilRecordEntity entity) {
        return null;
    }
    
    private final java.lang.String toJsonArray(java.util.List<java.lang.String> $this$toJsonArray) {
        return null;
    }
    
    private final java.util.List<java.lang.String> toStringList(java.lang.String $this$toStringList) {
        return null;
    }
}