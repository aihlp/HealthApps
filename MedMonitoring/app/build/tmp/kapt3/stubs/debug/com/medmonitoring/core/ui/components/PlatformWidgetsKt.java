package com.medmonitoring.core.ui.components;

@kotlin.Metadata(mv = {2, 2, 0}, k = 2, xi = 48, d1 = {"\u0000^\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a(\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007\u001a\'\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0003\u00a2\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0012\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\rH\u0003\u00a2\u0006\u0004\b\u0014\u0010\u0015\u001a\u001e\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\u001a\u0015\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u000bH\u0002\u00a2\u0006\u0002\u0010\u001c\u001aG\u0010\u001d\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020!2\u0014\u0010\"\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0012\u0004\u0012\u00020\u00010#2\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007\u00a2\u0006\u0002\u0010$\u001aG\u0010%\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020!2\u0014\u0010\"\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0012\u0004\u0012\u00020\u00010#2\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007\u00a2\u0006\u0002\u0010$\u00a8\u0006&"}, d2 = {"GraphWidget", "", "records", "", "Lcom/medmonitoring/core/domain/model/LisinoprilRecord;", "definition", "Lcom/medmonitoring/core/domain/model/GraphDefinition;", "modifier", "Landroidx/compose/ui/Modifier;", "ChartLegendItem", "label", "", "color", "Landroidx/compose/ui/graphics/Color;", "shape", "Lcom/medmonitoring/core/ui/components/LegendShape;", "ChartLegendItem-bw27NRU", "(Ljava/lang/String;JLcom/medmonitoring/core/ui/components/LegendShape;)V", "rememberValueBadge", "Lcom/patrykandpatrick/vico/core/common/component/TextComponent;", "rememberValueBadge-8_81llA", "(J)Lcom/patrykandpatrick/vico/core/common/component/TextComponent;", "buildGraphRange", "Lcom/medmonitoring/core/ui/components/GraphRange;", "values", "", "seriesColor", "id", "(Ljava/lang/String;)J", "NumberStepper", "value", "", "range", "Lkotlin/ranges/IntRange;", "onChange", "Lkotlin/Function1;", "(Ljava/lang/String;Ljava/lang/Integer;Lkotlin/ranges/IntRange;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;)V", "CompactNumberStepper", "app_debug"})
public final class PlatformWidgetsKt {
    
    @androidx.compose.runtime.Composable()
    public static final void GraphWidget(@org.jetbrains.annotations.NotNull()
    java.util.List<com.medmonitoring.core.domain.model.LisinoprilRecord> records, @org.jetbrains.annotations.NotNull()
    com.medmonitoring.core.domain.model.GraphDefinition definition, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
    
    private static final com.medmonitoring.core.ui.components.GraphRange buildGraphRange(java.util.List<java.lang.Double> values, com.medmonitoring.core.domain.model.GraphDefinition definition) {
        return null;
    }
    
    private static final long seriesColor(java.lang.String id) {
        return 0L;
    }
    
    @androidx.compose.runtime.Composable()
    public static final void NumberStepper(@org.jetbrains.annotations.NotNull()
    java.lang.String label, @org.jetbrains.annotations.Nullable()
    java.lang.Integer value, @org.jetbrains.annotations.NotNull()
    kotlin.ranges.IntRange range, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> onChange, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void CompactNumberStepper(@org.jetbrains.annotations.NotNull()
    java.lang.String label, @org.jetbrains.annotations.Nullable()
    java.lang.Integer value, @org.jetbrains.annotations.NotNull()
    kotlin.ranges.IntRange range, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> onChange, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
}