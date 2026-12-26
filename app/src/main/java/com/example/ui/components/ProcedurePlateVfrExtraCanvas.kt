package com.example.ui.components

import android.graphics.Paint
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

internal fun DrawScope.drawRightOfWayChart(p: PlatePalette, hideAnswers: Boolean = false) {
    val w = size.width
    val h = size.height

    val tiers = listOf(
        Triple("1", "DISTRESS", "Any aircraft in emergency — always #1") to p.danger,
        Triple("2", "BALLOON", "Free balloon — least maneuverable") to p.warn,
        Triple("3", "GLIDER", "Yields to balloon; wins over powered") to p.accent,
        Triple("4", "TOWING", "Towing / refueling other aircraft") to p.magenta,
        Triple("5", "AIRSHIP", "Yields to towing, glider & balloon") to p.navBlue,
        Triple("6", "POWERED", "Airplanes & helicopters (yield to all above)") to p.muted,
    )

    tiers.forEachIndexed { idx, (triple, col) ->
        val (rank, label, desc) = triple
        val y = h * (0.16f + idx * 0.088f)
        drawRoundRect(
            color = col.copy(alpha = 0.14f),
            topLeft = Offset(w * 0.06f, y),
            size = Size(w * 0.88f, h * 0.072f),
            cornerRadius = CornerRadius(12f, 12f),
        )
        drawRoundRect(
            color = col.copy(alpha = 0.7f),
            topLeft = Offset(w * 0.06f, y),
            size = Size(w * 0.88f, h * 0.072f),
            cornerRadius = CornerRadius(12f, 12f),
            style = Stroke(2f),
        )
        drawCircle(col, w * 0.03f, Offset(w * 0.13f, y + h * 0.036f))
        drawChartText(if (hideAnswers) "?" else rank, w * 0.13f, y + h * 0.044f, w * 0.03f, Color.White, true, Paint.Align.CENTER)
        if (hideAnswers) {
            drawChartText("TIER $rank · HIDDEN IN T/F", w * 0.21f, y + h * 0.043f, w * 0.026f, p.muted, true)
        } else {
            drawChartText(label, w * 0.21f, y + h * 0.031f, w * 0.028f, col, true)
            drawChartText(desc, w * 0.21f, y + h * 0.058f, w * 0.022f, p.ink, false)
        }
    }

    // Converging / Head-on / Overtaking strip
    val by = h * 0.71f
    val boxW = w * 0.27f
    val items = listOf(
        Triple("CONVERGING", "Yield to RIGHT", p.navBlue),
        Triple("HEAD-ON", "Both alter RIGHT", p.warn),
        Triple("OVERTAKING", "Pass on RIGHT", p.accent),
    )
    items.forEachIndexed { idx, (title, rule, col) ->
        val x = w * (0.06f + idx * 0.305f)
        drawRoundRect(p.headerBg, Offset(x, by), Size(boxW, h * 0.13f), CornerRadius(12f, 12f))
        drawRoundRect(col, Offset(x, by), Size(boxW, h * 0.13f), CornerRadius(12f, 12f), style = Stroke(2f))
        drawChartText(title, x + boxW / 2f, by + h * 0.045f, w * 0.021f, col, true, Paint.Align.CENTER)
        drawChartText(if (hideAnswers) "???" else rule, x + boxW / 2f, by + h * 0.09f, w * 0.022f, p.ink, true, Paint.Align.CENTER)
    }

    drawRoundRect(p.headerBg, Offset(w * 0.06f, h * 0.87f), Size(w * 0.88f, h * 0.09f), CornerRadius(12f, 12f))
    val footer = if (hideAnswers) "T/F QUIZ MODE · ANSWERS HIDDEN" else "LANDING: Lower aircraft wins — never cut in front!"
    drawChartText(footer, w * 0.5f, h * 0.923f, w * 0.025f, p.danger, true, Paint.Align.CENTER)
}

internal fun DrawScope.drawSpecialUseChart(p: PlatePalette, hideAnswers: Boolean = false) {
    val w = size.width
    val h = size.height

    val boxes = listOf(
        Triple("PROHIBITED (P)", "Blue hash ticks", "No unauthorized flight") to p.navBlue,
        Triple("RESTRICTED (R)", "Blue hash ticks", "Hazardous ops — ATC perm if hot") to p.navBlue,
        Triple("WARNING (W)", "Blue hash ticks", "Offshore (>3 NM) hazard") to p.accent,
        Triple("MOA", "Magenta hash ticks", "VFR legal — watch for jets!") to p.magenta,
        Triple("ALERT AREA (A)", "Magenta hash ticks", "High student / training volume") to p.magenta,
        Triple("NSA / TFR", "NSA: Dashed magenta line", "TFRs: NOTAM/EFB only (not charted)") to p.danger,
    )

    boxes.forEachIndexed { idx, (info, col) ->
        val (title, styleHint, rule) = info
        val colIdx = idx % 2
        val rowIdx = idx / 2
        val x = w * (0.06f + colIdx * 0.46f)
        val y = h * (0.16f + rowIdx * 0.22f)
        val bw = w * 0.42f
        val bh = h * 0.19f
        drawRoundRect(col.copy(alpha = 0.12f), Offset(x, y), Size(bw, bh), CornerRadius(14f, 14f))
        drawRoundRect(col, Offset(x, y), Size(bw, bh), CornerRadius(14f, 14f), style = Stroke(2.5f))
        // Hash marks across top border to mimic sectional SUA shading
        for (i in 1..6) {
            val hx = x + bw * (i / 7f)
            drawLine(col.copy(alpha = 0.65f), Offset(hx, y), Offset(hx - 8f, y + 14f), strokeWidth = 2.5f)
        }
        drawChartText(title, x + bw / 2f, y + h * 0.065f, w * 0.025f, col, true, Paint.Align.CENTER)
        drawChartText(if (hideAnswers) "Style: ?" else styleHint, x + bw / 2f, y + h * 0.11f, w * 0.021f, p.muted, false, Paint.Align.CENTER)
        drawChartText(if (hideAnswers) "Rule hidden in T/F" else rule, x + bw / 2f, y + h * 0.155f, w * 0.020f, p.ink, true, Paint.Align.CENTER)
    }

    drawRoundRect(p.headerBg, Offset(w * 0.06f, h * 0.84f), Size(w * 0.88f, h * 0.12f), CornerRadius(12f, 12f))
    drawRoundRect(p.warn, Offset(w * 0.06f, h * 0.84f), Size(w * 0.88f, h * 0.12f), CornerRadius(12f, 12f), style = Stroke(2f))
    drawChartText("CONTROLLED FIRING AREA (CFA)", w * 0.5f, h * 0.885f, w * 0.027f, p.warn, true, Paint.Align.CENTER)
    val cfaSub = if (hideAnswers) "Depiction & rule hidden during T/F" else "NOT depicted on sectionals · Spotter halts firing for aircraft"
    drawChartText(cfaSub, w * 0.5f, h * 0.925f, w * 0.023f, p.ink, false, Paint.Align.CENTER)
}

internal fun DrawScope.drawWxMinimumsChart(p: PlatePalette, hideAnswers: Boolean = false) {
    val w = size.width
    val h = size.height

    val colsX = listOf(w * 0.06f, w * 0.34f, w * 0.54f, w * 0.94f)
    // Header row
    drawRoundRect(p.headerBg, Offset(colsX[0], h * 0.16f), Size(w * 0.88f, h * 0.065f), CornerRadius(10f, 10f))
    drawChartText("AIRSPACE", w * 0.20f, h * 0.202f, w * 0.024f, p.navBlue, true, Paint.Align.CENTER)
    drawChartText("VIS", w * 0.44f, h * 0.202f, w * 0.024f, p.navBlue, true, Paint.Align.CENTER)
    drawChartText("CLOUD CLEARANCE", w * 0.74f, h * 0.202f, w * 0.024f, p.navBlue, true, Paint.Align.CENTER)

    val rows = listOf(
        Triple("Class A", "N/A", "IFR Only (No VFR)") to p.danger,
        Triple("Class B", "3 SM", "Clear of Clouds") to p.navBlue,
        Triple("Class C", "3 SM", "500↓ 1,000↑ 2,000↔") to p.magenta,
        Triple("Class D", "3 SM", "500↓ 1,000↑ 2,000↔") to p.navBlue,
        Triple("E < 10,000'", "3 SM", "500↓ 1,000↑ 2,000↔") to p.magenta,
        Triple("E ≥ 10,000'", "5 SM", "1,000↓ 1,000↑ 1 SM↔") to p.magenta,
        Triple("G Day ≤ 1.2k", "1 SM", "Clear of Clouds") to p.accent,
        Triple("G Ngt ≤ 1.2k", "3 SM", "500↓ 1,000↑ 2,000↔") to p.warn,
    )

    val dashEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f))
    rows.forEachIndexed { idx, (triple, col) ->
        val (cls, vis, cld) = triple
        val ry = h * (0.245f + idx * 0.072f)
        drawLine(p.grid.copy(alpha = 0.6f), Offset(w * 0.06f, ry + h * 0.056f), Offset(w * 0.94f, ry + h * 0.056f), strokeWidth = 1.5f)
        drawChartText(cls, w * 0.08f, ry + h * 0.036f, w * 0.025f, col, true)
        if (hideAnswers) {
            drawRoundRect(p.headerBg, Offset(w * 0.36f, ry + h * 0.008f), Size(w * 0.16f, h * 0.038f), CornerRadius(6f, 6f))
            drawRoundRect(p.grid, Offset(w * 0.36f, ry + h * 0.008f), Size(w * 0.16f, h * 0.038f), CornerRadius(6f, 6f), style = Stroke(1.5f, pathEffect = dashEffect))
            drawChartText("?", w * 0.44f, ry + h * 0.034f, w * 0.026f, p.muted, true, Paint.Align.CENTER)

            drawRoundRect(p.headerBg, Offset(w * 0.56f, ry + h * 0.008f), Size(w * 0.36f, h * 0.038f), CornerRadius(6f, 6f))
            drawRoundRect(p.grid, Offset(w * 0.56f, ry + h * 0.008f), Size(w * 0.36f, h * 0.038f), CornerRadius(6f, 6f), style = Stroke(1.5f, pathEffect = dashEffect))
            drawChartText("?", w * 0.74f, ry + h * 0.034f, w * 0.026f, p.muted, true, Paint.Align.CENTER)
        } else {
            drawChartText(vis, w * 0.44f, ry + h * 0.036f, w * 0.025f, p.ink, true, Paint.Align.CENTER)
            drawChartText(cld, w * 0.74f, ry + h * 0.036f, w * 0.023f, p.ink, false, Paint.Align.CENTER)
        }
    }

    drawRoundRect(p.headerBg, Offset(w * 0.06f, h * 0.84f), Size(w * 0.88f, h * 0.12f), CornerRadius(12f, 12f))
    drawRoundRect(p.accent, Offset(w * 0.06f, h * 0.84f), Size(w * 0.88f, h * 0.12f), CornerRadius(12f, 12f), style = Stroke(2f))
    drawChartText("14 CFR §91.155 & §91.157 SVFR", w * 0.5f, h * 0.885f, w * 0.027f, p.accent, true, Paint.Align.CENTER)
    val wxSub = if (hideAnswers) "T/F QUIZ MODE · VALUES HIDDEN" else "Day SVFR: 1 SM CoC w/ ATC · Night SVFR: Instrument Rating Req"
    drawChartText(wxSub, w * 0.5f, h * 0.925f, w * 0.023f, p.ink, false, Paint.Align.CENTER)
}

internal fun DrawScope.drawRunwayMarkingsChart(p: PlatePalette, hideAnswers: Boolean = false) {
    val w = size.width
    val h = size.height

    // Runway pavement drawing
    val rx = w * 0.18f
    val rw = w * 0.64f
    val ry = h * 0.17f
    val rh = h * 0.36f
    drawRoundRect(Color(0xFF1E293B), Offset(rx, ry), Size(rw, rh), CornerRadius(12f, 12f))

    // Blast pad yellow chevrons at top
    drawRect(Color(0xFFFACC15).copy(alpha = 0.25f), Offset(rx, ry), Size(rw, h * 0.075f))
    for (i in 0..3) {
        val cy = ry + h * (0.015f + i * 0.018f)
        drawLine(Color(0xFFFACC15), Offset(rx + rw * 0.1f, cy + 16f), Offset(w * 0.5f, cy), strokeWidth = 4f)
        drawLine(Color(0xFFFACC15), Offset(w * 0.5f, cy), Offset(rx + rw * 0.9f, cy + 16f), strokeWidth = 4f)
    }
    drawChartText(if (hideAnswers) "MARKING A: ?" else "YELLOW CHEVRONS = BLAST PAD", w * 0.5f, ry - 10f, w * 0.023f, p.warn, true, Paint.Align.CENTER)

    // Threshold bars + 27 + Aiming point blocks
    val ty = ry + h * 0.09f
    for (i in 0..5) {
        val bx = rx + rw * (0.12f + i * 0.13f)
        drawRect(Color.White, Offset(bx, ty), Size(rw * 0.08f, h * 0.045f))
    }
    drawChartText("27", w * 0.5f, ty + h * 0.105f, w * 0.075f, Color.White, true, Paint.Align.CENTER)
    drawRect(Color.White, Offset(rx + rw * 0.18f, ty + h * 0.13f), Size(rw * 0.18f, h * 0.06f))
    drawRect(Color.White, Offset(rx + rw * 0.64f, ty + h * 0.13f), Size(rw * 0.18f, h * 0.06f))

    // Edge lights: blue taxiway vs white/amber runway
    val ly = h * 0.58f
    drawRoundRect(p.headerBg, Offset(w * 0.06f, ly), Size(w * 0.88f, h * 0.22f), CornerRadius(14f, 14f))
    drawChartText("AIRPORT NIGHT LIGHTING & BEACONS", w * 0.5f, ly + h * 0.04f, w * 0.026f, p.navBlue, true, Paint.Align.CENTER)

    val beacons = listOf(
        Triple(Color(0xFF10B981), "W+G", if (hideAnswers) "Beacon A" else "Civil Land"),
        Triple(Color(0xFF38BDF8), "W+W+G", if (hideAnswers) "Beacon B" else "Military"),
        Triple(Color(0xFFFACC15), "W+Y", if (hideAnswers) "Beacon C" else "Water"),
        Triple(Color(0xFFA855F7), "W+G+Y", if (hideAnswers) "Beacon D" else "Heliport"),
    )
    beacons.forEachIndexed { idx, (col, code, lbl) ->
        val cx = w * (0.17f + idx * 0.22f)
        drawCircle(col, w * 0.026f, Offset(cx, ly + h * 0.095f))
        drawChartText(code, cx, ly + h * 0.148f, w * 0.0205f, p.ink, true, Paint.Align.CENTER)
        drawChartText(lbl, cx, ly + h * 0.183f, w * 0.0195f, p.muted, false, Paint.Align.CENTER)
    }

    drawRoundRect(p.headerBg, Offset(w * 0.06f, h * 0.84f), Size(w * 0.88f, h * 0.12f), CornerRadius(12f, 12f))
    val bSub1 = if (hideAnswers) "EDGE LIGHTS & PCL HIDDEN IN T/F" else "Taxiway = BLUE · Runway = WHITE (Amber last 2,000')"
    val bSub2 = if (hideAnswers) "Finish quiz or switch to Explore to reveal." else "Pilot-Controlled Lighting: 3 Low · 5 Med · 7 High (5 sec)"
    drawChartText(bSub1, w * 0.5f, h * 0.885f, w * 0.024f, p.ink, true, Paint.Align.CENTER)
    drawChartText(bSub2, w * 0.5f, h * 0.925f, w * 0.022f, p.muted, false, Paint.Align.CENTER)
}
