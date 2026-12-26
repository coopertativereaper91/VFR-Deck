package com.example.ui.screens

import android.graphics.Paint
import android.graphics.Typeface
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.components.StatusPill
import com.example.ui.theme.IfrTheme
import com.example.ui.theme.MonoCodeStyle
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.random.Random

private enum class PatternEntryType(val label: String, val tip: String) {
    FORTY_FIVE_DW("45° Downwind", "Pattern side arrival — join midfield downwind on a 45° angle at published TPA."),
    OVERFLY_TEARDROP("Overfly +500' → Teardrop / 45°", "Opposite side: cross midfield ≥500 ft above TPA, descend outside the pattern ~2 NM out, and turn back onto the 45° downwind entry."),
    EXTENDED_REJOIN("Offset & Join 45° Downwind", "Near the approach or departure end: maneuver well clear of final/departure traffic to establish the standard 45° midfield downwind entry at TPA."),
}

private fun normAngle(deg: Float): Float = ((deg % 360f) + 360f) % 360f

private fun computePatternEntry(runwayHeading: Float, arrivalBearing: Float, rightTraffic: Boolean): PatternEntryType {
    // Arrival bearing = bearing FROM airport TO aircraft
    val sideAngle = if (rightTraffic) {
        normAngle(arrivalBearing - runwayHeading)
    } else {
        normAngle(runwayHeading - arrivalBearing)
    }
    return when {
        sideAngle in 30f..155f -> PatternEntryType.FORTY_FIVE_DW
        sideAngle in 205f..335f -> PatternEntryType.OVERFLY_TEARDROP
        else -> PatternEntryType.EXTENDED_REJOIN
    }
}

@Composable
fun HoldingTrainerScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val cs = MaterialTheme.colorScheme
    val ext = IfrTheme.colors

    var runwayHeading by remember { mutableFloatStateOf(270f) }
    var arrivalBearing by remember { mutableFloatStateOf(190f) }
    var rightTraffic by remember { mutableStateOf(false) }
    var selectedGuess by remember { mutableStateOf<PatternEntryType?>(null) }
    var streak by remember { mutableIntStateOf(0) }
    var attempts by remember { mutableIntStateOf(0) }

    val recommended = remember(runwayHeading, arrivalBearing, rightTraffic) {
        computePatternEntry(runwayHeading, arrivalBearing, rightTraffic)
    }

    val runwayNum = remember(runwayHeading) {
        val n = ((runwayHeading / 10f).roundToInt()).let { if (it == 0) 36 else it }
        "%02d".format(n)
    }

    BackHandler { onBack() }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(cs.background)
            .windowInsetsPadding(WindowInsets.safeDrawing),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconButton(onClick = onBack, modifier = Modifier.testTag("pattern_back_button")) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back", tint = cs.onBackground)
            }
            Column(modifier = Modifier.weight(1f)) {
                Text("Traffic Pattern Entry", style = MaterialTheme.typography.titleLarge, color = cs.onBackground)
                Text("AC 90-66C · Non-Towered Arrivals", style = MaterialTheme.typography.labelSmall, color = cs.onSurfaceVariant)
            }
            StatusPill(
                text = if (attempts > 0) "$streak/$attempts" else "RWY $runwayNum",
                backgroundColor = cs.primaryContainer,
                contentColor = cs.onPrimaryContainer,
            )
            IconButton(
                onClick = {
                    val rwys = listOf(90f, 180f, 270f, 360f)
                    runwayHeading = rwys[Random.nextInt(rwys.size)]
                    arrivalBearing = (Random.nextInt(0, 36) * 10).toFloat()
                    rightTraffic = Random.nextBoolean()
                    selectedGuess = null
                },
            ) {
                Icon(Icons.Rounded.Refresh, contentDescription = "Random scenario", tint = cs.primary)
            }
        }

        Box(contentAlignment = Alignment.TopCenter, modifier = Modifier.fillMaxSize()) {
            LazyColumn(
                modifier = Modifier.fillMaxSize().widthIn(max = 700.dp),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                item {
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = cs.surfaceContainer),
                        modifier = Modifier.fillMaxWidth().border(1.dp, cs.outlineVariant, RoundedCornerShape(20.dp)),
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = "RWY $runwayNum · ${if (rightTraffic) "RIGHT" else "LEFT"} Traffic",
                                    style = MonoCodeStyle.copy(fontWeight = FontWeight.Bold),
                                    color = cs.primary,
                                )
                                Text(
                                    text = "From ${arrivalBearing.roundToInt()}°",
                                    style = MonoCodeStyle,
                                    color = cs.onSurfaceVariant,
                                )
                            }

                            Canvas(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(250.dp),
                            ) {
                                val cx = size.width / 2f
                                val cy = size.height / 2f
                                val r = size.minDimension * 0.42f

                                // Compass ring
                                drawCircle(cs.outlineVariant, r, Offset(cx, cy), style = Stroke(2f))
                                drawContext.canvas.nativeCanvas.apply {
                                    val tp = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                                        color = cs.onSurfaceVariant.toArgb()
                                        textSize = 26f
                                        textAlign = Paint.Align.CENTER
                                        typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
                                    }
                                    drawText("N", cx, cy - r - 8f, tp)
                                    drawText("S", cx, cy + r + 24f, tp)
                                    drawText("E", cx + r + 16f, cy + 9f, tp)
                                    drawText("W", cx - r - 16f, cy + 9f, tp)
                                }

                                // Rotate runway + pattern
                                rotate(degrees = runwayHeading, pivot = Offset(cx, cy)) {
                                    val patSide = if (rightTraffic) 1f else -1f
                                    // Pattern rectangle (offset downwind)
                                    val dwLeft = if (patSide > 0f) cx + r * 0.08f else cx - r * 0.48f
                                    drawRect(
                                        color = cs.primary.copy(alpha = 0.7f),
                                        topLeft = Offset(dwLeft, cy - r * 0.40f),
                                        size = Size(r * 0.40f, r * 0.80f),
                                        style = Stroke(width = 4f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f))),
                                    )
                                    // Runway strip (vertical = north/heading 0 before rotate)
                                    drawRect(
                                        color = cs.onSurface,
                                        topLeft = Offset(cx - r * 0.07f, cy - r * 0.34f),
                                        size = Size(r * 0.14f, r * 0.68f),
                                    )
                                    // Dashed centerline
                                    drawLine(
                                        color = cs.background,
                                        start = Offset(cx, cy - r * 0.28f),
                                        end = Offset(cx, cy + r * 0.28f),
                                        strokeWidth = 3f,
                                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f)),
                                    )
                                    // Landing direction arrow (flying toward heading = upward before rotate)
                                    val tipY = cy - r * 0.50f
                                    drawLine(
                                        color = cs.primary,
                                        start = Offset(cx, cy - r * 0.36f),
                                        end = Offset(cx, tipY),
                                        strokeWidth = 4f,
                                    )
                                    drawLine(
                                        color = cs.primary,
                                        start = Offset(cx, tipY),
                                        end = Offset(cx - r * 0.055f, tipY + r * 0.08f),
                                        strokeWidth = 4f,
                                    )
                                    drawLine(
                                        color = cs.primary,
                                        start = Offset(cx, tipY),
                                        end = Offset(cx + r * 0.055f, tipY + r * 0.08f),
                                        strokeWidth = 4f,
                                    )
                                }

                                // Aircraft position dot approaching from arrivalBearing
                                val rad = (arrivalBearing - 90f) * PI / 180.0
                                val ax = cx + (r * 0.88f * cos(rad)).toFloat()
                                val ay = cy + (r * 0.88f * sin(rad)).toFloat()
                                drawLine(ext.warning, Offset(ax, ay), Offset(cx, cy), strokeWidth = 4f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f)))
                                drawCircle(ext.warning, 14f, Offset(ax, ay))
                                drawCircle(cs.background, 6f, Offset(ax, ay))
                            }

                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                FilterChip(
                                    selected = !rightTraffic,
                                    onClick = { rightTraffic = false; selectedGuess = null },
                                    label = { Text("Left Traffic") },
                                )
                                FilterChip(
                                    selected = rightTraffic,
                                    onClick = { rightTraffic = true; selectedGuess = null },
                                    label = { Text("Right Traffic") },
                                )
                            }

                            Text("Runway Heading: ${runwayHeading.roundToInt()}° (RWY $runwayNum)", style = MaterialTheme.typography.labelMedium, color = cs.onSurface)
                            Slider(
                                value = runwayHeading,
                                onValueChange = { runwayHeading = it; selectedGuess = null },
                                valueRange = 10f..360f,
                            )

                            Text("Aircraft Arriving From Bearing: ${arrivalBearing.roundToInt()}°", style = MaterialTheme.typography.labelMedium, color = cs.onSurface)
                            Slider(
                                value = arrivalBearing,
                                onValueChange = { arrivalBearing = it; selectedGuess = null },
                                valueRange = 0f..359f,
                            )
                        }
                    }
                }

                item {
                    Text("Select the Recommended Entry", style = MaterialTheme.typography.titleMedium, color = cs.onBackground)
                    Spacer(modifier = Modifier.height(8.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        PatternEntryType.entries.forEach { entry ->
                            val isSelected = selectedGuess == entry
                            val isCorrect = entry == recommended
                            val container = when {
                                selectedGuess != null && isCorrect -> ext.successContainer
                                isSelected && !isCorrect -> ext.dangerContainer
                                else -> cs.surfaceContainer
                            }
                            val content = when {
                                selectedGuess != null && isCorrect -> ext.onSuccessContainer
                                isSelected && !isCorrect -> ext.onDangerContainer
                                else -> cs.onSurface
                            }
                            Button(
                                onClick = {
                                    if (selectedGuess == null) {
                                        attempts += 1
                                        if (entry == recommended) streak += 1
                                    }
                                    selectedGuess = entry
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = container, contentColor = content),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.fillMaxWidth().height(50.dp),
                            ) {
                                Text(entry.label, style = MaterialTheme.typography.labelLarge)
                            }
                        }
                    }
                }

                selectedGuess?.let { guess ->
                    val correct = guess == recommended
                    item {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = if (correct) ext.successContainer.copy(alpha = 0.65f) else ext.warningContainer.copy(alpha = 0.65f),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    text = if (correct) "Spot On · ${recommended.label}" else "Recommended · ${recommended.label}",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = cs.onSurface,
                                )
                                Text(recommended.tip, style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant)
                            }
                        }
                    }
                }

                item {
                    OutlinedButton(
                        onClick = {
                            arrivalBearing = (Random.nextInt(0, 36) * 10).toFloat()
                            selectedGuess = null
                        },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth().height(48.dp),
                    ) {
                        Text("Next Arrival Scenario")
                    }
                }
            }
        }
    }
}
