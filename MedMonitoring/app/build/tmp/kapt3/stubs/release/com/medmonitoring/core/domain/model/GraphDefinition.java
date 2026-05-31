package com.medmonitoring.core.domain.model;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b4\b\u0086\b\u0018\u00002\u00020\u0001B\u00a5\u0001\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0015\u001a\u00020\n\u0012\b\b\u0002\u0010\u0016\u001a\u00020\n\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u000f\u00a2\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H\u00c6\u0003J\t\u00100\u001a\u00020\bH\u00c6\u0003J\t\u00101\u001a\u00020\nH\u00c6\u0003J\t\u00102\u001a\u00020\nH\u00c6\u0003J\t\u00103\u001a\u00020\nH\u00c6\u0003J\t\u00104\u001a\u00020\nH\u00c6\u0003J\t\u00105\u001a\u00020\u000fH\u00c6\u0003J\t\u00106\u001a\u00020\u000fH\u00c6\u0003J\t\u00107\u001a\u00020\u000fH\u00c6\u0003J\t\u00108\u001a\u00020\u000fH\u00c6\u0003J\t\u00109\u001a\u00020\u000fH\u00c6\u0003J\t\u0010:\u001a\u00020\u000fH\u00c6\u0003J\t\u0010;\u001a\u00020\nH\u00c6\u0003J\t\u0010<\u001a\u00020\nH\u00c6\u0003J\t\u0010=\u001a\u00020\u000fH\u00c6\u0003J\u00b5\u0001\u0010>\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u000f2\b\b\u0002\u0010\u0015\u001a\u00020\n2\b\b\u0002\u0010\u0016\u001a\u00020\n2\b\b\u0002\u0010\u0017\u001a\u00020\u000fH\u00c6\u0001J\u0013\u0010?\u001a\u00020\u000f2\b\u0010@\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010A\u001a\u00020\nH\u00d6\u0001J\t\u0010B\u001a\u00020\u0004H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000b\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0011\u0010\f\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010 R\u0011\u0010\r\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010 R\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0011\u0010\u0011\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\'\u0010%R\u0011\u0010\u0012\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010%R\u0011\u0010\u0013\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010%R\u0011\u0010\u0014\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010%R\u0011\u0010\u0015\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010 R\u0011\u0010\u0016\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010 R\u0011\u0010\u0017\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010%\u00a8\u0006C"}, d2 = {"Lcom/medmonitoring/core/domain/model/GraphDefinition;", "", "metrics", "", "", "series", "Lcom/medmonitoring/core/domain/model/GraphSeriesDefinition;", "yAxisStrategy", "Lcom/medmonitoring/core/domain/model/AxisScaleStrategy;", "minPadding", "", "maxPadding", "visibleRecordCount", "recordSlotWidthDp", "horizontalPastScroll", "", "showGrid", "showAxisLabels", "showLegend", "showTapMarker", "showValueLabels", "eventMarkerSizeDp", "eventLaneGapDp", "pulseBarsInBackground", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/medmonitoring/core/domain/model/AxisScaleStrategy;IIIIZZZZZZIIZ)V", "getMetrics", "()Ljava/util/List;", "getSeries", "getYAxisStrategy", "()Lcom/medmonitoring/core/domain/model/AxisScaleStrategy;", "getMinPadding", "()I", "getMaxPadding", "getVisibleRecordCount", "getRecordSlotWidthDp", "getHorizontalPastScroll", "()Z", "getShowGrid", "getShowAxisLabels", "getShowLegend", "getShowTapMarker", "getShowValueLabels", "getEventMarkerSizeDp", "getEventLaneGapDp", "getPulseBarsInBackground", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "equals", "other", "hashCode", "toString", "app_release"})
public final class GraphDefinition {
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.String> metrics = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.medmonitoring.core.domain.model.GraphSeriesDefinition> series = null;
    @org.jetbrains.annotations.NotNull()
    private final com.medmonitoring.core.domain.model.AxisScaleStrategy yAxisStrategy = null;
    private final int minPadding = 0;
    private final int maxPadding = 0;
    private final int visibleRecordCount = 0;
    private final int recordSlotWidthDp = 0;
    private final boolean horizontalPastScroll = false;
    private final boolean showGrid = false;
    private final boolean showAxisLabels = false;
    private final boolean showLegend = false;
    private final boolean showTapMarker = false;
    private final boolean showValueLabels = false;
    private final int eventMarkerSizeDp = 0;
    private final int eventLaneGapDp = 0;
    private final boolean pulseBarsInBackground = false;
    
    public GraphDefinition(@org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> metrics, @org.jetbrains.annotations.NotNull()
    java.util.List<com.medmonitoring.core.domain.model.GraphSeriesDefinition> series, @org.jetbrains.annotations.NotNull()
    com.medmonitoring.core.domain.model.AxisScaleStrategy yAxisStrategy, int minPadding, int maxPadding, int visibleRecordCount, int recordSlotWidthDp, boolean horizontalPastScroll, boolean showGrid, boolean showAxisLabels, boolean showLegend, boolean showTapMarker, boolean showValueLabels, int eventMarkerSizeDp, int eventLaneGapDp, boolean pulseBarsInBackground) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> getMetrics() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.medmonitoring.core.domain.model.GraphSeriesDefinition> getSeries() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.medmonitoring.core.domain.model.AxisScaleStrategy getYAxisStrategy() {
        return null;
    }
    
    public final int getMinPadding() {
        return 0;
    }
    
    public final int getMaxPadding() {
        return 0;
    }
    
    public final int getVisibleRecordCount() {
        return 0;
    }
    
    public final int getRecordSlotWidthDp() {
        return 0;
    }
    
    public final boolean getHorizontalPastScroll() {
        return false;
    }
    
    public final boolean getShowGrid() {
        return false;
    }
    
    public final boolean getShowAxisLabels() {
        return false;
    }
    
    public final boolean getShowLegend() {
        return false;
    }
    
    public final boolean getShowTapMarker() {
        return false;
    }
    
    public final boolean getShowValueLabels() {
        return false;
    }
    
    public final int getEventMarkerSizeDp() {
        return 0;
    }
    
    public final int getEventLaneGapDp() {
        return 0;
    }
    
    public final boolean getPulseBarsInBackground() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> component1() {
        return null;
    }
    
    public final boolean component10() {
        return false;
    }
    
    public final boolean component11() {
        return false;
    }
    
    public final boolean component12() {
        return false;
    }
    
    public final boolean component13() {
        return false;
    }
    
    public final int component14() {
        return 0;
    }
    
    public final int component15() {
        return 0;
    }
    
    public final boolean component16() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.medmonitoring.core.domain.model.GraphSeriesDefinition> component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.medmonitoring.core.domain.model.AxisScaleStrategy component3() {
        return null;
    }
    
    public final int component4() {
        return 0;
    }
    
    public final int component5() {
        return 0;
    }
    
    public final int component6() {
        return 0;
    }
    
    public final int component7() {
        return 0;
    }
    
    public final boolean component8() {
        return false;
    }
    
    public final boolean component9() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.medmonitoring.core.domain.model.GraphDefinition copy(@org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> metrics, @org.jetbrains.annotations.NotNull()
    java.util.List<com.medmonitoring.core.domain.model.GraphSeriesDefinition> series, @org.jetbrains.annotations.NotNull()
    com.medmonitoring.core.domain.model.AxisScaleStrategy yAxisStrategy, int minPadding, int maxPadding, int visibleRecordCount, int recordSlotWidthDp, boolean horizontalPastScroll, boolean showGrid, boolean showAxisLabels, boolean showLegend, boolean showTapMarker, boolean showValueLabels, int eventMarkerSizeDp, int eventLaneGapDp, boolean pulseBarsInBackground) {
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