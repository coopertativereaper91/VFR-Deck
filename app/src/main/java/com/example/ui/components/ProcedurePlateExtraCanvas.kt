package com.example.ui.components

import android.graphics.Paint
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

internal fun DrawScope.drawTrafficPatternChart(p: PlatePalette, hideAnswers: Boolean = false) {
    val w = size.width
    val h = size.height

    // Pattern rectangle (Left Traffic RWY 27: downwind south/below runway, turns counter-clockwise)
    val rectLeft = w * 0.24f
    val rectRight = w * 0.78f
    val rwyY = h * 0.34f
    val dwY = h * 0.62f
    drawRoundRect(
        color = p.navBlue,
        topLeft = Offset(rectLeft, rwyY),
        size = Size(rectRight - rectLeft, dwY - rwyY),
        cornerRadius = CornerRadius(24f, 24f),
        style = Stroke(width = 4.5f),
    )

    // 45° entry arrow joining Eastbound downwind from lower-left (pattern side)
    val entryStart = Offset(w * 0.34f, h * 0.76f)
    val entryEnd = Offset(w * 0.51f, dwY)
    drawLine(p.accent, entryStart, entryEnd, strokeWidth = 6f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 8f)))
    drawCircle(p.accent, 8f, entryEnd)
    drawChartText(if (hideAnswers) "ENTRY: ?" else "45° MIDFIELD ENTRY", w * 0.44f, h * 0.79f, w * 0.025f, p.accent, true, Paint.Align.CENTER)

    // Runway 27 strip
    drawRect(p.ink.copy(alpha = 0.85f), Offset(w * 0.32f, rwyY - h * 0.028f), Size(w * 0.36f, h * 0.056f))
    drawLine(p.paper, Offset(w * 0.34f, rwyY), Offset(w * 0.66f, rwyY), strokeWidth = 3f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 10f)))
    drawChartText("27", w * 0.635f, rwyY + w * 0.014f, w * 0.036f, p.paper, true, Paint.Align.CENTER)
    drawChartText("09", w * 0.365f, rwyY + w * 0.014f, w * 0.036f, p.paper, true, Paint.Align.CENTER)

    // Leg Labels (counter-clockwise = LEFT turns)
    if (hideAnswers) {
        drawChartText("LEG A", w * 0.28f, rwyY - h * 0.048f, w * 0.024f, p.muted, true, Paint.Align.CENTER)
        drawChartText("LEG B", w * 0.73f, rwyY - h * 0.048f, w * 0.024f, p.muted, true, Paint.Align.CENTER)
        drawChartText("LEG C", w * 0.13f, (rwyY + dwY) / 2f, w * 0.023f, p.muted, true, Paint.Align.CENTER)
        drawChartText("LEG D", w * 0.86f, (rwyY + dwY) / 2f, w * 0.024f, p.muted, true, Paint.Align.CENTER)
        drawChartText("LEG E", w * 0.56f, dwY + h * 0.046f, w * 0.025f, p.muted, true, Paint.Align.CENTER)
    } else {
        drawChartText("← DEPARTURE", w * 0.28f, rwyY - h * 0.048f, w * 0.025f, p.accent, true, Paint.Align.CENTER)
        drawChartText("FINAL ←", w * 0.73f, rwyY - h * 0.048f, w * 0.026f, p.warn, true, Paint.Align.CENTER)
        drawChartText("↓ CROSSWIND", w * 0.13f, (rwyY + dwY) / 2f, w * 0.023f, p.navBlue, true, Paint.Align.CENTER)
        drawChartText("BASE ↑", w * 0.86f, (rwyY + dwY) / 2f, w * 0.025f, p.navBlue, true, Paint.Align.CENTER)
        drawChartText("DOWNWIND (EAST) →", w * 0.56f, dwY + h * 0.046f, w * 0.027f, p.navBlue, true, Paint.Align.CENTER)
    }

    // Segmented circle + L-marker cleanly above runway
    val sc = Offset(w * 0.50f, h * 0.20f)
    drawCircle(p.warn, w * 0.046f, sc, style = Stroke(3f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f))))
    drawChartText(if (hideAnswers) "?" else "L-TRAFFIC", sc.x, sc.y + w * 0.010f, w * 0.019f, p.warn, true, Paint.Align.CENTER)

    // CTAF Rule Footer
    drawRoundRect(p.headerBg, Offset(w * 0.06f, h * 0.84f), Size(w * 0.88f, h * 0.12f), CornerRadius(12f, 12f))
    if (hideAnswers) {
        drawChartText("T/F QUIZ MODE · PATTERN RULES HIDDEN", w * 0.5f, h * 0.885f, w * 0.027f, p.warn, true, Paint.Align.CENTER)
        drawChartText("Finish quiz or switch to Explore to reveal labels.", w * 0.5f, h * 0.923f, w * 0.024f, p.muted, false, Paint.Align.CENTER)
    } else {
        drawChartText("TPA 1,000' AGL · LEFT TURNS STANDARD", w * 0.5f, h * 0.885f, w * 0.028f, p.ink, true, Paint.Align.CENTER)
        drawChartText("CTAF: 10 NM · 45° · Downwind · Base · Final · Clear", w * 0.5f, h * 0.923f, w * 0.025f, p.muted, false, Paint.Align.CENTER)
    }
}

internal fun DrawScope.drawAirportSignsChart(p: PlatePalette, hideAnswers: Boolean = false) {
    val w = size.width
    val h = size.height

    // Mandatory Red Sign
    drawRoundRect(Color(0xFFDC2626), Offset(w * 0.08f, h * 0.22f), Size(w * 0.38f, h * 0.16f), CornerRadius(12f, 12f))
    drawRoundRect(Color.White, Offset(w * 0.095f, h * 0.235f), Size(w * 0.35f, h * 0.13f), CornerRadius(8f, 8f), style = Stroke(3f))
    drawChartText("27 - 09", w * 0.27f, h * 0.312f, w * 0.055f, Color.White, true, Paint.Align.CENTER)
    drawChartText(if (hideAnswers) "SIGN A · ?" else "HOLD SHORT (STOP!)", w * 0.27f, h * 0.42f, w * 0.027f, p.danger, true, Paint.Align.CENTER)

    // Black Location Sign
    drawRoundRect(Color(0xFF0F172A), Offset(w * 0.54f, h * 0.22f), Size(w * 0.38f, h * 0.16f), CornerRadius(12f, 12f))
    drawRoundRect(Color(0xFFFACC15), Offset(w * 0.555f, h * 0.235f), Size(w * 0.35f, h * 0.13f), CornerRadius(8f, 8f), style = Stroke(3f))
    drawChartText("A", w * 0.73f, h * 0.32f, w * 0.075f, Color(0xFFFACC15), true, Paint.Align.CENTER)
    drawChartText(if (hideAnswers) "SIGN B · ?" else "LOCATION (YOU ARE ON A)", w * 0.73f, h * 0.42f, w * 0.023f, p.ink, true, Paint.Align.CENTER)

    // Hold-short painted lines
    val lineY = h * 0.51f
    drawLine(Color(0xFFEAB308), Offset(w * 0.12f, lineY), Offset(w * 0.88f, lineY), strokeWidth = 6f)
    drawLine(Color(0xFFEAB308), Offset(w * 0.12f, lineY + 11f), Offset(w * 0.88f, lineY + 11f), strokeWidth = 6f)
    drawLine(Color(0xFFEAB308), Offset(w * 0.12f, lineY + 24f), Offset(w * 0.88f, lineY + 24f), strokeWidth = 6f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(20f, 14f)))
    drawLine(Color(0xFFEAB308), Offset(w * 0.12f, lineY + 35f), Offset(w * 0.88f, lineY + 35f), strokeWidth = 6f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(20f, 14f)))
    drawChartText(if (hideAnswers) "HOLD-SHORT LINES · MEANING HIDDEN" else "SOLID SIDE = HOLD  ·  DASHED = EXIT", w * 0.5f, h * 0.60f, w * 0.025f, p.muted, true, Paint.Align.CENTER)

    // 4-Light PAPI
    drawRoundRect(p.headerBg, Offset(w * 0.12f, h * 0.66f), Size(w * 0.76f, h * 0.18f), CornerRadius(14f, 14f))
    drawChartText(if (hideAnswers) "4-LIGHT PAPI (INDICATION HIDDEN)" else "4-LIGHT PAPI · ON GLIDEPATH (2W / 2R)", w * 0.5f, h * 0.705f, w * 0.026f, p.ink, true, Paint.Align.CENTER)
    val lights = listOf(Color.White, Color.White, Color(0xFFEF4444), Color(0xFFEF4444))
    lights.forEachIndexed { idx, col ->
        val cx = w * (0.28f + idx * 0.146f)
        val cy = h * 0.765f
        drawCircle(col, w * 0.044f, Offset(cx, cy))
        drawCircle(p.ink.copy(alpha = 0.4f), w * 0.044f, Offset(cx, cy), style = Stroke(2.5f))
    }

    drawRoundRect(p.headerBg, Offset(w * 0.06f, h * 0.86f), Size(w * 0.88f, h * 0.10f), CornerRadius(12f, 12f))
    val signFooter = if (hideAnswers) "T/F QUIZ MODE · CAPTIONS HIDDEN" else "Yellow/Black = Direction Arrow  ·  White Arrows = Displaced Threshold"
    drawChartText(signFooter, w * 0.5f, h * 0.917f, w * 0.024f, p.ink, true, Paint.Align.CENTER)
}

internal fun DrawScope.drawLightGunChart(p: PlatePalette, hideAnswers: Boolean = false) {
    val w = size.width
    val h = size.height

    drawChartText("ON GROUND", w * 0.28f, h * 0.20f, w * 0.032f, p.navBlue, true, Paint.Align.CENTER)
    drawChartText("IN FLIGHT", w * 0.72f, h * 0.20f, w * 0.032f, p.navBlue, true, Paint.Align.CENTER)
    drawLine(p.grid, Offset(w * 0.50f, h * 0.16f), Offset(w * 0.50f, h * 0.78f), strokeWidth = 2f)

    val rows = listOf(
        Triple(Color(0xFF10B981), "SG: Cleared Takeoff" to "SG: Steady", "SG: Cleared to Land" to "SG: Steady"),
        Triple(Color(0xFF34D399), "FG: Cleared Taxi" to "FG: Flash", "FG: Return to Land" to "FG: Flash"),
        Triple(Color(0xFFEF4444), "SR: STOP!" to "SR: Steady", "SR: Give Way / Circle" to "SR: Steady"),
        Triple(Color(0xFFFB7185), "FR: Clear Runway" to "FR: Flash", "FR: Unsafe — No Land" to "FR: Flash"),
        Triple(Color(0xFFE2E8F0), "FW: Return to Start" to "FW: Flash", "— (Ground Only) —" to "FW: Flash"),
        Triple(Color(0xFFF59E0B), "R/G: Extreme Caution" to "R/G: Alt.", "R/G: Extreme Caution" to "R/G: Alt."),
    )

    val dashEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f))
    rows.forEachIndexed { idx, (dotColor, gndPair, airPair) ->
        val ry = h * (0.28f + idx * 0.082f)
        drawCircle(dotColor, w * 0.024f, Offset(w * 0.095f, ry - w * 0.008f))
        drawCircle(p.ink.copy(alpha = 0.45f), w * 0.024f, Offset(w * 0.095f, ry - w * 0.008f), style = Stroke(2f))
        if (hideAnswers) {
            drawChartText(gndPair.second, w * 0.14f, ry, w * 0.023f, p.muted, true)
            drawRoundRect(
                color = p.headerBg.copy(alpha = 0.8f),
                topLeft = Offset(w * 0.30f, ry - h * 0.027f),
                size = Size(w * 0.165f, h * 0.036f),
                cornerRadius = CornerRadius(8f, 8f),
            )
            drawRoundRect(
                color = p.grid,
                topLeft = Offset(w * 0.30f, ry - h * 0.027f),
                size = Size(w * 0.165f, h * 0.036f),
                cornerRadius = CornerRadius(8f, 8f),
                style = Stroke(1.5f, pathEffect = dashEffect),
            )
            drawChartText("?", w * 0.3825f, ry - h * 0.001f, w * 0.028f, p.muted, true, Paint.Align.CENTER)

            drawChartText(airPair.second, w * 0.53f, ry, w * 0.023f, p.muted, true)
            drawRoundRect(
                color = p.headerBg.copy(alpha = 0.8f),
                topLeft = Offset(w * 0.695f, ry - h * 0.027f),
                size = Size(w * 0.21f, h * 0.036f),
                cornerRadius = CornerRadius(8f, 8f),
            )
            drawRoundRect(
                color = p.grid,
                topLeft = Offset(w * 0.695f, ry - h * 0.027f),
                size = Size(w * 0.21f, h * 0.036f),
                cornerRadius = CornerRadius(8f, 8f),
                style = Stroke(1.5f, pathEffect = dashEffect),
            )
            drawChartText("?", w * 0.80f, ry - h * 0.001f, w * 0.028f, p.muted, true, Paint.Align.CENTER)
        } else {
            drawChartText(gndPair.first, w * 0.14f, ry, w * 0.026f, p.ink, true)
            drawChartText(airPair.first, w * 0.53f, ry, w * 0.026f, p.ink, true)
        }
        drawLine(p.grid.copy(alpha = 0.5f), Offset(w * 0.06f, ry + h * 0.026f), Offset(w * 0.94f, ry + h * 0.026f), strokeWidth = 1.5f)
    }

    drawRoundRect(p.headerBg, Offset(w * 0.06f, h * 0.82f), Size(w * 0.88f, h * 0.13f), CornerRadius(12f, 12f))
    if (hideAnswers) {
        drawChartText("T/F QUIZ MODE · ANSWERS HIDDEN", w * 0.5f, h * 0.868f, w * 0.029f, p.warn, true, Paint.Align.CENTER)
        drawChartText("Finish the quiz or switch to Explore to reveal all meanings.", w * 0.5f, h * 0.912f, w * 0.023f, p.muted, false, Paint.Align.CENTER)
    } else {
        drawChartText("SQUAWK 7600 · LOST COMMS", w * 0.5f, h * 0.868f, w * 0.03f, p.warn, true, Paint.Align.CENTER)
        drawChartText("Day: Rock Wings (Air) / Move Surfaces (Gnd)  ·  Night: Flash Lights", w * 0.5f, h * 0.912f, w * 0.023f, p.muted, false, Paint.Align.CENTER)
    }
}

internal fun DrawScope.drawCruiseAltitudeChart(p: PlatePalette, hideAnswers: Boolean = false) {
    val w = size.width
    val h = size.height
    val cx = w * 0.5f
    val cy = h * 0.41f
    val r = w * 0.30f

    // West semicircle (EVEN + 500)
    drawArc(
        color = p.magenta.copy(alpha = 0.18f),
        startAngle = 90f,
        sweepAngle = 180f,
        useCenter = true,
        topLeft = Offset(cx - r, cy - r),
        size = Size(r * 2f, r * 2f),
    )
    // East semicircle (ODD + 500)
    drawArc(
        color = p.navBlue.copy(alpha = 0.22f),
        startAngle = -90f,
        sweepAngle = 180f,
        useCenter = true,
        topLeft = Offset(cx - r, cy - r),
        size = Size(r * 2f, r * 2f),
    )
    drawCircle(p.ink.copy(alpha = 0.5f), r, Offset(cx, cy), style = Stroke(3f))
    drawLine(p.ink, Offset(cx, cy - r - 12f), Offset(cx, cy + r + 12f), strokeWidth = 3f)

    drawChartText("360° / 000°", cx, cy - r - 20f, w * 0.027f, p.ink, true, Paint.Align.CENTER)
    drawChartText("180°", cx, cy + r + 32f, w * 0.027f, p.ink, true, Paint.Align.CENTER)

    if (hideAnswers) {
        drawChartText("WEST (180°–359°)", cx - r * 0.52f, cy - 12f, w * 0.022f, p.magenta, true, Paint.Align.CENTER)
        drawChartText("? , 500", cx - r * 0.52f, cy + 26f, w * 0.032f, p.muted, true, Paint.Align.CENTER)

        drawChartText("EAST (000°–179°)", cx + r * 0.52f, cy - 12f, w * 0.022f, p.navBlue, true, Paint.Align.CENTER)
        drawChartText("? , 500", cx + r * 0.52f, cy + 26f, w * 0.032f, p.muted, true, Paint.Align.CENTER)
    } else {
        drawChartText("WEST · EVEN+500", cx - r * 0.52f, cy - 16f, w * 0.024f, p.magenta, true, Paint.Align.CENTER)
        drawChartText("4,500 / 6,500", cx - r * 0.52f, cy + 16f, w * 0.026f, p.ink, true, Paint.Align.CENTER)
        drawChartText("8,500 / 10,500", cx - r * 0.52f, cy + 46f, w * 0.024f, p.muted, false, Paint.Align.CENTER)

        drawChartText("EAST · ODD+500", cx + r * 0.52f, cy - 16f, w * 0.024f, p.navBlue, true, Paint.Align.CENTER)
        drawChartText("3,500 / 5,500", cx + r * 0.52f, cy + 16f, w * 0.026f, p.ink, true, Paint.Align.CENTER)
        drawChartText("7,500 / 9,500", cx + r * 0.52f, cy + 46f, w * 0.024f, p.muted, false, Paint.Align.CENTER)
    }

    // Oxygen bands
    drawRoundRect(p.headerBg, Offset(w * 0.06f, h * 0.70f), Size(w * 0.88f, h * 0.24f), CornerRadius(14f, 14f))
    drawRoundRect(p.accent, Offset(w * 0.06f, h * 0.70f), Size(w * 0.88f, h * 0.24f), CornerRadius(14f, 14f), style = Stroke(2.5f))
    if (hideAnswers) {
        drawChartText("14 CFR §91.211 SUPPLEMENTAL OXYGEN", w * 0.5f, h * 0.755f, w * 0.028f, p.accent, true, Paint.Align.CENTER)
        drawChartText("O₂ THRESHOLDS HIDDEN DURING T/F", w * 0.5f, h * 0.82f, w * 0.027f, p.warn, true, Paint.Align.CENTER)
        drawChartText("Finish quiz or switch to Explore to reveal all values.", w * 0.5f, h * 0.88f, w * 0.023f, p.muted, false, Paint.Align.CENTER)
    } else {
        drawChartText("14 CFR §91.211 SUPPLEMENTAL OXYGEN", w * 0.5f, h * 0.745f, w * 0.029f, p.accent, true, Paint.Align.CENTER)
        drawChartText("> 15,000' MSL: Provided to ALL Occupants", w * 0.5f, h * 0.795f, w * 0.027f, p.danger, true, Paint.Align.CENTER)
        drawChartText("> 14,000' MSL: Required Crew ALL TIMES", w * 0.5f, h * 0.842f, w * 0.027f, p.warn, true, Paint.Align.CENTER)
        drawChartText("12,500'–14,000': Crew if > 30 Minutes", w * 0.5f, h * 0.889f, w * 0.027f, p.ink, true, Paint.Align.CENTER)
    }
}
