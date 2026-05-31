package com.medmonitoring.app

import android.app.AlarmManager
import android.content.Context
import android.os.Build
import android.os.Bundle
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.isSystemInDarkTheme
import com.medmonitoring.app.ui.MedViewModel
import com.medmonitoring.app.ui.RecordInputState
import com.medmonitoring.core.config.ConfigAudit
import com.medmonitoring.core.config.ConfigStrictMode
import com.medmonitoring.core.domain.model.*
import com.medmonitoring.core.reminders.scheduleAlarm
import com.medmonitoring.core.storage.entity.ReminderEntity
import com.medmonitoring.core.ui.components.GraphWidget
import com.medmonitoring.core.ui.components.NumberStepper
import dagger.hilt.android.AndroidEntryPoint
import java.time.Instant
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.util.Calendar
import java.util.Locale
import java.util.UUID
import kotlinx.coroutines.launch

private object AppSpacing {
    val xs = 4.dp
    val sm = 8.dp
    val chipGap = 8.dp
    val md = 16.dp
    val lg = 24.dp
    val sectionGap = 20.dp
}

private object AppText {
    private val isRussian: Boolean
        get() = Locale.getDefault().language.equals("ru", ignoreCase = true)

    fun get(en: String, ru: String): String = if (isRussian) ru else en
}

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val viewModel: MedViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        ConfigStrictMode.isDebug = BuildConfig.DEBUG
        val auditErrors = ConfigAudit.validate(viewModel.program, viewModel.uiDefinition)
        if (BuildConfig.DEBUG && auditErrors.isNotEmpty()) error(auditErrors.joinToString("\n"))
        setContent {
            LisinoprilMaterialTheme {
                LisinoprilApp(viewModel)
            }
        }
    }
}

@Composable
private fun LisinoprilMaterialTheme(content: @Composable () -> Unit) {
    val context = LocalContext.current
    val darkTheme = isSystemInDarkTheme()
    val colorScheme = when {
        Build.VERSION.SDK_INT >= Build.VERSION_CODES.S && darkTheme -> dynamicDarkColorScheme(context)
        Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> dynamicLightColorScheme(context)
        darkTheme -> darkColorScheme()
        else -> lightColorScheme()
    }
    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography(),
        shapes = Shapes(),
        content = content
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun LisinoprilApp(viewModel: MedViewModel) {
    var tab by remember { mutableStateOf(0) }
    var showSettings by remember { mutableStateOf(false) }
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(AppText.get(viewModel.program.displayName, "Монитор Лизиноприла")) },
                actions = {
                    IconButton(onClick = { showSettings = true }) {
                        Icon(Icons.Default.Settings, contentDescription = AppText.get("Settings", "Настройки"))
                    }
                }
            )
        }
    ) { padding ->
        Column(Modifier.padding(padding).fillMaxSize()) {
            PrimaryTabRow(selectedTabIndex = tab) {
                Tab(selected = tab == 0, onClick = { tab = 0 }, text = { Text(AppText.get("RECORD", "ЗАПИСЬ")) })
                Tab(selected = tab == 1, onClick = { tab = 1 }, text = { Text(AppText.get("STATISTICS", "СТАТИСТИКА")) })
            }
            if (tab == 0) RecordScreen(viewModel) else StatisticsScreen(viewModel)
        }
    }
    if (showSettings) SettingsSheet(viewModel, onDismiss = { showSettings = false })
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun RecordScreen(viewModel: MedViewModel) {
    val records by viewModel.records.collectAsState()
    val customTags by viewModel.customTags.collectAsState()
    val state = viewModel.input.value
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    Scaffold(
        contentWindowInsets = WindowInsets.safeDrawing,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        floatingActionButton = {
            if (ConfigStrictMode.assertRecordWidgetAllowed(viewModel.uiDefinition, WidgetType.SaveButtonWidget)) {
                ExtendedFloatingActionButton(
                    onClick = {
                        viewModel.saveRecord()
                        scope.launch { snackbarHostState.showSnackbar(AppText.get("Record saved", "Запись сохранена")) }
                    },
                    text = { Text(state.saveLabel(viewModel.program.saveActionDefinition)) },
                    icon = {}
                )
            }
        },
        floatingActionButtonPosition = FabPosition.End
    ) { padding ->
        Column(
            Modifier
                .padding(padding)
                .navigationBarsPadding()
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = AppSpacing.md, vertical = AppSpacing.sm),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.md)
        ) {
            var medicationBlockRendered = false
            viewModel.uiDefinition.recordBlocks.filterNot { it.type == WidgetType.SaveButtonWidget }.forEach { block ->
                if (!ConfigStrictMode.assertRecordWidgetAllowed(viewModel.uiDefinition, block.type)) return@forEach
                when (block.type) {
                    WidgetType.GraphWidget -> GraphWidget(records, viewModel.program.graphDefinition)
                    WidgetType.DateTimeWidget -> DateTimeRow(viewModel)
                    WidgetType.MedicationStatusWidget -> {
                        MedicationBlock(state, viewModel::setMedicationStatus, viewModel::setDose)
                        medicationBlockRendered = true
                    }
                    WidgetType.DoseWidget -> Unit
                    WidgetType.BloodPressureWidget -> BloodPressureBlock(state, viewModel::setBloodPressure)
                    WidgetType.PulseWidget -> PulseBlock(state, viewModel::setBloodPressure)
                    WidgetType.BloodPressurePulseWidget -> {
                        BloodPressureBlock(state, viewModel::setBloodPressure)
                        PulseBlock(state, viewModel::setBloodPressure)
                    }
                    WidgetType.TagGroupsWidget -> TagGroupsBlock(viewModel, customTags.map { it.groupId to it.label })
                    WidgetType.NoteWidget -> NoteBlock(state, viewModel::setNote)
                    else -> Unit
                }
            }
            Spacer(Modifier.height(96.dp))
        }
    }
}

private fun RecordInputState.saveLabel(definition: SaveActionDefinition): String {
    val sys = systolic
    val dia = diastolic
    val pulseValue = pulse
    if (sys == null || dia == null || pulseValue == null) return definition.fallbackText
    return definition.previewPattern
        .replace("{sys}", sys.toString())
        .replace("{dia}", dia.toString())
        .replace("{pulse}", pulseValue.toString())
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DateTimeRow(viewModel: MedViewModel) {
    var showDatePicker by remember { mutableStateOf(false) }
    var showTimePicker by remember { mutableStateOf(false) }
    var pendingDate by remember { mutableStateOf<LocalDate?>(null) }
    val zoneId = ZoneId.systemDefault()
    val current = viewModel.input.value.timestamp.atZone(zoneId)
    val datePickerState = rememberDatePickerState(initialSelectedDateMillis = current.toInstant().toEpochMilli())
    val timePickerState = rememberTimePickerState(initialHour = current.hour, initialMinute = current.minute, is24Hour = true)
    Section {
        ListItem(
            headlineContent = { Text("Record ${viewModel.formattedTimestamp()}", style = MaterialTheme.typography.titleMedium) },
            trailingContent = {
                IconButton(onClick = { showDatePicker = true }) {
                    Icon(Icons.Default.Edit, contentDescription = AppText.get("Edit date and time", "Изменить дату и время"))
                }
            },
            modifier = Modifier.fillMaxWidth()
        )
    }
    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    val millis = datePickerState.selectedDateMillis ?: current.toInstant().toEpochMilli()
                    pendingDate = Instant.ofEpochMilli(millis).atZone(zoneId).toLocalDate()
                    showDatePicker = false
                    showTimePicker = true
                }) { Text(AppText.get("OK", "ОК")) }
            },
            dismissButton = { TextButton(onClick = { showDatePicker = false }) { Text(AppText.get("Cancel", "Отмена")) } }
        ) {
            DatePicker(state = datePickerState)
        }
    }
    if (showTimePicker) {
        AlertDialog(
            onDismissRequest = { showTimePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    val date = pendingDate ?: current.toLocalDate()
                    val time = LocalTime.of(timePickerState.hour, timePickerState.minute)
                    viewModel.setTimestamp(ZonedDateTime.of(date, time, zoneId).toInstant())
                    showTimePicker = false
                }) { Text(AppText.get("OK", "ОК")) }
            },
            dismissButton = { TextButton(onClick = { showTimePicker = false }) { Text(AppText.get("Cancel", "Отмена")) } },
            text = { TimePicker(state = timePickerState) }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MedicationBlock(
    state: RecordInputState,
    onStatusChange: (MedicationStatus) -> Unit,
    onDoseChange: (String) -> Unit
) {
    var showDoseEditor by remember { mutableStateOf(false) }
    Section {
        Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.sm)) {
            ListItem(
                headlineContent = { Text(AppText.get("Medication", "Препарат"), fontWeight = FontWeight.SemiBold) },
                supportingContent = { Text("Lisinopril ${state.doseText.ifBlank { "10" }} mg") },
                trailingContent = {
                    IconButton(onClick = { showDoseEditor = true }) {
                        Icon(Icons.Default.Edit, contentDescription = AppText.get("Edit medication", "Изменить препарат"))
                    }
                }
            )
            SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
                SegmentedButton(
                    selected = state.medicationStatus == MedicationStatus.TAKEN,
                    onClick = { onStatusChange(MedicationStatus.TAKEN) },
                    shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
                    label = { Text(AppText.get("TAKEN", "ПРИНЯТ")) }
                )
                SegmentedButton(
                    selected = state.medicationStatus == MedicationStatus.MISSED,
                    onClick = { onStatusChange(MedicationStatus.MISSED) },
                    shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
                    label = { Text(AppText.get("MISSED", "ПРОПУЩЕН")) }
                )
            }
        }
    }
    if (showDoseEditor) {
        AlertDialog(
            onDismissRequest = { showDoseEditor = false },
            title = { Text(AppText.get("Dose", "Доза")) },
            text = { DoseBlock(state, onDoseChange) },
            confirmButton = { TextButton(onClick = { showDoseEditor = false }) { Text(AppText.get("OK", "ОК")) } },
            dismissButton = { TextButton(onClick = { showDoseEditor = false }) { Text(AppText.get("Cancel", "Отмена")) } }
        )
    }
}
@Composable
private fun DoseBlock(state: RecordInputState, onChange: (String) -> Unit) {
    OutlinedTextField(
        value = state.doseText,
        onValueChange = onChange,
        label = { Text(AppText.get("Dose", "Доза")) },
        suffix = { Text("mg") },
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
    )
}

@Composable
private fun BloodPressureBlock(state: RecordInputState, onChange: (Int?, Int?, Int?) -> Unit) {
    Section(title = AppText.get("Blood Pressure", "Артериальное давление")) {
        Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.sm)) {
            NumberStepper("SYS", state.systolic, 70..220, { onChange(it, state.diastolic, state.pulse) })
            NumberStepper("DIA", state.diastolic, 40..140, { onChange(state.systolic, it, state.pulse) })
        }
    }
}

@Composable
private fun PulseBlock(state: RecordInputState, onChange: (Int?, Int?, Int?) -> Unit) {
    Section(title = AppText.get("Pulse", "Пульс")) {
        Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.sm)) {
            NumberStepper("Pulse", state.pulse, 40..180, { onChange(state.systolic, state.diastolic, it) })
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun TagGroupsBlock(viewModel: MedViewModel, customTags: List<Pair<String, String>>) {
    viewModel.program.tagGroups.forEach { group ->
        val selected = viewModel.selectedTags[group.id].orEmpty()
        val extra = customTags.filter { it.first == group.id }.map { it.second }
        val tags = (group.tags + extra).distinct()
        val color = group.colorRole.materialColor()
        Section(title = group.title, titleColor = color) {
            Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.sm)) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(AppSpacing.chipGap),
                    verticalArrangement = Arrangement.spacedBy(AppSpacing.chipGap)
                ) {
                    tags.forEach { tag ->
                        FilterChip(
                            selected = selected.contains(tag),
                            onClick = { viewModel.toggleTag(group.id, tag) },
                            label = { Text(tag) },
                            colors = FilterChipDefaults.filterChipColors(
                                labelColor = color,
                                selectedContainerColor = color.copy(alpha = 0.14f),
                                selectedLabelColor = color
                            )
                        )
                    }
                    if (group.otherEnabled) {
                        FilterChip(
                            selected = false,
                            onClick = { viewModel.setOtherInput(group.id, viewModel.otherInputs[group.id] ?: " ") },
                            label = { Text(AppText.get("Other", "Другое")) }
                        )
                    }
                }
                if (viewModel.otherInputs.containsKey(group.id)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = viewModel.otherInputs[group.id].orEmpty(),
                            onValueChange = { viewModel.setOtherInput(group.id, it) },
                            label = { Text(AppText.get("Custom ${group.title.lowercase()} tag", "Свой тег: ${group.title.lowercase()}")) },
                            modifier = Modifier.weight(1f),
                            singleLine = true
                        )
                        FilledTonalButton(onClick = { viewModel.confirmOtherTag(group.id) }) { Text(AppText.get("Add", "Добавить")) }
                    }
                }
            }
        }
    }
}

@Composable
private fun TagColorRole.materialColor(): Color {
    val scheme = MaterialTheme.colorScheme
    return when (this) {
        TagColorRole.Healthy -> scheme.primary
        TagColorRole.Unhealthy -> scheme.error
        TagColorRole.Symptom -> scheme.tertiary
        TagColorRole.Medication -> scheme.secondary
        TagColorRole.Neutral -> scheme.outline
    }
}

@Composable
private fun NoteBlock(state: RecordInputState, onChange: (String) -> Unit) {
    Section(title = AppText.get("Note", "Заметка")) {
        OutlinedTextField(
            value = state.note,
            onValueChange = onChange,
            placeholder = { Text(AppText.get("Add note", "Добавьте заметку")) },
            modifier = Modifier.fillMaxWidth(),
            minLines = 2
        )
    }
}

@Composable
private fun Section(
    title: String? = null,
    titleColor: Color = MaterialTheme.colorScheme.onSurface,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.sm)
    ) {
        if (title != null) {
            Text(
                text = title,
                color = titleColor,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
        }
        content()
        Spacer(Modifier.height(AppSpacing.sm))
        HorizontalDivider()
        Spacer(Modifier.height(AppSpacing.xs))
    }
}

@Composable
private fun StatisticsScreen(viewModel: MedViewModel) {
    val records by viewModel.records.collectAsState()
    val analytics by viewModel.analytics.collectAsState()
    val blocks = viewModel.uiDefinition.statisticsScreenBlocks
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(AppText.get("Statistics", "Статистика"), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        if (blocks.contains(WidgetType.AnalyticsSummaryWidget) &&
            ConfigStrictMode.assertStatisticsWidgetAllowed(viewModel.uiDefinition, WidgetType.AnalyticsSummaryWidget)
        ) {
            KeyMetricsSection(analytics.dashboardMetrics)
        }
        if (blocks.contains(WidgetType.AnalyticsDetailsWidget) &&
            ConfigStrictMode.assertStatisticsWidgetAllowed(viewModel.uiDefinition, WidgetType.AnalyticsDetailsWidget)
        ) {
            FindingsCarousel(analytics.findings)
        }
        if (blocks.contains(WidgetType.HistoryWidget) &&
            ConfigStrictMode.assertStatisticsWidgetAllowed(viewModel.uiDefinition, WidgetType.HistoryWidget)
        ) {
            HorizontalDivider()
            HistoryCards(records, viewModel.program.tagGroups, viewModel::deleteRecord)
        }
    }
}

@Composable
private fun KeyMetricsSection(metrics: List<StatisticMetric>) {
    Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(AppSpacing.sm)) {
        Text(AppText.get("Key metrics", "Ключевые показатели"), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(AppSpacing.chipGap),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.chipGap)
        ) {
            metrics.forEach { metric ->
                MetricTile(metric)
            }
        }
    }
}

@Composable
private fun MetricTile(metric: StatisticMetric) {
    val displayValue = metric.unit?.let { "${metric.value} $it" } ?: metric.value
    val progress = if (metric.role == StatisticRole.Percent) metric.value.toFloatOrNull()?.div(100f) else null
    Card(
        modifier = Modifier.width(112.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
    ) {
        Column(Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(metric.label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(displayValue, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
            progress?.let {
                LinearProgressIndicator(progress = { it }, modifier = Modifier.fillMaxWidth())
            }
        }
    }
}

@Composable
private fun FindingsCarousel(findings: List<FindingCardModel>) {
    if (findings.isEmpty()) return
    Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.sm)) {
        Text(AppText.get("Findings", "Выводы"), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(AppSpacing.sm),
            contentPadding = PaddingValues(end = AppSpacing.md)
        ) {
            items(findings) { finding ->
                FindingCard(finding)
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun FindingCard(finding: FindingCardModel) {
    val container = when (finding.severity) {
        FindingSeverity.Positive -> MaterialTheme.colorScheme.secondaryContainer
        FindingSeverity.Risk -> MaterialTheme.colorScheme.errorContainer
        FindingSeverity.Neutral -> MaterialTheme.colorScheme.surfaceContainerHigh
    }
    val contentColor = when (finding.severity) {
        FindingSeverity.Positive -> MaterialTheme.colorScheme.onSecondaryContainer
        FindingSeverity.Risk -> MaterialTheme.colorScheme.onErrorContainer
        FindingSeverity.Neutral -> MaterialTheme.colorScheme.onSurface
    }
    val severityLabel = when (finding.severity) {
        FindingSeverity.Positive -> AppText.get("Good", "Хорошо")
        FindingSeverity.Risk -> AppText.get("Risk", "Риск")
        FindingSeverity.Neutral -> AppText.get("Info", "Инфо")
    }
    Card(
        modifier = Modifier.width(280.dp),
        colors = CardDefaults.cardColors(containerColor = container, contentColor = contentColor)
    ) {
        Column(Modifier.padding(AppSpacing.md), verticalArrangement = Arrangement.spacedBy(AppSpacing.sm)) {
            Text(severityLabel, style = MaterialTheme.typography.labelMedium)
            Text(finding.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            finding.metrics.firstOrNull()?.let {
                val value = it.unit?.let { unit -> "${it.value} $unit" } ?: it.value
                Text(value, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            }
            Text(finding.message, style = MaterialTheme.typography.bodyMedium)
            Text(finding.basis, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(AppSpacing.chipGap),
                verticalArrangement = Arrangement.spacedBy(AppSpacing.chipGap)
            ) {
                finding.metrics.drop(1).take(3).forEach { metric ->
                    val value = metric.unit?.let { "${metric.value} $it" } ?: metric.value
                    CompactTagChip("${metric.label}: $value", finding.severity.tagColorRole())
                }
            }
        }
    }
}

@Composable
private fun HistoryCards(records: List<LisinoprilRecord>, tagGroups: List<TagGroupDefinition>, onDelete: (String) -> Unit) {
    val formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm").withZone(ZoneId.systemDefault())
    Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.sm)) {
        Text(AppText.get("History", "История"), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        records.forEach { record ->
            var expanded by remember { mutableStateOf(false) }
            ElevatedCard(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(horizontal = AppSpacing.md, vertical = 14.dp), verticalArrangement = Arrangement.spacedBy(AppSpacing.xs)) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Top) {
                        Column(Modifier.weight(1f)) {
                            Row(
                                Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.Bottom,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    "${record.systolic ?: "-"}/${record.diastolic ?: "-"}",
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Text(
                                    "\u2764 ${record.pulse ?: "-"}",
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                            Text(
                                "${record.medicationStatus.localizedLabel()} · ${record.medicationName} ${record.doseValue?.toInt() ?: "-"} ${record.doseUnit}",
                                style = MaterialTheme.typography.bodyMedium
                            )
                            Text(
                                formatter.format(record.timestamp),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Box {
                            IconButton(onClick = { expanded = true }) {
                                Icon(Icons.Default.MoreVert, contentDescription = AppText.get("Actions", "Действия"))
                            }
                            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                                DropdownMenuItem(text = { Text(AppText.get("Delete", "Удалить")) }, onClick = { expanded = false; onDelete(record.id) }, leadingIcon = { Icon(Icons.Default.Delete, null) })
                            }
                        }
                    }
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        tagGroups.forEach { group ->
                            val tags = record.tagsForGroup(group.id)
                            if (tags.isNotEmpty()) {
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(AppSpacing.chipGap),
                                    verticalArrangement = Arrangement.spacedBy(AppSpacing.chipGap)
                                ) {
                                    tags.forEach { tag -> CompactTagChip(tag, group.colorRole) }
                                }
                            }
                        }
                    }
                    record.note?.takeIf { it.isNotBlank() }?.let { Text(it, style = MaterialTheme.typography.bodyMedium) }
                }
            }
        }
    }
}

private fun LisinoprilRecord.tagsWithRoles(groups: List<TagGroupDefinition>): List<Pair<String, TagColorRole>> {
    return groups.flatMap { group -> tagsForGroup(group.id).map { it to group.colorRole } }
}

@Composable
private fun MedicationStatus.localizedLabel(): String {
    return when (this) {
        MedicationStatus.TAKEN -> AppText.get("Taken", "Принят")
        MedicationStatus.MISSED -> AppText.get("Missed", "Пропущен")
    }
}

private fun FindingSeverity.tagColorRole(): TagColorRole {
    return when (this) {
        FindingSeverity.Positive -> TagColorRole.Healthy
        FindingSeverity.Risk -> TagColorRole.Unhealthy
        FindingSeverity.Neutral -> TagColorRole.Neutral
    }
}

@Composable
private fun CompactTagChip(label: String, role: TagColorRole) {
    val color = role.materialColor()
    AssistChip(
        onClick = {},
        label = { Text(label, style = MaterialTheme.typography.labelMedium) },
        colors = AssistChipDefaults.assistChipColors(
            containerColor = color.copy(alpha = 0.10f),
            labelColor = color
        )
    )
}

private fun LisinoprilRecord.tagsForGroup(groupId: String): List<String> {
    return when (groupId) {
        "healthy" -> healthyTags
        "unhealthy" -> unhealthyTags
        "symptoms" -> symptomTags
        "other_medications" -> otherMedicationTags
        "side_effects" -> sideEffectTags
        "custom" -> customTags
        else -> emptyList()
    }
}

@Composable
private fun TagLine(label: String, tags: List<String>) {
    if (tags.isNotEmpty()) Text("$label: ${tags.joinToString(", ")}")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SettingsSheet(viewModel: MedViewModel, onDismiss: () -> Unit) {
    val context = LocalContext.current
    val reminders by viewModel.reminders.collectAsState()
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        dragHandle = { BottomSheetDefaults.DragHandle() }
    ) {
        Column(
            Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(bottom = 24.dp)
        ) {
            Text(
                AppText.get("Settings", "Настройки"),
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 12.dp)
            )
            viewModel.uiDefinition.settingsSections.forEach { section ->
                if (ConfigStrictMode.assertSettingsSectionAllowed(viewModel.uiDefinition, section)) {
                    SettingsSection(section, viewModel, context, reminders)
                    HorizontalDivider()
                }
            }
        }
    }
}

@Composable
private fun SettingsSection(section: SettingsSectionType, viewModel: MedViewModel, context: Context, reminders: List<ReminderEntity>) {
    when (section) {
        SettingsSectionType.DevicesSection ->
            ListItem(
                headlineContent = { Text(AppText.get("Devices", "Устройства")) },
                supportingContent = { Text(AppText.get("Device integrations are not enabled in this release.", "Интеграции с устройствами не включены в этом релизе.")) }
            )
        SettingsSectionType.HealthConnectSection ->
            ListItem(
                headlineContent = { Text("Health Connect") },
                supportingContent = { Text(AppText.get("Health Connect sync is not enabled in this release.", "Синхронизация Health Connect не включена в этом релизе.")) }
            )
        SettingsSectionType.UnitsSection ->
            ListItem(
                headlineContent = { Text(AppText.get("Units", "Единицы измерения")) },
                supportingContent = { Text(AppText.get("Blood pressure: mmHg - Pulse: bpm - Dose: mg", "Давление: мм рт. ст. - Пульс: уд/мин - Доза: мг")) }
            )
        SettingsSectionType.RemindersSection ->
            RemindersSettings(viewModel, context, reminders)
        SettingsSectionType.DataExportImportSection ->
            DataExportImportSettings(viewModel, context)
        SettingsSectionType.AboutSection ->
            ListItem(headlineContent = { Text(AppText.get("About", "О приложении")) }, supportingContent = { Text(AppText.get(viewModel.program.displayName, "Монитор Лизиноприла")) })
    }
}

@Composable
private fun DataExportImportSettings(viewModel: MedViewModel, context: Context) {
    val exportCsvLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("text/csv")) { uri ->
        if (uri != null) {
            context.contentResolver.openOutputStream(uri)?.bufferedWriter()?.use { writer ->
                writer.write(viewModel.exportCsvText())
            }
        }
    }
    val importCsvLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            val csv = context.contentResolver.openInputStream(uri)?.bufferedReader()?.use { it.readText() }.orEmpty()
            viewModel.importCsv(csv)
        }
    }
    ListItem(
        headlineContent = { Text(AppText.get("Data Export / Import", "Экспорт и импорт данных")) },
        supportingContent = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                if (viewModel.program.dataActions.any { it.type == DataActionType.ExportCsv }) {
                    Button(onClick = { exportCsvLauncher.launch("lisinopril-monitor.csv") }) { Text(AppText.get("Export CSV", "Экспорт CSV")) }
                }
                if (viewModel.program.dataActions.any { it.type == DataActionType.ImportCsv }) {
                    FilledTonalButton(onClick = { importCsvLauncher.launch(arrayOf("text/csv", "text/comma-separated-values", "text/*")) }) { Text(AppText.get("Import CSV", "Импорт CSV")) }
                }
            }
        }
    )
}

@Composable
private fun RemindersSettings(viewModel: MedViewModel, context: Context, reminders: List<ReminderEntity>) {
    val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
    var editing by remember { mutableStateOf<ReminderEntity?>(null) }
    ListItem(
        headlineContent = { Text(AppText.get("Reminders", "Напоминания")) },
        supportingContent = {
            Column {
                Button(onClick = {
                    editing = ReminderEntity(UUID.randomUUID().toString(), "Medication", "Lisinopril", 19, 30, "Daily", true)
                }) { Text(AppText.get("Create reminder", "Создать напоминание")) }
                reminders.forEach {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("${it.label} ${"%02d:%02d".format(it.hour, it.minute)}", Modifier.weight(1f))
                        IconButton(onClick = { editing = it }) { Icon(Icons.Default.Edit, null) }
                        Switch(checked = it.enabled, onCheckedChange = { enabled ->
                            val updated = it.copy(enabled = enabled)
                            viewModel.upsertReminder(updated)
                            if (enabled) scheduleAlarm(context, alarmManager, updated)
                        })
                        IconButton(onClick = { viewModel.deleteReminder(it.id) }) { Icon(Icons.Default.Delete, null) }
                    }
                }
            }
        }
    )
    editing?.let { reminder ->
        ReminderEditorDialog(
            initial = reminder,
            onDismiss = { editing = null },
            onSave = {
                viewModel.upsertReminder(it)
                if (it.enabled) scheduleAlarm(context, alarmManager, it)
                editing = null
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ReminderEditorDialog(initial: ReminderEntity, onDismiss: () -> Unit, onSave: (ReminderEntity) -> Unit) {
    var type by remember(initial.id) { mutableStateOf(initial.type) }
    var label by remember(initial.id) { mutableStateOf(initial.label) }
    var repeat by remember(initial.id) { mutableStateOf(initial.repeat) }
    var hour by remember(initial.id) { mutableStateOf(initial.hour) }
    var minute by remember(initial.id) { mutableStateOf(initial.minute) }
    var showTypeMenu by remember { mutableStateOf(false) }
    var showRepeatMenu by remember { mutableStateOf(false) }
    var showTimePicker by remember { mutableStateOf(false) }
    val timePickerState = rememberTimePickerState(initialHour = hour, initialMinute = minute, is24Hour = true)
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(AppText.get("Reminder", "Напоминание")) },
        confirmButton = {
            TextButton(onClick = {
                onSave(initial.copy(type = type, label = label, hour = hour, minute = minute, repeat = repeat))
            }) { Text(AppText.get("Save", "Сохранить")) }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text(AppText.get("Cancel", "Отмена")) } },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Box {
                    OutlinedButton(onClick = { showTypeMenu = true }) { Text(type) }
                    DropdownMenu(expanded = showTypeMenu, onDismissRequest = { showTypeMenu = false }) {
                        listOf(
                            "Medication" to AppText.get("Medication", "Препарат"),
                            "Measurement" to AppText.get("Measurement", "Измерение"),
                            "Diary" to AppText.get("Diary", "Дневник")
                        ).forEach { (value, label) ->
                            DropdownMenuItem(text = { Text(label) }, onClick = { type = value; showTypeMenu = false })
                        }
                    }
                }
                OutlinedTextField(value = label, onValueChange = { label = it }, label = { Text(AppText.get("Label", "Название")) })
                OutlinedButton(onClick = { showTimePicker = true }) { Text("%02d:%02d".format(hour, minute)) }
                Box {
                    OutlinedButton(onClick = { showRepeatMenu = true }) { Text(repeat) }
                    DropdownMenu(expanded = showRepeatMenu, onDismissRequest = { showRepeatMenu = false }) {
                        listOf(
                            "Once" to AppText.get("Once", "Один раз"),
                            "Daily" to AppText.get("Daily", "Ежедневно"),
                            "Weekdays" to AppText.get("Weekdays", "Будни"),
                            "Custom days" to AppText.get("Custom days", "Выбранные дни")
                        ).forEach { (value, label) ->
                            DropdownMenuItem(text = { Text(label) }, onClick = { repeat = value; showRepeatMenu = false })
                        }
                    }
                }
            }
        }
    )
    if (showTimePicker) {
        AlertDialog(
            onDismissRequest = { showTimePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    hour = timePickerState.hour
                    minute = timePickerState.minute
                    showTimePicker = false
                }) { Text(AppText.get("OK", "ОК")) }
            },
            dismissButton = { TextButton(onClick = { showTimePicker = false }) { Text(AppText.get("Cancel", "Отмена")) } },
            text = { TimePicker(timePickerState) }
        )
    }
}
