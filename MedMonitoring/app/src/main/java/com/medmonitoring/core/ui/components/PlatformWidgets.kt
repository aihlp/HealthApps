package com.medmonitoring.core.ui.components

import android.graphics.Paint
import android.text.Layout
import android.text.TextUtils
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.text.KeyboardOptions
import com.medmonitoring.core.domain.model.GraphSeriesType
import com.medmonitoring.core.domain.model.LisinoprilRecord
import com.medmonitoring.core.domain.model.MedicationStatus
import com.medmonitoring.core.domain.model.GraphDefinition
import com.medmonitoring.core.domain.model.AxisScaleStrategy
import com.patrykandpatrick.vico.compose.cartesian.CartesianChartHost
import com.patrykandpatrick.vico.compose.cartesian.axis.rememberBottom
import com.patrykandpatrick.vico.compose.cartesian.axis.rememberStart
import com.patrykandpatrick.vico.compose.cartesian.marker.rememberDefaultCartesianMarker
import com.patrykandpatrick.vico.compose.cartesian.layer.rememberColumnCartesianLayer
import com.patrykandpatrick.vico.compose.cartesian.layer.rememberLine
import com.patrykandpatrick.vico.compose.cartesian.layer.rememberLineCartesianLayer
import com.patrykandpatrick.vico.compose.cartesian.rememberCartesianChart
import com.patrykandpatrick.vico.compose.cartesian.rememberVicoScrollState
import com.patrykandpatrick.vico.compose.cartesian.rememberVicoZoomState
import com.patrykandpatrick.vico.compose.common.component.rememberLineComponent
import com.patrykandpatrick.vico.compose.common.component.rememberShapeComponent
import com.patrykandpatrick.vico.compose.common.component.rememberTextComponent
import com.patrykandpatrick.vico.compose.common.fill
import com.patrykandpatrick.vico.compose.common.insets
import com.patrykandpatrick.vico.core.cartesian.data.CartesianLayerRangeProvider
import com.patrykandpatrick.vico.core.cartesian.data.CartesianChartModelProducer
import com.patrykandpatrick.vico.core.cartesian.data.CartesianValueFormatter
import com.patrykandpatrick.vico.core.cartesian.data.columnSeries
import com.patrykandpatrick.vico.core.cartesian.data.lineSeries
import com.patrykandpatrick.vico.core.cartesian.axis.HorizontalAxis
import com.patrykandpatrick.vico.core.cartesian.axis.VerticalAxis
import com.patrykandpatrick.vico.core.cartesian.Zoom
import com.patrykandpatrick.vico.core.cartesian.Scroll
import com.patrykandpatrick.vico.core.cartesian.layer.ColumnCartesianLayer
import com.patrykandpatrick.vico.core.cartesian.layer.LineCartesianLayer
import com.patrykandpatrick.vico.core.cartesian.marker.DefaultCartesianMarker
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.util.Locale

@Composable
fun GraphWidget(records: List<LisinoprilRecord>, definition: GraphDefinition, modifier: Modifier = Modifier) {
    val chartRecords = records.sortedBy { it.timestamp }
    if (chartRecords.isEmpty()) {
        OutlinedCard(modifier = modifier.fillMaxWidth(), shape = MaterialTheme.shapes.medium) {
            Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Add first record", style = MaterialTheme.typography.titleMedium)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    AssistChip(onClick = {}, label = { Text("Add first record") })
                    AssistChip(onClick = {}, label = { Text("Set reminder") })
                }
            }
        }
        return
    }
    Surface(modifier = modifier.fillMaxWidth(), color = MaterialTheme.colorScheme.surface) {
        Column(Modifier.padding(horizontal = 8.dp, vertical = 6.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            val pulseBarColor = MaterialTheme.colorScheme.tertiaryContainer
            if (definition.showLegend) {
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    definition.series.forEach { series ->
                        when (series.type) {
                            GraphSeriesType.Line -> ChartLegendItem(series.label, seriesColor(series.metricId), LegendShape.Line)
                            GraphSeriesType.Bar -> ChartLegendItem(series.label, pulseBarColor, LegendShape.Bar)
                            GraphSeriesType.PointOrLine -> ChartLegendItem(series.label, seriesColor(series.metricId), LegendShape.Dot)
                            GraphSeriesType.EventMarker -> {
                                ChartLegendItem("Taken", Color(0xFF0F8A5F), LegendShape.Check)
                                ChartLegendItem("Missed", Color(0xFFA73535), LegendShape.Cross)
                            }
                        }
                    }
                }
            }
            val modelProducer = remember { CartesianChartModelProducer() }
            val zoneId = ZoneId.systemDefault()
            val xFormatter = remember(chartRecords) {
                CartesianValueFormatter { _, value, _ ->
                    val index = value.toInt().coerceIn(chartRecords.indices)
                    DateTimeFormatter.ofPattern("dd.MM\nHH:mm", Locale.getDefault())
                        .withZone(zoneId)
                        .format(chartRecords[index].timestamp)
                }
            }
            val graphRange = remember(chartRecords, definition) {
                val values = chartRecords.flatMap { record ->
                    listOfNotNull(record.systolic?.toDouble(), record.diastolic?.toDouble(), record.pulse?.toDouble())
                }
                buildGraphRange(values, definition)
            }
            val xValues = remember(chartRecords) {
                chartRecords.indices.map { it.toDouble() }
            }
            val maxZoomRecords = remember(chartRecords, definition) {
                maxOf(definition.visibleRecordCount, chartRecords.size, 32).toFloat()
            }
            val rangeProvider = remember(graphRange, xValues) {
                CartesianLayerRangeProvider.fixed(
                    minX = xValues.minOrNull(),
                    maxX = xValues.maxOrNull(),
                    minY = graphRange.minY,
                    maxY = graphRange.maxY
                )
            }
            val takenMarkerColor = Color(0xFF0F8A5F)
            val missedMarkerColor = Color(0xFFA73535)
            val sysColor = seriesColor("sys")
            val diaColor = seriesColor("dia")
            val sysValueLabel = rememberValueBadge(color = sysColor)
            val diaValueLabel = rememberValueBadge(color = diaColor)
            val axisLabel = rememberTextComponent(
                color = MaterialTheme.colorScheme.onSurface,
                textSize = 9.sp,
                textAlignment = Layout.Alignment.ALIGN_CENTER,
                lineCount = 2,
                truncateAt = TextUtils.TruncateAt.END
            )
            val takenMarker = rememberDefaultCartesianMarker(
                label = rememberTextComponent(
                    color = takenMarkerColor,
                    textSize = 18.sp,
                    textAlignment = Layout.Alignment.ALIGN_CENTER,
                    lineCount = 2,
                    truncateAt = TextUtils.TruncateAt.END
                ),
                valueFormatter = remember {
                    DefaultCartesianMarker.ValueFormatter { _, _ -> "\n\n\u2713" }
                },
                labelPosition = DefaultCartesianMarker.LabelPosition.Bottom,
                indicator = null,
                guideline = null
            )
            val missedMarker = rememberDefaultCartesianMarker(
                label = rememberTextComponent(
                    color = missedMarkerColor,
                    textSize = 18.sp,
                    textAlignment = Layout.Alignment.ALIGN_CENTER,
                    lineCount = 2,
                    truncateAt = TextUtils.TruncateAt.END
                ),
                valueFormatter = remember {
                    DefaultCartesianMarker.ValueFormatter { _, _ -> "\n\n\u00d7" }
                },
                labelPosition = DefaultCartesianMarker.LabelPosition.Bottom,
                indicator = null,
                guideline = null
            )
            val medicationMarkers = remember(chartRecords) {
                chartRecords.mapIndexed { index, record ->
                    MedicationEventMarker(
                        x = index.toDouble(),
                        status = record.medicationStatus
                    )
                }
            }
            val lineProvider = LineCartesianLayer.LineProvider.series(
                LineCartesianLayer.rememberLine(
                    fill = LineCartesianLayer.LineFill.single(fill(sysColor)),
                    stroke = LineCartesianLayer.LineStroke.Continuous(2.dp.value, Paint.Cap.ROUND),
                    dataLabel = if (definition.showValueLabels) sysValueLabel else null
                ),
                LineCartesianLayer.rememberLine(
                    fill = LineCartesianLayer.LineFill.single(fill(diaColor)),
                    stroke = LineCartesianLayer.LineStroke.Continuous(2.dp.value, Paint.Cap.ROUND),
                    dataLabel = if (definition.showValueLabels) diaValueLabel else null
                )
            )
            val columnProvider = ColumnCartesianLayer.ColumnProvider.series(
                rememberLineComponent(fill = fill(pulseBarColor), thickness = 12.dp)
            )
            LaunchedEffect(chartRecords) {
                modelProducer.runTransaction {
                    lineSeries {
                        series(x = xValues, y = chartRecords.map { it.systolic ?: 0 })
                        series(x = xValues, y = chartRecords.map { it.diastolic ?: 0 })
                    }
                    columnSeries {
                        series(xValues, chartRecords.map { it.pulse ?: 0 })
                    }
                }
            }
            Box(
                Modifier
                    .fillMaxWidth()
                    .height(260.dp)
            ) {
                    CartesianChartHost(
                        chart = rememberCartesianChart(
                            rememberColumnCartesianLayer(
                                columnProvider = columnProvider,
                                rangeProvider = rangeProvider
                            ),
                            rememberLineCartesianLayer(
                                lineProvider = lineProvider,
                                pointSpacing = definition.recordSlotWidthDp.dp,
                                rangeProvider = rangeProvider
                            ),
                            startAxis = VerticalAxis.rememberStart(),
                            bottomAxis = HorizontalAxis.rememberBottom(
                                label = axisLabel,
                                valueFormatter = xFormatter,
                                itemPlacer = remember { HorizontalAxis.ItemPlacer.aligned(spacing = { 1 }, addExtremeLabelPadding = true) }
                            ),
                            persistentMarkers = {
                                medicationMarkers.forEach { event ->
                                    when (event.status) {
                                        MedicationStatus.TAKEN -> takenMarker at event.x
                                        MedicationStatus.MISSED -> missedMarker at event.x
                                    }
                                }
                            }
                        ),
                        modelProducer = modelProducer,
                        scrollState = rememberVicoScrollState(
                            scrollEnabled = definition.horizontalPastScroll,
                            initialScroll = Scroll.Absolute.End
                        ),
                        zoomState = rememberVicoZoomState(
                            zoomEnabled = true,
                            initialZoom = Zoom.x(definition.visibleRecordCount.coerceAtLeast(1).toDouble()),
                            minZoom = Zoom.Content,
                            maxZoom = Zoom.fixed(maxZoomRecords)
                        )
                    )
            }
            HorizontalDivider()
        }
    }
}

@Composable
private fun ChartLegendItem(label: String, color: Color, shape: LegendShape) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
        Canvas(Modifier.size(14.dp)) {
            when (shape) {
                LegendShape.Line -> drawLine(color, Offset(0f, size.height / 2f), Offset(size.width, size.height / 2f), strokeWidth = 4f)
                LegendShape.Bar -> drawRect(color, topLeft = Offset(size.width * 0.35f, size.height * 0.15f), size = androidx.compose.ui.geometry.Size(size.width * 0.3f, size.height * 0.7f))
                LegendShape.Dot -> drawCircle(color, radius = size.minDimension / 3f)
                LegendShape.Check -> {
                    drawCircle(color, radius = size.minDimension / 2.5f)
                    drawLine(Color.White, Offset(size.width * 0.3f, size.height * 0.55f), Offset(size.width * 0.45f, size.height * 0.7f), strokeWidth = 2f)
                    drawLine(Color.White, Offset(size.width * 0.45f, size.height * 0.7f), Offset(size.width * 0.72f, size.height * 0.32f), strokeWidth = 2f)
                }
                LegendShape.Cross -> {
                    drawCircle(color, radius = size.minDimension / 2.5f)
                    drawLine(Color.White, Offset(size.width * 0.32f, size.height * 0.32f), Offset(size.width * 0.68f, size.height * 0.68f), strokeWidth = 2f)
                    drawLine(Color.White, Offset(size.width * 0.68f, size.height * 0.32f), Offset(size.width * 0.32f, size.height * 0.68f), strokeWidth = 2f)
                }
            }
        }
        Text(label, style = MaterialTheme.typography.labelSmall)
    }
}

@Composable
private fun rememberValueBadge(color: Color) = rememberTextComponent(
    color = Color.White,
    textSize = 9.sp,
    textAlignment = Layout.Alignment.ALIGN_CENTER,
    padding = insets(horizontal = 4.dp, vertical = 1.dp),
    background = rememberShapeComponent(
        fill = fill(color)
    )
)

private enum class LegendShape { Line, Bar, Dot, Check, Cross }

private data class MedicationEventMarker(
    val x: Double,
    val status: MedicationStatus
)

private data class GraphRange(val minY: Double, val maxY: Double)

private fun buildGraphRange(values: List<Double>, definition: GraphDefinition): GraphRange {
    if (values.isEmpty()) return GraphRange(0.0, 1.0)
    return when (definition.yAxisStrategy) {
        AxisScaleStrategy.FromZero -> GraphRange(
            minY = 0.0,
            maxY = values.maxOrNull()?.plus(definition.maxPadding) ?: 1.0
        )
        AxisScaleStrategy.FixedRange -> GraphRange(
            minY = values.minOrNull()?.minus(definition.minPadding) ?: 0.0,
            maxY = values.maxOrNull()?.plus(definition.maxPadding) ?: 1.0
        )
        AxisScaleStrategy.DataRange,
        AxisScaleStrategy.PaddedDataRange,
        AxisScaleStrategy.PerMetricAxis,
        AxisScaleStrategy.LogScale -> {
            val min = values.minOrNull() ?: 0.0
            val max = values.maxOrNull() ?: min + 1.0
            val paddedMin = (min - definition.minPadding).coerceAtLeast(0.0)
            val paddedMax = max + definition.maxPadding
            GraphRange(minY = paddedMin, maxY = paddedMax)
        }
    }
}

private fun seriesColor(id: String): Color = when (id) {
    "sys" -> Color(0xFF2F80ED)
    "dia" -> Color(0xFFF59E0B)
    "pulse" -> Color(0xFF10B981)
    else -> Color(0xFF6B7280)
}

@Composable
fun NumberStepper(label: String, value: Int?, range: IntRange, onChange: (Int?) -> Unit, modifier: Modifier = Modifier) {
    Row(
        modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            label,
            style = MaterialTheme.typography.titleSmall,
            modifier = Modifier.weight(1f),
            maxLines = 2
        )
        FilledTonalIconButton(
            onClick = { onChange(((value ?: range.first) - 1).coerceIn(range)) },
            modifier = Modifier.size(48.dp)
        ) {
            Text("-", style = MaterialTheme.typography.titleMedium)
        }
        OutlinedTextField(
            value = value?.toString().orEmpty(),
            onValueChange = { onChange(it.toIntOrNull()?.coerceIn(range)) },
            modifier = Modifier.width(104.dp),
            singleLine = true,
            textStyle = MaterialTheme.typography.titleMedium.copy(textAlign = TextAlign.Center),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        FilledTonalIconButton(
            onClick = { onChange(((value ?: range.first) + 1).coerceIn(range)) },
            modifier = Modifier.size(48.dp)
        ) {
            Icon(Icons.Default.Add, contentDescription = "Increase $label")
        }
    }
}

@Composable
fun CompactNumberStepper(label: String, value: Int?, range: IntRange, onChange: (Int?) -> Unit, modifier: Modifier = Modifier) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(label, style = MaterialTheme.typography.labelMedium)
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            FilledTonalIconButton(
                onClick = { onChange(((value ?: range.first) - 1).coerceIn(range)) },
                modifier = Modifier.size(48.dp)
            ) {
                Text("-", style = MaterialTheme.typography.titleLarge)
            }
            OutlinedTextField(
                value = value?.toString().orEmpty(),
                onValueChange = { onChange(it.toIntOrNull()?.coerceIn(range)) },
                modifier = Modifier.width(78.dp),
                singleLine = true,
                textStyle = MaterialTheme.typography.titleMedium,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
            FilledTonalIconButton(
                onClick = { onChange(((value ?: range.first) + 1).coerceIn(range)) },
                modifier = Modifier.size(48.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Increase $label")
            }
        }
    }
}


