package com.medmonitoring.core.normalization;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\nJ\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012*\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2 = {"Lcom/medmonitoring/core/normalization/NormalizerService;", "", "repository", "Lcom/medmonitoring/core/domain/repository/EventRepository;", "<init>", "(Lcom/medmonitoring/core/domain/repository/EventRepository;)V", "json", "Lkotlinx/serialization/json/Json;", "processPendingEvents", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "normalizeLisinoprilRecord", "Lcom/medmonitoring/core/domain/model/MedicationObservation;", "payloadJson", "", "fallbackTimestamp", "Ljava/time/Instant;", "stringList", "", "Lkotlinx/serialization/json/JsonObject;", "name", "app_release"})
public final class NormalizerService {
    @org.jetbrains.annotations.NotNull()
    private final com.medmonitoring.core.domain.repository.EventRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.serialization.json.Json json = null;
    
    @javax.inject.Inject()
    public NormalizerService(@org.jetbrains.annotations.NotNull()
    com.medmonitoring.core.domain.repository.EventRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object processPendingEvents(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    private final com.medmonitoring.core.domain.model.MedicationObservation normalizeLisinoprilRecord(java.lang.String payloadJson, java.time.Instant fallbackTimestamp) {
        return null;
    }
    
    private final java.util.List<java.lang.String> stringList(kotlinx.serialization.json.JsonObject $this$stringList, java.lang.String name) {
        return null;
    }
}