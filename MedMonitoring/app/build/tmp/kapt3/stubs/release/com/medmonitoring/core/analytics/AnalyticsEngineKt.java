package com.medmonitoring.core.analytics;

@kotlin.Metadata(mv = {2, 2, 0}, k = 2, xi = 48, d1 = {"\u0000H\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aV\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0004H\u0002\u001a\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0010*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0004H\u0002\u001a\u001c\u0010\u0013\u001a\u00020\u0014*\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0002\u001a \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\u0001*\b\u0012\u0004\u0012\u00020\u00110\u00012\u0006\u0010\u0012\u001a\u00020\u0004H\u0002\u001a\"\u0010\u0018\u001a\u00020\u0019*\b\u0012\u0004\u0012\u00020\u00110\u00012\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0002\u001a\u0019\u0010\u001a\u001a\u0004\u0018\u00010\t*\b\u0012\u0004\u0012\u00020\t0\u0001H\u0002\u00a2\u0006\u0002\u0010\u001b\u001a$\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00010\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00010\u0001H\u0002\u001a\f\u0010\u001d\u001a\u00020\u0004*\u00020\u0004H\u0002\u001a\f\u0010\"\u001a\u00020\u001f*\u00020\u0004H\u0002\"\u0018\u0010\u001e\u001a\u00020\u0019*\u00020\u001f8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b \u0010!\u00a8\u0006#"}, d2 = {"comparisonFinding", "", "Lcom/medmonitoring/core/domain/model/FindingCardModel;", "id", "", "title", "leftLabel", "rightLabel", "leftAverage", "", "rightAverage", "unit", "config", "Lcom/medmonitoring/core/domain/model/AnalyticsConfig;", "basis", "observation", "Lcom/medmonitoring/core/domain/model/Observation;", "Lcom/medmonitoring/core/domain/model/UserRecord;", "metricKey", "hasActionStatus", "", "actionKey", "status", "metricValues", "countActions", "", "averageOrNull", "(Ljava/util/List;)Ljava/lang/Double;", "cartesianProduct", "sanitizeId", "priority", "Lcom/medmonitoring/core/domain/model/FindingSeverity;", "getPriority", "(Lcom/medmonitoring/core/domain/model/FindingSeverity;)I", "tagSeverity", "app_release"})
public final class AnalyticsEngineKt {
    
    private static final java.util.List<com.medmonitoring.core.domain.model.FindingCardModel> comparisonFinding(java.lang.String id, java.lang.String title, java.lang.String leftLabel, java.lang.String rightLabel, double leftAverage, double rightAverage, java.lang.String unit, com.medmonitoring.core.domain.model.AnalyticsConfig config, java.lang.String basis) {
        return null;
    }
    
    private static final com.medmonitoring.core.domain.model.Observation observation(com.medmonitoring.core.domain.model.UserRecord $this$observation, java.lang.String metricKey) {
        return null;
    }
    
    private static final boolean hasActionStatus(com.medmonitoring.core.domain.model.UserRecord $this$hasActionStatus, java.lang.String actionKey, java.lang.String status) {
        return false;
    }
    
    private static final java.util.List<java.lang.Double> metricValues(java.util.List<com.medmonitoring.core.domain.model.UserRecord> $this$metricValues, java.lang.String metricKey) {
        return null;
    }
    
    private static final int countActions(java.util.List<com.medmonitoring.core.domain.model.UserRecord> $this$countActions, java.lang.String actionKey, java.lang.String status) {
        return 0;
    }
    
    private static final java.lang.Double averageOrNull(java.util.List<java.lang.Double> $this$averageOrNull) {
        return null;
    }
    
    private static final java.util.List<java.util.List<java.lang.String>> cartesianProduct(java.util.List<? extends java.util.List<java.lang.String>> $this$cartesianProduct) {
        return null;
    }
    
    private static final java.lang.String sanitizeId(java.lang.String $this$sanitizeId) {
        return null;
    }
    
    private static final int getPriority(com.medmonitoring.core.domain.model.FindingSeverity $this$priority) {
        return 0;
    }
    
    private static final com.medmonitoring.core.domain.model.FindingSeverity tagSeverity(java.lang.String $this$tagSeverity) {
        return null;
    }
}