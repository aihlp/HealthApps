package com.medmonitoring.app;

@kotlin.Metadata(mv = {2, 2, 0}, k = 2, xi = 48, d1 = {"\u0000\u00a4\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001b\u0010\u0000\u001a\u00020\u00012\u0011\u0010\u0002\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003\u00a2\u0006\u0002\b\u0004H\u0003\u001a\u0010\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0003\u001a\u0010\u0010\b\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0003\u001a\u0014\u0010\t\u001a\u00020\n*\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002\u001a\u0010\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0003\u001a8\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u000b2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00010\u00122\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u0012H\u0003\u001a$\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u000b2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u0012H\u0003\u001a6\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u000b2$\u0010\u0016\u001a \u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0012\u0004\u0012\u00020\u00010\u0018H\u0003\u001a6\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u000b2$\u0010\u0016\u001a \u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0012\u0004\u0012\u00020\u00010\u0018H\u0003\u001a*\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0018\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u001e0\u001dH\u0003\u001a$\u0010\u001f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u000b2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u0012H\u0003\u001aC\u0010 \u001a\u00020\u00012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\"\u001a\u00020#2\u001c\u0010\u0002\u001a\u0018\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00010\u0012\u00a2\u0006\u0002\b\u0004\u00a2\u0006\u0002\b%H\u0003\u00a2\u0006\u0004\b&\u0010\'\u001a\u0010\u0010(\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0003\u001a\u0016\u0010)\u001a\u00020\u00012\f\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u001dH\u0003\u001a\u0010\u0010,\u001a\u00020\u00012\u0006\u0010-\u001a\u00020+H\u0003\u001a\u0016\u0010.\u001a\u00020\u00012\f\u0010/\u001a\b\u0012\u0004\u0012\u0002000\u001dH\u0003\u001a\u0010\u00101\u001a\u00020\u00012\u0006\u00102\u001a\u000200H\u0003\u001a8\u00103\u001a\u00020\u00012\f\u00104\u001a\b\u0012\u0004\u0012\u0002050\u001d2\f\u00106\u001a\b\u0012\u0004\u0012\u0002070\u001d2\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u0012H\u0003\u001a,\u00109\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020#0\u001e0\u001d*\u0002052\f\u0010:\u001a\b\u0012\u0004\u0012\u0002070\u001dH\u0002\u001a\u0011\u0010;\u001a\u00020#*\u00020<H\u0003\u00a2\u0006\u0002\u0010=\u001a\u0011\u0010>\u001a\u00020#*\u000207H\u0002\u00a2\u0006\u0002\u0010?\u001a\u000e\u0010@\u001a\u0004\u0018\u00010#*\u00020\nH\u0002\u001a\u001f\u0010A\u001a\u00020\u00012\u0006\u0010B\u001a\u00020\n2\u0006\u0010C\u001a\u00020#H\u0003\u00a2\u0006\u0004\bD\u0010E\u001a5\u0010F\u001a\u00020\u00012\u0006\u0010B\u001a\u00020\n2\u0006\u0010C\u001a\u00020#2\u0006\u0010G\u001a\u00020H2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003\u00a2\u0006\u0004\bJ\u0010K\u001a\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020\n0\u001d*\u0002052\u0006\u0010M\u001a\u00020\nH\u0002\u001a\u001e\u0010N\u001a\u00020\u00012\u0006\u0010B\u001a\u00020\n2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020\n0\u001dH\u0003\u001a\u001e\u0010P\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003\u001a.\u0010R\u001a\u00020\u00012\u0006\u0010S\u001a\u00020T2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010U\u001a\u00020V2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020X0\u001dH\u0003\u001a\u0018\u0010Y\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010U\u001a\u00020VH\u0003\u001a&\u0010Z\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010U\u001a\u00020V2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020X0\u001dH\u0003\u001a2\u0010[\u001a\u00020\u00012\u0006\u0010\\\u001a\u00020X2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0012\u0010]\u001a\u000e\u0012\u0004\u0012\u00020X\u0012\u0004\u0012\u00020\u00010\u0012H\u0003\u00a8\u0006^"}, d2 = {"LisinoprilMaterialTheme", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "LisinoprilApp", "viewModel", "Lcom/medmonitoring/app/ui/MedViewModel;", "RecordScreen", "saveLabel", "", "Lcom/medmonitoring/app/ui/RecordInputState;", "definition", "Lcom/medmonitoring/core/domain/model/SaveActionDefinition;", "DateTimeRow", "MedicationBlock", "state", "onStatusChange", "Lkotlin/Function1;", "Lcom/medmonitoring/core/domain/model/MedicationStatus;", "onDoseChange", "DoseBlock", "onChange", "BloodPressureBlock", "Lkotlin/Function3;", "", "PulseBlock", "TagGroupsBlock", "customTags", "", "Lkotlin/Pair;", "NoteBlock", "Section", "title", "titleColor", "Landroidx/compose/ui/graphics/Color;", "Landroidx/compose/foundation/layout/ColumnScope;", "Lkotlin/ExtensionFunctionType;", "Section-bw27NRU", "(Ljava/lang/String;JLandroidx/compose/runtime/internal/ComposableFunction1;)V", "StatisticsScreen", "KeyMetricsSection", "metrics", "Lcom/medmonitoring/core/domain/model/StatisticMetric;", "MetricTile", "metric", "FindingsCarousel", "findings", "Lcom/medmonitoring/core/domain/model/FindingCardModel;", "FindingCard", "finding", "HistoryCards", "records", "Lcom/medmonitoring/core/domain/model/LisinoprilRecord;", "tagGroups", "Lcom/medmonitoring/core/domain/model/TagGroupDefinition;", "onDelete", "tagsWithRoles", "groups", "metricChipColor", "Lcom/medmonitoring/core/domain/model/FindingSeverity;", "(Lcom/medmonitoring/core/domain/model/FindingSeverity;)J", "configColor", "(Lcom/medmonitoring/core/domain/model/TagGroupDefinition;)J", "toComposeColor", "CompactTagChip", "label", "color", "CompactTagChip-4WTKRHQ", "(Ljava/lang/String;J)V", "SelectableTagChip", "selected", "", "onClick", "SelectableTagChip-RPmYEkk", "(Ljava/lang/String;JZLkotlin/jvm/functions/Function0;)V", "tagsForGroup", "groupId", "TagLine", "tags", "SettingsSheet", "onDismiss", "SettingsSection", "section", "Lcom/medmonitoring/core/domain/model/SettingsSectionType;", "context", "Landroid/content/Context;", "reminders", "Lcom/medmonitoring/core/storage/entity/ReminderEntity;", "DataExportImportSettings", "RemindersSettings", "ReminderEditorDialog", "initial", "onSave", "app_release"})
public final class MainActivityKt {
    
    @androidx.compose.runtime.Composable()
    private static final void LisinoprilMaterialTheme(androidx.compose.runtime.internal.ComposableFunction0<kotlin.Unit> content) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    private static final void LisinoprilApp(com.medmonitoring.app.ui.MedViewModel viewModel) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.foundation.layout.ExperimentalLayoutApi.class})
    @androidx.compose.runtime.Composable()
    private static final void RecordScreen(com.medmonitoring.app.ui.MedViewModel viewModel) {
    }
    
    private static final java.lang.String saveLabel(com.medmonitoring.app.ui.RecordInputState $this$saveLabel, com.medmonitoring.core.domain.model.SaveActionDefinition definition) {
        return null;
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    private static final void DateTimeRow(com.medmonitoring.app.ui.MedViewModel viewModel) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    private static final void MedicationBlock(com.medmonitoring.app.ui.RecordInputState state, kotlin.jvm.functions.Function1<? super com.medmonitoring.core.domain.model.MedicationStatus, kotlin.Unit> onStatusChange, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onDoseChange) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void DoseBlock(com.medmonitoring.app.ui.RecordInputState state, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onChange) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void BloodPressureBlock(com.medmonitoring.app.ui.RecordInputState state, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super java.lang.Integer, ? super java.lang.Integer, kotlin.Unit> onChange) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void PulseBlock(com.medmonitoring.app.ui.RecordInputState state, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super java.lang.Integer, ? super java.lang.Integer, kotlin.Unit> onChange) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.foundation.layout.ExperimentalLayoutApi.class})
    @androidx.compose.runtime.Composable()
    private static final void TagGroupsBlock(com.medmonitoring.app.ui.MedViewModel viewModel, java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> customTags) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void NoteBlock(com.medmonitoring.app.ui.RecordInputState state, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onChange) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void StatisticsScreen(com.medmonitoring.app.ui.MedViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void KeyMetricsSection(java.util.List<com.medmonitoring.core.domain.model.StatisticMetric> metrics) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void MetricTile(com.medmonitoring.core.domain.model.StatisticMetric metric) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void FindingsCarousel(java.util.List<com.medmonitoring.core.domain.model.FindingCardModel> findings) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.foundation.layout.ExperimentalLayoutApi.class})
    @androidx.compose.runtime.Composable()
    private static final void FindingCard(com.medmonitoring.core.domain.model.FindingCardModel finding) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void HistoryCards(java.util.List<com.medmonitoring.core.domain.model.LisinoprilRecord> records, java.util.List<com.medmonitoring.core.domain.model.TagGroupDefinition> tagGroups, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onDelete) {
    }
    
    private static final java.util.List<kotlin.Pair<java.lang.String, androidx.compose.ui.graphics.Color>> tagsWithRoles(com.medmonitoring.core.domain.model.LisinoprilRecord $this$tagsWithRoles, java.util.List<com.medmonitoring.core.domain.model.TagGroupDefinition> groups) {
        return null;
    }
    
    @androidx.compose.runtime.Composable()
    private static final long metricChipColor(com.medmonitoring.core.domain.model.FindingSeverity $this$metricChipColor) {
        return 0L;
    }
    
    private static final long configColor(com.medmonitoring.core.domain.model.TagGroupDefinition $this$configColor) {
        return 0L;
    }
    
    private static final androidx.compose.ui.graphics.Color toComposeColor(java.lang.String $this$toComposeColor) {
        return null;
    }
    
    private static final java.util.List<java.lang.String> tagsForGroup(com.medmonitoring.core.domain.model.LisinoprilRecord $this$tagsForGroup, java.lang.String groupId) {
        return null;
    }
    
    @androidx.compose.runtime.Composable()
    private static final void TagLine(java.lang.String label, java.util.List<java.lang.String> tags) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    private static final void SettingsSheet(com.medmonitoring.app.ui.MedViewModel viewModel, kotlin.jvm.functions.Function0<kotlin.Unit> onDismiss) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void SettingsSection(com.medmonitoring.core.domain.model.SettingsSectionType section, com.medmonitoring.app.ui.MedViewModel viewModel, android.content.Context context, java.util.List<com.medmonitoring.core.storage.entity.ReminderEntity> reminders) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void DataExportImportSettings(com.medmonitoring.app.ui.MedViewModel viewModel, android.content.Context context) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void RemindersSettings(com.medmonitoring.app.ui.MedViewModel viewModel, android.content.Context context, java.util.List<com.medmonitoring.core.storage.entity.ReminderEntity> reminders) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    private static final void ReminderEditorDialog(com.medmonitoring.core.storage.entity.ReminderEntity initial, kotlin.jvm.functions.Function0<kotlin.Unit> onDismiss, kotlin.jvm.functions.Function1<? super com.medmonitoring.core.storage.entity.ReminderEntity, kotlin.Unit> onSave) {
    }
}