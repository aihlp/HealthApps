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
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.border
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
                title = { Text(stringResource(R.string.app_name)) },
                actions = {
                    IconButton(onClick = { showSettings = true }) {
                        Icon(Icons.Default.Settings, contentDescription = stringResource(R.string.settings))
                    }
                }
            )
        }
    ) { padding ->
        Column(Modifier.padding(padding).fillMaxSize()) {
            PrimaryTabRow(selectedTabIndex = tab) {
                Tab(selected = tab == 0, onClick = { tab = 0 }, text = { Text(stringResource(R.string.tab_record)) })
                Tab(selected = tab == 1, onClick = { tab = 1 }, text = { Text(stringResource(R.string.tab_statistics)) })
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
    val context = LocalContext.current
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
                        scope.launch { snackbarHostState.showSnackbar(context.getString(R.string.record_saved)) }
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
            headlineContent = { Text(stringResource(R.string.record_at, viewModel.formattedTimestamp()), style = MaterialTheme.typography.titleMedium) },
            trailingContent = {
                IconButton(onClick = { showDatePicker = true }) {
                    Icon(Icons.Default.Edit, contentDescription = stringResource(R.string.edit_date_time))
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
                }) { Text(stringResource(R.string.ok)) }
            },
            dismissButton = { TextButton(onClick = { showDatePicker = false }) { Text(stringResource(R.string.cancel)) } }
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
                }) { Text(stringResource(R.string.ok)) }
            },
            dismissButton = { TextButton(onClick = { showTimePicker = false }) { Text(stringResource(R.string.cancel)) } },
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
                headlineContent = { Text(stringResource(R.string.medication), fontWeight = FontWeight.SemiBold) },
                supportingContent = { Text("Lisinopril ${state.doseText.ifBlank { "10" }} mg") },
                trailingContent = {
                    IconButton(onClick = { showDoseEditor = true }) {
                        Icon(Icons.Default.Edit, contentDescription = stringResource(R.string.edit_medication))
                    }
                }
            )
            SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
                SegmentedButton(
                    selected = state.medicationStatus == MedicationStatus.TAKEN,
                    onClick = { onStatusChange(MedicationStatus.TAKEN) },
                    shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
                    label = { Text(stringResource(R.string.taken_upper)) }
                )
                SegmentedButton(
                    selected = state.medicationStatus == MedicationStatus.MISSED,
                    onClick = { onStatusChange(MedicationStatus.MISSED) },
                    shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
                    label = { Text(stringResource(R.string.missed_upper)) }
                )
            }
        }
    }
    if (showDoseEditor) {
        AlertDialog(
            onDismissRequest = { showDoseEditor = false },
            title = { Text(stringResource(R.string.dose)) },
            text = { DoseBlock(state, onDoseChange) },
            confirmButton = { TextButton(onClick = { showDoseEditor = false }) { Text(stringResource(R.string.ok)) } },
            dismissButton = { TextButton(onClick = { showDoseEditor = false }) { Text(stringResource(R.string.cancel)) } }
        )
    }
}
@Composable
private fun DoseBlock(state: RecordInputState, onChange: (String) -> Unit) {
    OutlinedTextField(
        value = state.doseText,
        onValueChange = onChange,
        label = { Text(stringResource(R.string.dose)) },
        suffix = { Text("mg") },
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
    )
}

@Composable
private fun BloodPressureBlock(state: RecordInputState, onChange: (Int?, Int?, Int?) -> Unit) {
    Section(title = stringResource(R.string.blood_pressure)) {
        Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.sm)) {
            NumberStepper("SYS", state.systolic, 70..220, { onChange(it, state.diastolic, state.pulse) })
            NumberStepper("DIA", state.diastolic, 40..140, { onChange(state.systolic, it, state.pulse) })
        }
    }
}

@Composable
private fun PulseBlock(state: RecordInputState, onChange: (Int?, Int?, Int?) -> Unit) {
    Section(title = stringResource(R.string.pulse)) {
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
        val color = group.configColor()
        Section(title = group.title, titleColor = color) {
            Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.sm)) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(AppSpacing.chipGap),
                    verticalArrangement = Arrangement.spacedBy(AppSpacing.chipGap)
                ) {
                    tags.forEach { tag ->
                        SelectableTagChip(
                            label = tag,
                            color = color,
                            selected = selected.contains(tag),
                            onClick = { viewModel.toggleTag(group.id, tag) }
                        )
                    }
                    if (group.otherEnabled) {
                        SelectableTagChip(
                            label = "Other",
                            color = color,
                            selected = false,
<<<<<<< HEAD
                            onClick = { viewModel.setOtherInput(group.id, viewModel.otherInputs[group.id] ?: " ") }
=======
                            onClick = { viewModel.setOtherInput(group.id, viewModel.otherInputs[group.id] ?: " ") },
                            label = { Text(stringResource(R.string.other)) }
>>>>>>> codex/google-play
                        )
                    }
                }
                if (viewModel.otherInputs.containsKey(group.id)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = viewModel.otherInputs[group.id].orEmpty(),
                            onValueChange = { viewModel.setOtherInput(group.id, it) },
                            label = { Text(stringResource(R.string.custom_tag, group.title.lowercase())) },
                            modifier = Modifier.weight(1f),
                            singleLine = true
                        )
                        FilledTonalButton(onClick = { viewModel.confirmOtherTag(group.id) }) { Text(stringResource(R.string.add)) }
                    }
                }
            }
        }
    }
}

@Composable
private fun NoteBlock(state: RecordInputState, onChange: (String) -> Unit) {
    Section(title = stringResource(R.string.note)) {
        OutlinedTextField(
            value = state.note,
            onValueChange = onChange,
            placeholder = { Text(stringResource(R.string.add_note)) },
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
        Text(stringResource(R.string.statistics), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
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
        Text(stringResource(R.string.key_metrics), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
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
        Text(stringResource(R.string.findings), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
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
        FindingSeverity.Positive -> stringResource(R.string.good)
        FindingSeverity.Risk -> stringResource(R.string.risk)
        FindingSeverity.Neutral -> stringResource(R.string.info)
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
                    CompactTagChip("${metric.label}: $value", finding.severity.metricChipColor())
                }
            }
        }
    }
}

@Composable
private fun HistoryCards(records: List<LisinoprilRecord>, tagGroups: List<TagGroupDefinition>, onDelete: (String) -> Unit) {
    val formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm").withZone(ZoneId.systemDefault())
    Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.sm)) {
        Text(stringResource(R.string.history), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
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
                                Icon(Icons.Default.MoreVert, contentDescription = stringResource(R.string.actions))
                            }
                            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                                DropdownMenuItem(text = { Text(stringResource(R.string.delete)) }, onClick = { expanded = false; onDelete(record.id) }, leadingIcon = { Icon(Icons.Default.Delete, null) })
                            }
                        }
                    }
                    Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.chipGap)) {
                        tagGroups.forEach { group ->
                            val tags = record.tagsForGroup(group.id)
                            if (tags.isNotEmpty()) {
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(AppSpacing.chipGap),
                                    verticalArrangement = Arrangement.spacedBy(AppSpacing.chipGap)
                                ) {
                                    tags.forEach { tag -> CompactTagChip(tag, group.configColor()) }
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

private fun LisinoprilRecord.tagsWithRoles(groups: List<TagGroupDefinition>): List<Pair<String, Color>> {
    return groups.flatMap { group -> tagsForGroup(group.id).map { it to group.configColor() } }
}

@Composable
<<<<<<< HEAD
private fun FindingSeverity.metricChipColor(): Color {
=======
private fun MedicationStatus.localizedLabel(): String {
    return when (this) {
        MedicationStatus.TAKEN -> stringResource(R.string.taken)
        MedicationStatus.MISSED -> stringResource(R.string.missed)
    }
}

private fun FindingSeverity.tagColorRole(): TagColorRole {
>>>>>>> codex/google-play
    return when (this) {
        FindingSeverity.Positive -> Color(0xFF15803D)
        FindingSeverity.Risk -> MaterialTheme.colorScheme.error
        FindingSeverity.Neutral -> MaterialTheme.colorScheme.outline
    }
}

private fun TagGroupDefinition.configColor(): Color {
    return colorHex.toComposeColor() ?: Color(0xFF6B7280)
}

private fun String.toComposeColor(): Color? {
    val hex = removePrefix("#")
    val value = hex.toLongOrNull(16) ?: return null
    return when (hex.length) {
        6 -> Color(0xFF000000 or value)
        8 -> Color(value)
        else -> null
    }
}

@Composable
private fun CompactTagChip(label: String, color: Color) {
    val labelColor = if (color.luminance() < 0.35f) color else color.copy(
        red = color.red * 0.55f,
        green = color.green * 0.55f,
        blue = color.blue * 0.55f
    )
    Surface(
        color = color.copy(alpha = 0.06f),
        shape = MaterialTheme.shapes.small,
        modifier = Modifier
            .height(30.dp)
            .border(0.5.dp, color.copy(alpha = 0.28f), MaterialTheme.shapes.small)
    ) {
        Box(
            modifier = Modifier.padding(horizontal = 10.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(label, style = MaterialTheme.typography.labelMedium, color = labelColor, maxLines = 1)
        }
    }
}

@Composable
private fun SelectableTagChip(
    label: String,
    color: Color,
    selected: Boolean,
    onClick: () -> Unit
) {
    val base = if (selected) color.copy(alpha = 0.18f) else color.copy(alpha = 0.08f)
    val border = if (selected) color.copy(alpha = 0.55f) else color.copy(alpha = 0.30f)
    val labelColor = if (color.luminance() < 0.35f) color else color.copy(
        red = color.red * 0.55f,
        green = color.green * 0.55f,
        blue = color.blue * 0.55f
    )
    Surface(
        color = base,
        shape = MaterialTheme.shapes.small,
        modifier = Modifier
            .height(30.dp)
            .border(0.5.dp, border, MaterialTheme.shapes.small)
            .clickable { onClick() }
    ) {
        Box(
            modifier = Modifier.padding(horizontal = 10.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(label, style = MaterialTheme.typography.labelMedium, color = labelColor, maxLines = 1)
        }
    }
}

private fun LisinoprilRecord.tagsForGroup(groupId: String): List<String> {
    return when (groupId) {
        "healthy" -> healthyTags
        "unhealthy" -> unhealthyTags
        "symptoms" -> (symptomTags + sideEffectTags).distinct()
        "other_medications" -> otherMedicationTags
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
                stringResource(R.string.settings),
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
                headlineContent = { Text(stringResource(R.string.devices)) },
                supportingContent = { Text(stringResource(R.string.device_integrations_disabled)) }
            )
        SettingsSectionType.HealthConnectSection ->
            ListItem(
                headlineContent = { Text("Health Connect") },
                supportingContent = { Text(stringResource(R.string.health_connect_disabled)) }
            )
        SettingsSectionType.UnitsSection ->
            ListItem(
                headlineContent = { Text(stringResource(R.string.units)) },
                supportingContent = { Text(stringResource(R.string.units_summary)) }
            )
        SettingsSectionType.RemindersSection ->
            RemindersSettings(viewModel, context, reminders)
        SettingsSectionType.DataExportImportSection ->
            DataExportImportSettings(viewModel, context)
        SettingsSectionType.AboutSection ->
            ListItem(headlineContent = { Text(stringResource(R.string.about)) }, supportingContent = { Text(stringResource(R.string.app_name)) })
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
        headlineContent = { Text(stringResource(R.string.data_export_import)) },
        supportingContent = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                if (viewModel.program.dataActions.any { it.type == DataActionType.ExportCsv }) {
                    Button(onClick = { exportCsvLauncher.launch("lisinopril-monitor.csv") }) { Text(stringResource(R.string.export_csv)) }
                }
                if (viewModel.program.dataActions.any { it.type == DataActionType.ImportCsv }) {
                    FilledTonalButton(onClick = { importCsvLauncher.launch(arrayOf("text/csv", "text/comma-separated-values", "text/*")) }) { Text(stringResource(R.string.import_csv)) }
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
        headlineContent = { Text(stringResource(R.string.reminders)) },
        supportingContent = {
            Column {
                Button(onClick = {
                    editing = ReminderEntity(UUID.randomUUID().toString(), "Medication", "Lisinopril", 19, 30, "Daily", true)
                }) { Text(stringResource(R.string.create_reminder)) }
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
        title = { Text(stringResource(R.string.reminder)) },
        confirmButton = {
            TextButton(onClick = {
                onSave(initial.copy(type = type, label = label, hour = hour, minute = minute, repeat = repeat))
            }) { Text(stringResource(R.string.save)) }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text(stringResource(R.string.cancel)) } },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Box {
                    OutlinedButton(onClick = { showTypeMenu = true }) { Text(reminderTypeLabel(type)) }
                    DropdownMenu(expanded = showTypeMenu, onDismissRequest = { showTypeMenu = false }) {
                        listOf(
                            "Medication" to stringResource(R.string.medication),
                            "Measurement" to stringResource(R.string.measurement),
                            "Diary" to stringResource(R.string.diary)
                        ).forEach { (value, label) ->
                            DropdownMenuItem(text = { Text(label) }, onClick = { type = value; showTypeMenu = false })
                        }
                    }
                }
                OutlinedTextField(value = label, onValueChange = { label = it }, label = { Text(stringResource(R.string.label)) })
                OutlinedButton(onClick = { showTimePicker = true }) { Text("%02d:%02d".format(hour, minute)) }
                Box {
                    OutlinedButton(onClick = { showRepeatMenu = true }) { Text(repeatLabel(repeat)) }
                    DropdownMenu(expanded = showRepeatMenu, onDismissRequest = { showRepeatMenu = false }) {
                        listOf(
                            "Once" to stringResource(R.string.once),
                            "Daily" to stringResource(R.string.daily),
                            "Weekdays" to stringResource(R.string.weekdays),
                            "Custom days" to stringResource(R.string.custom_days)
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
                }) { Text(stringResource(R.string.ok)) }
            },
            dismissButton = { TextButton(onClick = { showTimePicker = false }) { Text(stringResource(R.string.cancel)) } },
            text = { TimePicker(timePickerState) }
        )
    }
}

@Composable
private fun reminderTypeLabel(value: String): String {
    return when (value) {
        "Medication" -> stringResource(R.string.medication)
        "Measurement" -> stringResource(R.string.measurement)
        "Diary" -> stringResource(R.string.diary)
        else -> value
    }
}

@Composable
private fun repeatLabel(value: String): String {
    return when (value) {
        "Once" -> stringResource(R.string.once)
        "Daily" -> stringResource(R.string.daily)
        "Weekdays" -> stringResource(R.string.weekdays)
        "Custom days" -> stringResource(R.string.custom_days)
        else -> value
    }
}

