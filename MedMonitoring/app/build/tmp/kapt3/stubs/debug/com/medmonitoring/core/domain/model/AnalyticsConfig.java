package com.medmonitoring.core.domain.model;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u00a2\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H\u00c6\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0003H\u00c6\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\fH\u00c6\u0003JS\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\b\b\u0002\u0010\u000b\u001a\u00020\fH\u00c6\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001f\u001a\u00020 H\u00d6\u0001J\t\u0010!\u001a\u00020\"H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015\u00a8\u0006#"}, d2 = {"Lcom/medmonitoring/core/domain/model/AnalyticsConfig;", "", "metrics", "", "Lcom/medmonitoring/core/domain/model/MetricConfig;", "actions", "Lcom/medmonitoring/core/domain/model/ActionConfig;", "tagGroups", "Lcom/medmonitoring/core/domain/model/TagGroupConfig;", "rules", "Lcom/medmonitoring/core/analytics/AnalyticsRule;", "thresholds", "Lcom/medmonitoring/core/domain/model/AnalyticsThresholds;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/medmonitoring/core/domain/model/AnalyticsThresholds;)V", "getMetrics", "()Ljava/util/List;", "getActions", "getTagGroups", "getRules", "getThresholds", "()Lcom/medmonitoring/core/domain/model/AnalyticsThresholds;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_debug"})
public final class AnalyticsConfig {
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.medmonitoring.core.domain.model.MetricConfig> metrics = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.medmonitoring.core.domain.model.ActionConfig> actions = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.medmonitoring.core.domain.model.TagGroupConfig> tagGroups = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.medmonitoring.core.analytics.AnalyticsRule> rules = null;
    @org.jetbrains.annotations.NotNull()
    private final com.medmonitoring.core.domain.model.AnalyticsThresholds thresholds = null;
    
    public AnalyticsConfig(@org.jetbrains.annotations.NotNull()
    java.util.List<com.medmonitoring.core.domain.model.MetricConfig> metrics, @org.jetbrains.annotations.NotNull()
    java.util.List<com.medmonitoring.core.domain.model.ActionConfig> actions, @org.jetbrains.annotations.NotNull()
    java.util.List<com.medmonitoring.core.domain.model.TagGroupConfig> tagGroups, @org.jetbrains.annotations.NotNull()
    java.util.List<? extends com.medmonitoring.core.analytics.AnalyticsRule> rules, @org.jetbrains.annotations.NotNull()
    com.medmonitoring.core.domain.model.AnalyticsThresholds thresholds) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.medmonitoring.core.domain.model.MetricConfig> getMetrics() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.medmonitoring.core.domain.model.ActionConfig> getActions() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.medmonitoring.core.domain.model.TagGroupConfig> getTagGroups() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.medmonitoring.core.analytics.AnalyticsRule> getRules() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.medmonitoring.core.domain.model.AnalyticsThresholds getThresholds() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.medmonitoring.core.domain.model.MetricConfig> component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.medmonitoring.core.domain.model.ActionConfig> component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.medmonitoring.core.domain.model.TagGroupConfig> component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.medmonitoring.core.analytics.AnalyticsRule> component4() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.medmonitoring.core.domain.model.AnalyticsThresholds component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.medmonitoring.core.domain.model.AnalyticsConfig copy(@org.jetbrains.annotations.NotNull()
    java.util.List<com.medmonitoring.core.domain.model.MetricConfig> metrics, @org.jetbrains.annotations.NotNull()
    java.util.List<com.medmonitoring.core.domain.model.ActionConfig> actions, @org.jetbrains.annotations.NotNull()
    java.util.List<com.medmonitoring.core.domain.model.TagGroupConfig> tagGroups, @org.jetbrains.annotations.NotNull()
    java.util.List<? extends com.medmonitoring.core.analytics.AnalyticsRule> rules, @org.jetbrains.annotations.NotNull()
    com.medmonitoring.core.domain.model.AnalyticsThresholds thresholds) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}