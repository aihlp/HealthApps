package com.medmonitoring.core.domain.repository;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bH\u00a6@\u00a2\u0006\u0002\u0010\tJ\"\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u00a6@\u00a2\u0006\u0002\u0010\u000eJ\u0016\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H\u00a6@\u00a2\u0006\u0002\u0010\u0012J\u001c\u0010\u0013\u001a\u00020\u00032\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\bH\u00a6@\u00a2\u0006\u0002\u0010\u0015J\u0014\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\b0\u0017H&J\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\bH\u00a6@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\fH\u00a6@\u00a2\u0006\u0002\u0010\u001bJ\u001e\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\fH\u00a6@\u00a2\u0006\u0002\u0010\u000eJ\u0014\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\b0\u0017H&J\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\bH\u00a6@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020$H\u00a6@\u00a2\u0006\u0002\u0010%J\u0014\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\b0\u0017H&J\u0014\u0010\'\u001a\b\u0012\u0004\u0012\u00020$0\bH\u00a6@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010(\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\fH\u00a6@\u00a2\u0006\u0002\u0010\u001bJ\u000e\u0010)\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\t\u00a8\u0006*\u00c0\u0006\u0003"}, d2 = {"Lcom/medmonitoring/core/domain/repository/EventRepository;", "", "insertRawEvent", "", "event", "Lcom/medmonitoring/core/domain/model/RawSourceEvent;", "(Lcom/medmonitoring/core/domain/model/RawSourceEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUnprocessedRawEvents", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "markRawEventProcessed", "eventId", "", "error", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upsertRecord", "record", "Lcom/medmonitoring/core/domain/model/LisinoprilRecord;", "(Lcom/medmonitoring/core/domain/model/LisinoprilRecord;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "replaceRecords", "records", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeRecords", "Lkotlinx/coroutines/flow/Flow;", "getRecords", "deleteRecord", "id", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upsertCustomTag", "groupId", "label", "observeCustomTags", "Lcom/medmonitoring/core/storage/entity/CustomTagEntity;", "getCustomTags", "upsertReminder", "reminder", "Lcom/medmonitoring/core/storage/entity/ReminderEntity;", "(Lcom/medmonitoring/core/storage/entity/ReminderEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeReminders", "getReminders", "deleteReminder", "clearAll", "app_release"})
public abstract interface EventRepository {
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertRawEvent(@org.jetbrains.annotations.NotNull()
    com.medmonitoring.core.domain.model.RawSourceEvent event, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getUnprocessedRawEvents(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.medmonitoring.core.domain.model.RawSourceEvent>> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object markRawEventProcessed(@org.jetbrains.annotations.NotNull()
    java.lang.String eventId, @org.jetbrains.annotations.Nullable()
    java.lang.String error, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object upsertRecord(@org.jetbrains.annotations.NotNull()
    com.medmonitoring.core.domain.model.LisinoprilRecord record, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object replaceRecords(@org.jetbrains.annotations.NotNull()
    java.util.List<com.medmonitoring.core.domain.model.LisinoprilRecord> records, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.medmonitoring.core.domain.model.LisinoprilRecord>> observeRecords();
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getRecords(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.medmonitoring.core.domain.model.LisinoprilRecord>> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteRecord(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object upsertCustomTag(@org.jetbrains.annotations.NotNull()
    java.lang.String groupId, @org.jetbrains.annotations.NotNull()
    java.lang.String label, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.medmonitoring.core.storage.entity.CustomTagEntity>> observeCustomTags();
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getCustomTags(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.medmonitoring.core.storage.entity.CustomTagEntity>> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object upsertReminder(@org.jetbrains.annotations.NotNull()
    com.medmonitoring.core.storage.entity.ReminderEntity reminder, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.medmonitoring.core.storage.entity.ReminderEntity>> observeReminders();
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getReminders(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.medmonitoring.core.storage.entity.ReminderEntity>> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteReminder(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object clearAll(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
    }
}