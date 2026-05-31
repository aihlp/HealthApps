package com.medmonitoring.core.domain.model;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u00c3\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\t\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\t\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\t\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\t\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\t\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\t\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\t\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\t\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\u0006\u0010\u001e\u001a\u00020\u001f\u00a2\u0006\u0004\b \u0010!J\t\u00107\u001a\u00020\u0003H\u00c6\u0003J\t\u00108\u001a\u00020\u0003H\u00c6\u0003J\t\u00109\u001a\u00020\u0003H\u00c6\u0003J\t\u0010:\u001a\u00020\u0007H\u00c6\u0003J\u000f\u0010;\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u00c6\u0003J\u000f\u0010<\u001a\b\u0012\u0004\u0012\u00020\f0\tH\u00c6\u0003J\u000f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u000e0\tH\u00c6\u0003J\u000f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00100\tH\u00c6\u0003J\u000f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00120\tH\u00c6\u0003J\u000f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00120\tH\u00c6\u0003J\u000f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00150\tH\u00c6\u0003J\u000f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00170\tH\u00c6\u0003J\u000f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00190\tH\u00c6\u0003J\u000f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u001b0\tH\u00c6\u0003J\t\u0010E\u001a\u00020\u001dH\u00c6\u0003J\t\u0010F\u001a\u00020\u001fH\u00c6\u0003J\u00e5\u0001\u0010G\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\t2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\t2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\t2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\t2\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\t2\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\t2\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\t2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001fH\u00c6\u0001J\u0013\u0010H\u001a\u00020I2\b\u0010J\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010K\u001a\u00020LH\u00d6\u0001J\t\u0010M\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010#R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\'R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010)R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\t\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010)R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\t\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010)R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\t\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010)R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\t\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u0010)R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\t\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u0010)R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\t\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u0010)R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b2\u0010)R\u0011\u0010\u001c\u001a\u00020\u001d\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0011\u0010\u001e\u001a\u00020\u001f\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u00106\u00a8\u0006N"}, d2 = {"Lcom/medmonitoring/core/domain/model/LisinoprilProgramDefinition;", "", "programId", "", "displayName", "medicationName", "defaultDose", "", "metrics", "", "Lcom/medmonitoring/core/domain/model/MetricType;", "metricComponents", "Lcom/medmonitoring/core/domain/model/MetricComponent;", "recordSchema", "Lcom/medmonitoring/core/domain/model/RecordField;", "tagGroups", "Lcom/medmonitoring/core/domain/model/TagGroupDefinition;", "recordScreenBlocks", "Lcom/medmonitoring/core/domain/model/WidgetType;", "statisticsScreenBlocks", "settingsSections", "Lcom/medmonitoring/core/domain/model/SettingsSectionType;", "analyticsRules", "Lcom/medmonitoring/core/domain/model/AnalyticsRuleDefinition;", "reminderTypes", "Lcom/medmonitoring/core/domain/model/ReminderTypeDefinition;", "dataActions", "Lcom/medmonitoring/core/domain/model/DataActionDefinition;", "graphDefinition", "Lcom/medmonitoring/core/domain/model/GraphDefinition;", "saveActionDefinition", "Lcom/medmonitoring/core/domain/model/SaveActionDefinition;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/medmonitoring/core/domain/model/GraphDefinition;Lcom/medmonitoring/core/domain/model/SaveActionDefinition;)V", "getProgramId", "()Ljava/lang/String;", "getDisplayName", "getMedicationName", "getDefaultDose", "()D", "getMetrics", "()Ljava/util/List;", "getMetricComponents", "getRecordSchema", "getTagGroups", "getRecordScreenBlocks", "getStatisticsScreenBlocks", "getSettingsSections", "getAnalyticsRules", "getReminderTypes", "getDataActions", "getGraphDefinition", "()Lcom/medmonitoring/core/domain/model/GraphDefinition;", "getSaveActionDefinition", "()Lcom/medmonitoring/core/domain/model/SaveActionDefinition;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"})
public final class LisinoprilProgramDefinition {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String programId = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String displayName = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String medicationName = null;
    private final double defaultDose = 0.0;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.medmonitoring.core.domain.model.MetricType> metrics = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.medmonitoring.core.domain.model.MetricComponent> metricComponents = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.medmonitoring.core.domain.model.RecordField> recordSchema = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.medmonitoring.core.domain.model.TagGroupDefinition> tagGroups = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.medmonitoring.core.domain.model.WidgetType> recordScreenBlocks = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.medmonitoring.core.domain.model.WidgetType> statisticsScreenBlocks = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.medmonitoring.core.domain.model.SettingsSectionType> settingsSections = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.medmonitoring.core.domain.model.AnalyticsRuleDefinition> analyticsRules = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.medmonitoring.core.domain.model.ReminderTypeDefinition> reminderTypes = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.medmonitoring.core.domain.model.DataActionDefinition> dataActions = null;
    @org.jetbrains.annotations.NotNull()
    private final com.medmonitoring.core.domain.model.GraphDefinition graphDefinition = null;
    @org.jetbrains.annotations.NotNull()
    private final com.medmonitoring.core.domain.model.SaveActionDefinition saveActionDefinition = null;
    
    public LisinoprilProgramDefinition(@org.jetbrains.annotations.NotNull()
    java.lang.String programId, @org.jetbrains.annotations.NotNull()
    java.lang.String displayName, @org.jetbrains.annotations.NotNull()
    java.lang.String medicationName, double defaultDose, @org.jetbrains.annotations.NotNull()
    java.util.List<? extends com.medmonitoring.core.domain.model.MetricType> metrics, @org.jetbrains.annotations.NotNull()
    java.util.List<com.medmonitoring.core.domain.model.MetricComponent> metricComponents, @org.jetbrains.annotations.NotNull()
    java.util.List<? extends com.medmonitoring.core.domain.model.RecordField> recordSchema, @org.jetbrains.annotations.NotNull()
    java.util.List<com.medmonitoring.core.domain.model.TagGroupDefinition> tagGroups, @org.jetbrains.annotations.NotNull()
    java.util.List<? extends com.medmonitoring.core.domain.model.WidgetType> recordScreenBlocks, @org.jetbrains.annotations.NotNull()
    java.util.List<? extends com.medmonitoring.core.domain.model.WidgetType> statisticsScreenBlocks, @org.jetbrains.annotations.NotNull()
    java.util.List<? extends com.medmonitoring.core.domain.model.SettingsSectionType> settingsSections, @org.jetbrains.annotations.NotNull()
    java.util.List<com.medmonitoring.core.domain.model.AnalyticsRuleDefinition> analyticsRules, @org.jetbrains.annotations.NotNull()
    java.util.List<com.medmonitoring.core.domain.model.ReminderTypeDefinition> reminderTypes, @org.jetbrains.annotations.NotNull()
    java.util.List<com.medmonitoring.core.domain.model.DataActionDefinition> dataActions, @org.jetbrains.annotations.NotNull()
    com.medmonitoring.core.domain.model.GraphDefinition graphDefinition, @org.jetbrains.annotations.NotNull()
    com.medmonitoring.core.domain.model.SaveActionDefinition saveActionDefinition) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getProgramId() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getDisplayName() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getMedicationName() {
        return null;
    }
    
    public final double getDefaultDose() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.medmonitoring.core.domain.model.MetricType> getMetrics() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.medmonitoring.core.domain.model.MetricComponent> getMetricComponents() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.medmonitoring.core.domain.model.RecordField> getRecordSchema() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.medmonitoring.core.domain.model.TagGroupDefinition> getTagGroups() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.medmonitoring.core.domain.model.WidgetType> getRecordScreenBlocks() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.medmonitoring.core.domain.model.WidgetType> getStatisticsScreenBlocks() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.medmonitoring.core.domain.model.SettingsSectionType> getSettingsSections() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.medmonitoring.core.domain.model.AnalyticsRuleDefinition> getAnalyticsRules() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.medmonitoring.core.domain.model.ReminderTypeDefinition> getReminderTypes() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.medmonitoring.core.domain.model.DataActionDefinition> getDataActions() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.medmonitoring.core.domain.model.GraphDefinition getGraphDefinition() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.medmonitoring.core.domain.model.SaveActionDefinition getSaveActionDefinition() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.medmonitoring.core.domain.model.WidgetType> component10() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.medmonitoring.core.domain.model.SettingsSectionType> component11() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.medmonitoring.core.domain.model.AnalyticsRuleDefinition> component12() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.medmonitoring.core.domain.model.ReminderTypeDefinition> component13() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.medmonitoring.core.domain.model.DataActionDefinition> component14() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.medmonitoring.core.domain.model.GraphDefinition component15() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.medmonitoring.core.domain.model.SaveActionDefinition component16() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component3() {
        return null;
    }
    
    public final double component4() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.medmonitoring.core.domain.model.MetricType> component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.medmonitoring.core.domain.model.MetricComponent> component6() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.medmonitoring.core.domain.model.RecordField> component7() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.medmonitoring.core.domain.model.TagGroupDefinition> component8() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.medmonitoring.core.domain.model.WidgetType> component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.medmonitoring.core.domain.model.LisinoprilProgramDefinition copy(@org.jetbrains.annotations.NotNull()
    java.lang.String programId, @org.jetbrains.annotations.NotNull()
    java.lang.String displayName, @org.jetbrains.annotations.NotNull()
    java.lang.String medicationName, double defaultDose, @org.jetbrains.annotations.NotNull()
    java.util.List<? extends com.medmonitoring.core.domain.model.MetricType> metrics, @org.jetbrains.annotations.NotNull()
    java.util.List<com.medmonitoring.core.domain.model.MetricComponent> metricComponents, @org.jetbrains.annotations.NotNull()
    java.util.List<? extends com.medmonitoring.core.domain.model.RecordField> recordSchema, @org.jetbrains.annotations.NotNull()
    java.util.List<com.medmonitoring.core.domain.model.TagGroupDefinition> tagGroups, @org.jetbrains.annotations.NotNull()
    java.util.List<? extends com.medmonitoring.core.domain.model.WidgetType> recordScreenBlocks, @org.jetbrains.annotations.NotNull()
    java.util.List<? extends com.medmonitoring.core.domain.model.WidgetType> statisticsScreenBlocks, @org.jetbrains.annotations.NotNull()
    java.util.List<? extends com.medmonitoring.core.domain.model.SettingsSectionType> settingsSections, @org.jetbrains.annotations.NotNull()
    java.util.List<com.medmonitoring.core.domain.model.AnalyticsRuleDefinition> analyticsRules, @org.jetbrains.annotations.NotNull()
    java.util.List<com.medmonitoring.core.domain.model.ReminderTypeDefinition> reminderTypes, @org.jetbrains.annotations.NotNull()
    java.util.List<com.medmonitoring.core.domain.model.DataActionDefinition> dataActions, @org.jetbrains.annotations.NotNull()
    com.medmonitoring.core.domain.model.GraphDefinition graphDefinition, @org.jetbrains.annotations.NotNull()
    com.medmonitoring.core.domain.model.SaveActionDefinition saveActionDefinition) {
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