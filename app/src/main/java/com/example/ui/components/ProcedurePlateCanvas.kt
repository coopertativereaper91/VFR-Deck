package com.example.ui.components

import android.graphics.Paint
import android.graphics.Typeface
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import com.example.data.seed.NormalizedRect
import com.example.data.seed.ProcedurePlate

internal data class PlatePalette(
    val paper: Color,
    val ink: Color,
    val muted: Color,
    val grid: Color,
    val headerBg: Color,
    val navBlue: Color,
    val accent: Color,
    val warn: Color,
    val danger: Color,
    val magenta: Color,
)

private fun paletteFor(nightMode: Boolean): PlatePalette = if (nightMode) {
    PlatePalette(
        paper = Color(0xFF0F172A),
        ink = Color(0xFFE2E8F0),
        muted = Color(0xFF94A3B8),
        grid = Color(0xFF233652),
        headerBg = Color(0xFF16253E),
        navBlue = Color(0xFF38BDF8),
        accent = Color(0xFF34D399),
        warn = Color(0xFFFBBF24),
        danger = Color(0xFFFB7185),
        magenta = Color(0xFFE879F9),
    )
} else {
    PlatePalette(
        paper = Color(0xFFFAFCFF),
        ink = Color(0xFF0F172A),
        muted = Color(0xFF475569),
        grid = Color(0xFFCBD5E1),
        headerBg = Color(0xFFE6F0FA),
        navBlue = Color(0xFF0284C7),
        accent = Color(0xFF059669),
        warn = Color(0xFFD97706),
        danger = Color(0xFFE11D48),
        magenta = Color(0xFFA21CAF),
    )
}

@DrawableRes
internal fun realPlateDrawableRes(plateId: String): Int? = null

@Composable
fun CleanProcedurePlateView(
    plate: ProcedurePlate,
    nightMode: Boolean,
    scale: Float,
    offsetX: Float,
    offsetY: Float,
    highlightRect: NormalizedRect? = null,
    highlightColor: Color = Color(0xFF38BDF8),
    missTapNormalized: Offset? = null,
    hideQuizAnswers: Boolean = false,
    onTransform: (zoom: Float, panX: Float, panY: Float) -> Unit,
    onTapNormalized: (nx: Float, ny: Float) -> Unit,
    onDoubleTap: (nx: Float, ny: Float) -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = paletteFor(nightMode)
    val density = LocalDensity.current
    val curScale by rememberUpdatedState(scale)
    val curOffX by rememberUpdatedState(offsetX)
    val curOffY by rememberUpdatedState(offsetY)
    val curOnTap by rememberUpdatedState(onTapNormalized)
    val curOnDoubleTap by rememberUpdatedState(onDoubleTap)

    BoxWithConstraints(
        modifier = modifier
            .aspectRatio(0.74f)
            .clip(RoundedCornerShape(14.dp))
            .background(palette.paper)
            .border(1.5.dp, palette.grid, RoundedCornerShape(14.dp))
            .pointerInput(plate.id) {
                detectTransformGestures { _, pan, zoom, _ ->
                    onTransform(zoom, pan.x, pan.y)
                }
            }
            .pointerInput(plate.id) {
                detectTapGestures(
                    onTap = { pos ->
                        val w = size.width.toFloat().coerceAtLeast(1f)
                        val h = size.height.toFloat().coerceAtLeast(1f)
                        val lx = (pos.x - curOffX - w / 2f) / curScale + w / 2f
                        val ly = (pos.y - curOffY - h / 2f) / curScale + h / 2f
                        if (lx in 0f..w && ly in 0f..h) {
                            curOnTap((lx / w).coerceIn(0f, 1f), (ly / h).coerceIn(0f, 1f))
                        }
                    },
                    onDoubleTap = { pos ->
                        val w = size.width.toFloat().coerceAtLeast(1f)
                        val h = size.height.toFloat().coerceAtLeast(1f)
                        val lx = (pos.x - curOffX - w / 2f) / curScale + w / 2f
                        val ly = (pos.y - curOffY - h / 2f) / curScale + h / 2f
                        curOnDoubleTap((lx / w).coerceIn(0f, 1f), (ly / h).coerceIn(0f, 1f))
                    },
                )
            },
    ) {
        val strokePx = with(density) { 2.5.dp.toPx() }
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                    translationX = offsetX
                    translationY = offsetY
                },
        ) {
            drawChartHeader(plate, palette)
            when (plate.id) {
                "vfr_airspace_cake" -> drawAirspaceCakeChart(palette, hideAnswers = hideQuizAnswers)
                "vfr_sectional_nav" -> drawSectionalSnippetChart(palette, hideAnswers = hideQuizAnswers)
                "vfr_traffic_pattern" -> drawTrafficPatternChart(palette, hideAnswers = hideQuizAnswers)
                "vfr_airport_signs" -> drawAirportSignsChart(palette, hideAnswers = hideQuizAnswers)
                "vfr_light_guns" -> drawLightGunChart(palette, hideAnswers = hideQuizAnswers)
                "vfr_right_of_way" -> drawRightOfWayChart(palette, hideAnswers = hideQuizAnswers)
                "vfr_special_use" -> drawSpecialUseChart(palette, hideAnswers = hideQuizAnswers)
                "vfr_wx_minimums" -> drawWxMinimumsChart(palette, hideAnswers = hideQuizAnswers)
                "vfr_runway_markings" -> drawRunwayMarkingsChart(palette, hideAnswers = hideQuizAnswers)
                else -> drawCruiseAltitudeChart(palette, hideAnswers = hideQuizAnswers)
            }

            if (highlightRect != null) {
                drawRoundRect(
                    color = highlightColor.copy(alpha = 0.22f),
                    topLeft = Offset(highlightRect.left * size.width, highlightRect.top * size.height),
                    size = Size(
                        (highlightRect.right - highlightRect.left) * size.width,
                        (highlightRect.bottom - highlightRect.top) * size.height,
                    ),
                    cornerRadius = CornerRadius(12f, 12f),
                )
                drawRoundRect(
                    color = highlightColor,
                    topLeft = Offset(highlightRect.left * size.width, highlightRect.top * size.height),
                    size = Size(
                        (highlightRect.right - highlightRect.left) * size.width,
                        (highlightRect.bottom - highlightRect.top) * size.height,
                    ),
                    cornerRadius = CornerRadius(12f, 12f),
                    style = Stroke(width = strokePx),
                )
            }
            if (missTapNormalized != null) {
                val cx = missTapNormalized.x * size.width
                val cy = missTapNormalized.y * size.height
                drawCircle(color = palette.danger.copy(alpha = 0.28f), radius = size.minDimension * 0.045f, center = Offset(cx, cy))
                drawCircle(color = palette.danger, radius = size.minDimension * 0.045f, center = Offset(cx, cy), style = Stroke(width = strokePx))
            }
        }
    }
}

private fun DrawScope.drawChartHeader(plate: ProcedurePlate, p: PlatePalette) {
    drawRect(color = p.headerBg, topLeft = Offset(0f, 0f), size = Size(size.width, size.height * 0.13f))
    drawLine(p.navBlue, Offset(0f, size.height * 0.13f), Offset(size.width, size.height * 0.13f), strokeWidth = 3f)
    drawChartText(plate.airportCode, size.width * 0.05f, size.height * 0.052f, size.width * 0.048f, p.navBlue, bold = true)
    drawChartText(plate.title, size.width * 0.05f, size.height * 0.095f, size.width * 0.036f, p.ink, bold = true)
    drawChartText("VFR DECK", size.width * 0.95f, size.height * 0.052f, size.width * 0.028f, p.muted, bold = true, align = Paint.Align.RIGHT)
}

internal fun DrawScope.drawChartText(
    text: String,
    x: Float,
    y: Float,
    textSizePx: Float,
    color: Color,
    bold: Boolean = false,
    align: Paint.Align = Paint.Align.LEFT,
) {
    drawContext.canvas.nativeCanvas.drawText(
        text,
        x,
        y,
        Paint(Paint.ANTI_ALIAS_FLAG).apply {
            this.color = color.toArgb()
            this.textSize = textSizePx
            this.textAlign = align
            typeface = Typeface.create(Typeface.SANS_SERIF, if (bold) Typeface.BOLD else Typeface.NORMAL)
        },
    )
}

private fun DrawScope.drawAirspaceCakeChart(p: PlatePalette, hideAnswers: Boolean = false) {
    val w = size.width
    val h = size.height

    // Class A top band
    drawRoundRect(p.danger.copy(alpha = 0.2f), Offset(w * 0.06f, h * 0.15f), Size(w * 0.88f, h * 0.10f), CornerRadius(10f, 10f))
    drawRoundRect(p.danger, Offset(w * 0.06f, h * 0.15f), Size(w * 0.88f, h * 0.10f), CornerRadius(10f, 10f), style = Stroke(2.5f))
    drawChartText(if (hideAnswers) "CLASS A · 18,000' MSL – FL600" else "CLASS A · 18,000' MSL – FL600 (IFR ONLY)", w * 0.5f, h * 0.205f, w * 0.033f, p.danger, true, Paint.Align.CENTER)
    drawChartText(if (hideAnswers) "Rule hidden during T/F" else "Set Altimeter 29.92 · No VFR Allowed", w * 0.5f, h * 0.236f, w * 0.025f, p.muted, false, Paint.Align.CENTER)

    // Class B Inverted Wedding Cake
    val bTopW = w * 0.36f
    drawRect(p.navBlue.copy(alpha = 0.22f), Offset(w * 0.32f, h * 0.29f), Size(bTopW, h * 0.09f))
    drawRect(p.navBlue.copy(alpha = 0.28f), Offset(w * 0.38f, h * 0.38f), Size(w * 0.24f, h * 0.09f))
    drawRect(p.navBlue.copy(alpha = 0.36f), Offset(w * 0.44f, h * 0.47f), Size(w * 0.12f, h * 0.11f))
    drawRect(p.navBlue, Offset(w * 0.32f, h * 0.29f), Size(bTopW, h * 0.09f), style = Stroke(2.5f))
    drawRect(p.navBlue, Offset(w * 0.38f, h * 0.38f), Size(w * 0.24f, h * 0.09f), style = Stroke(2.5f))
    drawRect(p.navBlue, Offset(w * 0.44f, h * 0.47f), Size(w * 0.12f, h * 0.11f), style = Stroke(2.5f))
    drawChartText("CLASS B · 10,000' TYP", w * 0.5f, h * 0.345f, w * 0.0245f, p.navBlue, true, Paint.Align.CENTER)
    drawChartText(if (hideAnswers) "Entry: ?" else "EXPLICIT CLEARANCE", w * 0.5f, h * 0.435f, w * 0.022f, p.ink, true, Paint.Align.CENTER)
    drawChartText(if (hideAnswers) "Wx: ?" else "3 SM CoC", w * 0.5f, h * 0.535f, w * 0.022f, p.ink, true, Paint.Align.CENTER)

    // Class C/D boxes
    drawRoundRect(p.magenta.copy(alpha = 0.18f), Offset(w * 0.08f, h * 0.60f), Size(w * 0.38f, h * 0.16f), CornerRadius(10f, 10f))
    drawRoundRect(p.magenta, Offset(w * 0.08f, h * 0.60f), Size(w * 0.38f, h * 0.16f), CornerRadius(10f, 10f), style = Stroke(2.5f))
    drawChartText("CLASS C · 4,000' AGL TYP", w * 0.27f, h * 0.655f, w * 0.0235f, p.magenta, true, Paint.Align.CENTER)
    drawChartText(if (hideAnswers) "Comms / Equip: ?" else "2-Way Comms + Mode C", w * 0.27f, h * 0.695f, w * 0.024f, p.ink, false, Paint.Align.CENTER)
    drawChartText(if (hideAnswers) "Wx: ?" else "ADS-B Out · 3-152s", w * 0.27f, h * 0.73f, w * 0.023f, p.muted, false, Paint.Align.CENTER)

    drawRoundRect(p.navBlue.copy(alpha = 0.14f), Offset(w * 0.54f, h * 0.60f), Size(w * 0.38f, h * 0.16f), CornerRadius(10f, 10f))
    drawRoundRect(p.navBlue, Offset(w * 0.54f, h * 0.60f), Size(w * 0.38f, h * 0.16f), CornerRadius(10f, 10f), style = Stroke(2.5f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 8f))))
    drawChartText("CLASS D · 2,500' AGL TYP", w * 0.73f, h * 0.655f, w * 0.0235f, p.navBlue, true, Paint.Align.CENTER)
    drawChartText(if (hideAnswers) "Comms / Equip: ?" else "2-Way Comms w/ Tower", w * 0.73f, h * 0.695f, w * 0.025f, p.ink, false, Paint.Align.CENTER)
    drawChartText(if (hideAnswers) "Transponder: ?" else "No Transponder Req*", w * 0.73f, h * 0.73f, w * 0.024f, p.muted, false, Paint.Align.CENTER)

    // Terrain / ground line
    drawLine(p.ink, Offset(w * 0.05f, h * 0.80f), Offset(w * 0.95f, h * 0.80f), strokeWidth = 4f)
    drawChartText("GROUND / SURFACE (SFC)", w * 0.5f, h * 0.825f, w * 0.023f, p.muted, true, Paint.Align.CENTER)

    // Bottom Weather Minimums Strip
    drawRoundRect(p.headerBg, Offset(w * 0.06f, h * 0.84f), Size(w * 0.88f, h * 0.12f), CornerRadius(12f, 12f))
    drawRoundRect(p.accent, Offset(w * 0.06f, h * 0.84f), Size(w * 0.88f, h * 0.12f), CornerRadius(12f, 12f), style = Stroke(2f))
    if (hideAnswers) {
        drawChartText("T/F QUIZ MODE · MINIMUMS HIDDEN", w * 0.5f, h * 0.89f, w * 0.028f, p.warn, true, Paint.Align.CENTER)
        drawChartText("Finish quiz or switch to Explore to reveal all values.", w * 0.5f, h * 0.928f, w * 0.024f, p.muted, false, Paint.Align.CENTER)
    } else {
        drawChartText("14 CFR §91.155 VFR WEATHER MINIMUMS", w * 0.5f, h * 0.875f, w * 0.028f, p.accent, true, Paint.Align.CENTER)
        drawChartText("E <10k / C / D: 3 SM · 500↓ 1,000↑ 2,000↔", w * 0.5f, h * 0.908f, w * 0.026f, p.ink, false, Paint.Align.CENTER)
        drawChartText("E/G ≥10k: 5-111  |  G Day ≤1,200 AGL: 1 CoC", w * 0.5f, h * 0.938f, w * 0.025f, p.muted, false, Paint.Align.CENTER)
    }
}

private fun DrawScope.drawSectionalSnippetChart(p: PlatePalette, hideAnswers: Boolean = false) {
    val w = size.width
    val h = size.height

    // Subtle lat/lon grid
    for (i in 1..4) {
        drawLine(p.grid.copy(alpha = 0.5f), Offset(w * (0.2f * i), h * 0.14f), Offset(w * (0.2f * i), h * 0.83f), strokeWidth = 1.5f)
    }
    drawLine(p.grid.copy(alpha = 0.5f), Offset(0f, h * 0.45f), Offset(w, h * 0.45f), strokeWidth = 1.5f)

    // MEF Quadrangle Number
    drawRoundRect(p.navBlue.copy(alpha = 0.08f), Offset(w * 0.08f, h * 0.18f), Size(w * 0.28f, h * 0.20f), CornerRadius(10f, 10f))
    drawChartText("4²", w * 0.22f, h * 0.305f, w * 0.11f, p.navBlue, true, Paint.Align.CENTER)
    drawChartText(if (hideAnswers) "VALUE: ?" else "MEF 4,200' MSL", w * 0.22f, h * 0.355f, w * 0.026f, p.muted, true, Paint.Align.CENTER)

    // Class D airport dashed ring
    val dc = Offset(w * 0.57f, h * 0.50f)
    val dr = w * 0.15f
    drawCircle(p.navBlue.copy(alpha = 0.09f), dr, dc)
    drawCircle(p.navBlue, dr, dc, style = Stroke(3.5f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(14f, 10f))))
    drawCircle(p.navBlue, w * 0.045f, dc)
    drawLine(p.paper, Offset(dc.x - w * 0.028f, dc.y + w * 0.01f), Offset(dc.x + w * 0.028f, dc.y - w * 0.01f), strokeWidth = 5f)
    drawChartText("[27]", dc.x + dr * 0.58f, dc.y - dr * 0.55f, w * 0.036f, p.navBlue, true, Paint.Align.CENTER)
    drawChartText(if (hideAnswers) "AIRSPACE: ?" else "CLASS D · TOWER", dc.x, dc.y + dr + w * 0.042f, w * 0.028f, p.navBlue, true, Paint.Align.CENTER)

    // Magenta non-towered field
    val mc = Offset(w * 0.80f, h * 0.27f)
    drawCircle(p.magenta, w * 0.035f, mc, style = Stroke(4f))
    drawChartText(if (hideAnswers) "FIELD: ?" else "CTAF 122.8", mc.x, mc.y + w * 0.072f, w * 0.026f, p.magenta, true, Paint.Align.CENTER)

    // VOR Compass Rose
    val vc = Offset(w * 0.27f, h * 0.72f)
    val vr = w * 0.125f
    drawCircle(p.navBlue.copy(alpha = 0.06f), vr, vc)
    drawCircle(p.navBlue, vr, vc, style = Stroke(2.5f))
    drawLine(p.navBlue, Offset(vc.x, vc.y - vr), Offset(vc.x, vc.y - vr + 16f), strokeWidth = 3f)
    drawChartText(if (hideAnswers) "NORTH: ?" else "N 0° MAG", vc.x, vc.y - vr - 8f, w * 0.025f, p.navBlue, true, Paint.Align.CENTER)
    drawChartText("VOR 114.0", vc.x, vc.y + 8f, w * 0.026f, p.ink, true, Paint.Align.CENTER)

    // Footer legend
    drawRoundRect(p.headerBg, Offset(w * 0.06f, h * 0.84f), Size(w * 0.88f, h * 0.12f), CornerRadius(12f, 12f))
    if (hideAnswers) {
        drawChartText("T/F QUIZ MODE · LEGEND HIDDEN", w * 0.5f, h * 0.885f, w * 0.028f, p.warn, true, Paint.Align.CENTER)
        drawChartText("Finish quiz or switch to Explore to reveal chart labels.", w * 0.5f, h * 0.923f, w * 0.024f, p.muted, false, Paint.Align.CENTER)
    } else {
        drawChartText("SECTIONAL SCALE 1:500,000 (~6.86 NM/IN)", w * 0.5f, h * 0.88f, w * 0.027f, p.ink, true, Paint.Align.CENTER)
        drawChartText("Blue = Towered  ·  Magenta = Non-Towered  ·  1° Lat = 60 NM", w * 0.5f, h * 0.92f, w * 0.025f, p.muted, false, Paint.Align.CENTER)
    }
}
