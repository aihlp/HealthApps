package com.medmonitoring.core.analytics;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nJ$\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0002\u00a8\u0006\r"}, d2 = {"Lcom/medmonitoring/core/analytics/AnalyticsEngine;", "", "<init>", "()V", "calculate", "Lcom/medmonitoring/core/domain/model/AnalyticsState;", "records", "", "Lcom/medmonitoring/core/domain/model/UserRecord;", "config", "Lcom/medmonitoring/core/domain/model/AnalyticsConfig;", "buildDashboardMetrics", "Lcom/medmonitoring/core/domain/model/StatisticMetric;", "app_release"})
public final class AnalyticsEngine {
    
    @javax.inject.Inject()
    public AnalyticsEngine() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.medmonitoring.core.domain.model.AnalyticsState calculate(@org.jetbrains.annotations.NotNull()
    java.util.List<com.medmonitoring.core.domain.model.UserRecord> records, @org.jetbrains.annotations.NotNull()
    com.medmonitoring.core.domain.model.AnalyticsConfig config) {
        return null;
    }
    
    private final java.util.List<com.medmonitoring.core.domain.model.StatisticMetric> buildDashboardMetrics(java.util.List<com.medmonitoring.core.domain.model.UserRecord> records, com.medmonitoring.core.domain.model.AnalyticsConfig config) {
        return null;
    }
}