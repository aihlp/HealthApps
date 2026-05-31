package com.medmonitoring.core.config;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u0016\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u0016\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0019J\u0016\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u000bJ\u0016\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u000bJ\u0016\u0010 \u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\"J\u0018\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u000bH\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0006\"\u0004\b\u0007\u0010\bR&\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010\u00a8\u0006&"}, d2 = {"Lcom/medmonitoring/core/config/ConfigStrictMode;", "", "<init>", "()V", "isDebug", "", "()Z", "setDebug", "(Z)V", "localLogger", "Lkotlin/Function1;", "", "", "getLocalLogger", "()Lkotlin/jvm/functions/Function1;", "setLocalLogger", "(Lkotlin/jvm/functions/Function1;)V", "assertRecordWidgetAllowed", "ui", "Lcom/medmonitoring/core/domain/model/LisinoprilUiDefinition;", "widget", "Lcom/medmonitoring/core/domain/model/WidgetType;", "assertStatisticsWidgetAllowed", "assertSettingsSectionAllowed", "section", "Lcom/medmonitoring/core/domain/model/SettingsSectionType;", "assertTagGroupAllowed", "program", "Lcom/medmonitoring/core/domain/model/LisinoprilProgramDefinition;", "groupId", "assertAnalyticsRuleAllowed", "ruleId", "assertDataActionAllowed", "action", "Lcom/medmonitoring/core/domain/model/DataActionType;", "assertAllowed", "allowed", "message", "app_release"})
public final class ConfigStrictMode {
    private static boolean isDebug = true;
    @org.jetbrains.annotations.NotNull()
    private static kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> localLogger;
    @org.jetbrains.annotations.NotNull()
    public static final com.medmonitoring.core.config.ConfigStrictMode INSTANCE = null;
    
    private ConfigStrictMode() {
        super();
    }
    
    public final boolean isDebug() {
        return false;
    }
    
    public final void setDebug(boolean p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> getLocalLogger() {
        return null;
    }
    
    public final void setLocalLogger(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> p0) {
    }
    
    public final boolean assertRecordWidgetAllowed(@org.jetbrains.annotations.NotNull()
    com.medmonitoring.core.domain.model.LisinoprilUiDefinition ui, @org.jetbrains.annotations.NotNull()
    com.medmonitoring.core.domain.model.WidgetType widget) {
        return false;
    }
    
    public final boolean assertStatisticsWidgetAllowed(@org.jetbrains.annotations.NotNull()
    com.medmonitoring.core.domain.model.LisinoprilUiDefinition ui, @org.jetbrains.annotations.NotNull()
    com.medmonitoring.core.domain.model.WidgetType widget) {
        return false;
    }
    
    public final boolean assertSettingsSectionAllowed(@org.jetbrains.annotations.NotNull()
    com.medmonitoring.core.domain.model.LisinoprilUiDefinition ui, @org.jetbrains.annotations.NotNull()
    com.medmonitoring.core.domain.model.SettingsSectionType section) {
        return false;
    }
    
    public final boolean assertTagGroupAllowed(@org.jetbrains.annotations.NotNull()
    com.medmonitoring.core.domain.model.LisinoprilProgramDefinition program, @org.jetbrains.annotations.NotNull()
    java.lang.String groupId) {
        return false;
    }
    
    public final boolean assertAnalyticsRuleAllowed(@org.jetbrains.annotations.NotNull()
    com.medmonitoring.core.domain.model.LisinoprilProgramDefinition program, @org.jetbrains.annotations.NotNull()
    java.lang.String ruleId) {
        return false;
    }
    
    public final boolean assertDataActionAllowed(@org.jetbrains.annotations.NotNull()
    com.medmonitoring.core.domain.model.LisinoprilProgramDefinition program, @org.jetbrains.annotations.NotNull()
    com.medmonitoring.core.domain.model.DataActionType action) {
        return false;
    }
    
    private final boolean assertAllowed(boolean allowed, java.lang.String message) {
        return false;
    }
}