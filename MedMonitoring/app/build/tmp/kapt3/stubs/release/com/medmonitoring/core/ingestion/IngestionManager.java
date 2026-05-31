package com.medmonitoring.core.ingestion;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2 = {"Lcom/medmonitoring/core/ingestion/IngestionManager;", "Lcom/medmonitoring/core/ingestion/IngestionAdapter;", "repository", "Lcom/medmonitoring/core/domain/repository/EventRepository;", "normalizerService", "Lcom/medmonitoring/core/normalization/NormalizerService;", "<init>", "(Lcom/medmonitoring/core/domain/repository/EventRepository;Lcom/medmonitoring/core/normalization/NormalizerService;)V", "ingestData", "", "payloadJson", "", "source", "Lcom/medmonitoring/core/domain/model/SourceType;", "(Ljava/lang/String;Lcom/medmonitoring/core/domain/model/SourceType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"})
public final class IngestionManager implements com.medmonitoring.core.ingestion.IngestionAdapter {
    @org.jetbrains.annotations.NotNull()
    private final com.medmonitoring.core.domain.repository.EventRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.medmonitoring.core.normalization.NormalizerService normalizerService = null;
    
    @javax.inject.Inject()
    public IngestionManager(@org.jetbrains.annotations.NotNull()
    com.medmonitoring.core.domain.repository.EventRepository repository, @org.jetbrains.annotations.NotNull()
    com.medmonitoring.core.normalization.NormalizerService normalizerService) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object ingestData(@org.jetbrains.annotations.NotNull()
    java.lang.String payloadJson, @org.jetbrains.annotations.NotNull()
    com.medmonitoring.core.domain.model.SourceType source, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}