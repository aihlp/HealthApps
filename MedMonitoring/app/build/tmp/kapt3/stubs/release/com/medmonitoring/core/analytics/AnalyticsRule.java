package com.medmonitoring.core.analytics;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J$\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u0006\u0010\u000b\u001a\u00020\fH&R\u0012\u0010\u0002\u001a\u00020\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\b\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u00a8\u0006\u0015\u00c0\u0006\u0003"}, d2 = {"Lcom/medmonitoring/core/analytics/AnalyticsRule;", "", "id", "", "getId", "()Ljava/lang/String;", "evaluate", "", "Lcom/medmonitoring/core/domain/model/FindingCardModel;", "records", "Lcom/medmonitoring/core/domain/model/UserRecord;", "config", "Lcom/medmonitoring/core/domain/model/AnalyticsConfig;", "Lcom/medmonitoring/core/analytics/AdherenceRule;", "Lcom/medmonitoring/core/analytics/AverageMetricRule;", "Lcom/medmonitoring/core/analytics/CountActionStatusRule;", "Lcom/medmonitoring/core/analytics/ExtremeValueRule;", "Lcom/medmonitoring/core/analytics/FrequentTagCombinationRule;", "Lcom/medmonitoring/core/analytics/FrequentTagRule;", "Lcom/medmonitoring/core/analytics/MetricByActionStatusRule;", "Lcom/medmonitoring/core/analytics/MetricByTagRule;", "app_release"})
public abstract interface AnalyticsRule {
    
    @org.jetbrains.annotations.NotNull()
    public abstract java.lang.String getId();
    
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<com.medmonitoring.core.domain.model.FindingCardModel> evaluate(@org.jetbrains.annotations.NotNull()
    java.util.List<com.medmonitoring.core.domain.model.UserRecord> records, @org.jetbrains.annotations.NotNull()
    com.medmonitoring.core.domain.model.AnalyticsConfig config);
}