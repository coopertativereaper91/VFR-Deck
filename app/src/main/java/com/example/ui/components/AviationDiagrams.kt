package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Radar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.seed.DiagramType
import com.example.ui.theme.CautionAmber
import com.example.ui.theme.GlideslopeCoral
import com.example.ui.theme.IfrEmerald
import com.example.ui.theme.IfrTheme
import com.example.ui.theme.PfdCyan
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun AviationDiagramCard(
    diagramType: String,
    modifier: Modifier = Modifier,
) {
    if (diagramType.isBlank()) return

    val ext = IfrTheme.colors
    val label = when (diagramType) {
        DiagramType.HOLDING_ENTRY -> "TRAFFIC PATTERN · 45° MIDFIELD ENTRY"
        DiagramType.VOR_CDI -> "VOR CDI · OBS 360° · FROM · 2 DOTS LEFT"
        DiagramType.ILS_GLIDESLOPE -> "AIRSPACE CLASSES & VFR MINS · §91.155"
        DiagramType.PITOT_STATIC -> "PITOT-STATIC SYSTEM SCHEMATIC"
        DiagramType.COMPASS_ERRORS -> "MAGNETIC COMPASS · ANDS / UNOS"
        DiagramType.CRUISE_ALTITUDES -> "VFR CRUISE ALTITUDES · §91.159 (+500')"
        else -> return
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(ext.diagramCanvas)
            .border(1.dp, ext.diagramGrid, RoundedCornerShape(16.dp))
            .padding(12.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Icon(
                imageVector = Icons.Rounded.Radar,
                contentDescription = null,
                tint = PfdCyan,
                modifier = Modifier.size(14.dp),
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                color = PfdCyan,
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(172.dp),
        ) {
            when (diagramType) {
                DiagramType.HOLDING_ENTRY -> HoldingEntryDiagram()
                DiagramType.VOR_CDI -> VorCdiDiagram()
                DiagramType.ILS_GLIDESLOPE -> IlsGlideslopeDiagram()
                DiagramType.PITOT_STATIC -> PitotStaticDiagram()
                DiagramType.COMPASS_ERRORS -> CompassErrorsDiagram()
                DiagramType.CRUISE_ALTITUDES -> CruiseAltitudeDiagram()
            }
        }
    }
}

private fun android.graphics.Paint.configureLabel(
    colorInt: Int,
    sizePx: Float,
    align: android.graphics.Paint.Align = android.graphics.Paint.Align.CENTER,
) {
    color = colorInt
    textSize = sizePx
    textAlign = align
    isAntiAlias = true
    isFakeBoldText = true
}

@Composable
private fun HoldingEntryDiagram() {
    val textCol = android.graphics.Color.parseColor("#EAF1FB")
    val cyanInt = android.graphics.Color.parseColor("#38BDF8")
    val amberInt = android.graphics.Color.parseColor("#F59E0B")
    val greenInt = android.graphics.Color.parseColor("#10B981")

    Canvas(modifier = Modifier.fillMaxWidth().height(172.dp)) {
        val w = size.width
        val h = size.height
        val left = w * 0.10f
        val right = w * 0.64f
        val rwyY = h * 0.30f
        val dwY = h * 0.70f

        // Pattern box (Left Traffic RWY 27: counter-clockwise)
        drawRoundRect(
            color = PfdCyan,
            topLeft = Offset(left, rwyY),
            size = Size(right - left, dwY - rwyY),
            cornerRadius = CornerRadius(14f, 14f),
            style = Stroke(width = 4f),
        )
        // Runway strip
        drawRect(Color.White.copy(alpha = 0.85f), Offset(w * 0.22f, rwyY - 9f), Size(w * 0.30f, 18f))
        // 45° entry line from lower-left joining Eastbound downwind
        drawLine(
            color = IfrEmerald,
            start = Offset(w * 0.20f, h * 0.90f),
            end = Offset(w * 0.37f, dwY),
            strokeWidth = 5f,
        )
        drawCircle(IfrEmerald, 6f, Offset(w * 0.37f, dwY))

        val p = android.graphics.Paint()
        p.configureLabel(greenInt, 21f, android.graphics.Paint.Align.LEFT)
        drawContext.canvas.nativeCanvas.drawText("45° ENTRY", w * 0.24f, h * 0.94f, p)
        p.configureLabel(cyanInt, 22f, android.graphics.Paint.Align.CENTER)
        drawContext.canvas.nativeCanvas.drawText("DOWNWIND →", (left + right) / 2f, dwY - 12f, p)
        p.configureLabel(amberInt, 20f, android.graphics.Paint.Align.LEFT)
        drawContext.canvas.nativeCanvas.drawText("LEFT TRAFFIC", w * 0.69f, h * 0.45f, p)
        p.configureLabel(textCol, 19f, android.graphics.Paint.Align.LEFT)
        drawContext.canvas.nativeCanvas.drawText("TPA 1,000' AGL", w * 0.69f, h * 0.61f, p)
        p.configureLabel(textCol, 20f, android.graphics.Paint.Align.CENTER)
        drawContext.canvas.nativeCanvas.drawText("← RWY 27", w * 0.37f, rwyY - 18f, p)
    }
}

@Composable
private fun VorCdiDiagram() {
    val grid = IfrTheme.colors.diagramGrid
    val whiteInt = android.graphics.Color.parseColor("#EAF1FB")
    val cyanInt = android.graphics.Color.parseColor("#38BDF8")
    val amberInt = android.graphics.Color.parseColor("#F59E0B")

    Canvas(modifier = Modifier.fillMaxWidth().height(172.dp)) {
        val cx = size.width * 0.34f
        val cy = size.height * 0.5f
        val r = minOf(size.width * 0.28f, size.height * 0.44f)

        // Outer compass bezel
        drawCircle(color = Color(0xFF142238), radius = r, center = Offset(cx, cy))
        drawCircle(color = grid, radius = r, center = Offset(cx, cy), style = Stroke(width = 4f))

        // Tick marks every 30°
        for (deg in 0 until 360 step 30) {
            val rad = (deg - 90) * PI / 180.0
            val inner = if (deg % 90 == 0) r * 0.80f else r * 0.87f
            drawLine(
                color = if (deg == 0) PfdCyan else grid,
                start = Offset(cx + (inner * cos(rad)).toFloat(), cy + (inner * sin(rad)).toFloat()),
                end = Offset(cx + (r * 0.96f * cos(rad)).toFloat(), cy + (r * 0.96f * sin(rad)).toFloat()),
                strokeWidth = if (deg % 90 == 0) 4f else 2f,
            )
        }

        // 5-dot CDI scale (2° per dot, ±10° full scale)
        val dotSpacing = r * 0.145f
        for (i in -5..5) {
            if (i == 0) {
                drawCircle(color = Color.White, radius = 9f, center = Offset(cx, cy), style = Stroke(3f))
            } else {
                drawCircle(color = Color(0xFF94A3B8), radius = 3.5f, center = Offset(cx + i * dotSpacing, cy))
            }
        }

        // CDI Needle deflected 2 dots LEFT (4° off course)
        val needleX = cx - dotSpacing * 2f
        drawLine(
            color = CautionAmber,
            start = Offset(needleX, cy - r * 0.58f),
            end = Offset(needleX, cy + r * 0.58f),
            strokeWidth = 6f,
            cap = StrokeCap.Round,
        )

        // FROM flag triangle pointing DOWN
        val fromPath = Path().apply {
            moveTo(cx + r * 0.28f - 10f, cy + r * 0.14f)
            lineTo(cx + r * 0.28f + 10f, cy + r * 0.14f)
            lineTo(cx + r * 0.28f, cy + r * 0.30f)
            close()
        }
        drawPath(fromPath, color = PfdCyan)

        val paint = android.graphics.Paint()
        paint.configureLabel(cyanInt, 26f, android.graphics.Paint.Align.CENTER)
        drawContext.canvas.nativeCanvas.drawText("360°", cx, cy - r - 6f + 26f, paint)
        paint.configureLabel(cyanInt, 20f, android.graphics.Paint.Align.CENTER)
        drawContext.canvas.nativeCanvas.drawText("FROM", cx + r * 0.28f, cy + r * 0.44f, paint)

        // Explanatory text on right
        val rx = size.width * 0.62f
        paint.configureLabel(whiteInt, 26f, android.graphics.Paint.Align.LEFT)
        drawContext.canvas.nativeCanvas.drawText("OBS = 360° (N)", rx, size.height * 0.28f, paint)
        paint.configureLabel(amberInt, 25f, android.graphics.Paint.Align.LEFT)
        drawContext.canvas.nativeCanvas.drawText("Needle: 2 dots LEFT", rx, size.height * 0.46f, paint)
        paint.configureLabel(whiteInt, 23f, android.graphics.Paint.Align.LEFT)
        drawContext.canvas.nativeCanvas.drawText("• 2° / dot = 4° off course", rx, size.height * 0.63f, paint)
        paint.configureLabel(cyanInt, 23f, android.graphics.Paint.Align.LEFT)
        drawContext.canvas.nativeCanvas.drawText("• Full scale: ±10° VOR", rx, size.height * 0.78f, paint)
    }
}

@Composable
private fun IlsGlideslopeDiagram() {
    val whiteInt = android.graphics.Color.parseColor("#EAF1FB")
    val cyanInt = android.graphics.Color.parseColor("#38BDF8")
    val greenInt = android.graphics.Color.parseColor("#10B981")
    val coralInt = android.graphics.Color.parseColor("#FB7185")

    Canvas(modifier = Modifier.fillMaxWidth().height(172.dp)) {
        val w = size.width
        val h = size.height
        val p = android.graphics.Paint()

        // Class A bar
        drawRoundRect(Color(0xFFFB7185).copy(alpha = 0.25f), Offset(w * 0.04f, h * 0.08f), Size(w * 0.92f, h * 0.19f), CornerRadius(8f, 8f))
        p.configureLabel(coralInt, 22f, android.graphics.Paint.Align.CENTER)
        drawContext.canvas.nativeCanvas.drawText("CLASS A · 18,000' MSL – FL600 (IFR ONLY)", w * 0.50f, h * 0.21f, p)

        // Class B cake
        drawRect(PfdCyan.copy(alpha = 0.28f), Offset(w * 0.26f, h * 0.32f), Size(w * 0.48f, h * 0.17f))
        drawRect(PfdCyan.copy(alpha = 0.38f), Offset(w * 0.36f, h * 0.49f), Size(w * 0.28f, h * 0.18f))
        p.configureLabel(cyanInt, 21f, android.graphics.Paint.Align.CENTER)
        drawContext.canvas.nativeCanvas.drawText("CLASS B · 3 SM CoC", w * 0.50f, h * 0.43f, p)
        p.configureLabel(whiteInt, 19f, android.graphics.Paint.Align.CENTER)
        drawContext.canvas.nativeCanvas.drawText("Clearance Req", w * 0.50f, h * 0.61f, p)

        // Side labels
        p.configureLabel(greenInt, 19f, android.graphics.Paint.Align.LEFT)
        drawContext.canvas.nativeCanvas.drawText("E <10k: 3-152s", w * 0.04f, h * 0.52f, p)
        p.configureLabel(whiteInt, 18f, android.graphics.Paint.Align.LEFT)
        drawContext.canvas.nativeCanvas.drawText("E ≥10k: 5-111", w * 0.04f, h * 0.66f, p)

        p.configureLabel(cyanInt, 19f, android.graphics.Paint.Align.RIGHT)
        drawContext.canvas.nativeCanvas.drawText("C/D: 2-Way", w * 0.96f, h * 0.52f, p)
        p.configureLabel(whiteInt, 18f, android.graphics.Paint.Align.RIGHT)
        drawContext.canvas.nativeCanvas.drawText("G day: 1 CoC", w * 0.96f, h * 0.66f, p)

        // Ground line
        drawLine(Color.White.copy(alpha = 0.7f), Offset(w * 0.04f, h * 0.80f), Offset(w * 0.96f, h * 0.80f), strokeWidth = 3f)
        p.configureLabel(whiteInt, 19f, android.graphics.Paint.Align.CENTER)
        drawContext.canvas.nativeCanvas.drawText("SFC · Mode C Veil 30 NM around Class B", w * 0.50f, h * 0.93f, p)
    }
}

@Composable
private fun PitotStaticDiagram() {
    val grid = IfrTheme.colors.diagramGrid
    val whiteInt = android.graphics.Color.parseColor("#EAF1FB")
    val cyanInt = android.graphics.Color.parseColor("#38BDF8")
    val amberInt = android.graphics.Color.parseColor("#F59E0B")
    val coralInt = android.graphics.Color.parseColor("#FB7185")

    Canvas(modifier = Modifier.fillMaxWidth().height(172.dp)) {
        val w = size.width
        val h = size.height

        // Pitot tube box
        drawRoundRect(
            color = PfdCyan.copy(alpha = 0.16f),
            topLeft = Offset(16f, h * 0.16f),
            size = Size(w * 0.25f, h * 0.26f),
            cornerRadius = CornerRadius(12f, 12f),
        )
        drawRoundRect(
            color = PfdCyan,
            topLeft = Offset(16f, h * 0.16f),
            size = Size(w * 0.25f, h * 0.26f),
            cornerRadius = CornerRadius(12f, 12f),
            style = Stroke(2.5f),
        )

        // Static port box
        drawRoundRect(
            color = CautionAmber.copy(alpha = 0.16f),
            topLeft = Offset(16f, h * 0.58f),
            size = Size(w * 0.25f, h * 0.26f),
            cornerRadius = CornerRadius(12f, 12f),
        )
        drawRoundRect(
            color = CautionAmber,
            topLeft = Offset(16f, h * 0.58f),
            size = Size(w * 0.25f, h * 0.26f),
            cornerRadius = CornerRadius(12f, 12f),
            style = Stroke(2.5f),
        )

        // Instrument boxes on right
        val ix = w * 0.56f
        val iw = w * 0.40f
        val ih = h * 0.23f
        val ys = listOf(h * 0.08f, h * 0.39f, h * 0.70f)
        ys.forEach { y ->
            drawRoundRect(
                color = Color(0xFF16243B),
                topLeft = Offset(ix, y),
                size = Size(iw, ih),
                cornerRadius = CornerRadius(12f, 12f),
            )
            drawRoundRect(
                color = grid,
                topLeft = Offset(ix, y),
                size = Size(iw, ih),
                cornerRadius = CornerRadius(12f, 12f),
                style = Stroke(2f),
            )
        }

        // Pitot -> ASI (top)
        drawLine(PfdCyan, Offset(16f + w * 0.25f, h * 0.29f), Offset(ix, ys[0] + ih / 2), strokeWidth = 4f)
        // Static -> ASI, Altimeter, VSI
        val sx = 16f + w * 0.25f
        val sy = h * 0.71f
        val busX = w * 0.44f
        drawLine(CautionAmber, Offset(sx, sy), Offset(busX, sy), strokeWidth = 4f)
        drawLine(CautionAmber, Offset(busX, ys[0] + ih * 0.7f), Offset(busX, ys[2] + ih / 2), strokeWidth = 4f)
        drawLine(CautionAmber, Offset(busX, ys[0] + ih * 0.7f), Offset(ix, ys[0] + ih * 0.7f), strokeWidth = 3f)
        drawLine(CautionAmber, Offset(busX, ys[1] + ih / 2), Offset(ix, ys[1] + ih / 2), strokeWidth = 3f)
        drawLine(CautionAmber, Offset(busX, ys[2] + ih / 2), Offset(ix, ys[2] + ih / 2), strokeWidth = 3f)

        val paint = android.graphics.Paint()
        paint.configureLabel(cyanInt, 24f, android.graphics.Paint.Align.CENTER)
        drawContext.canvas.nativeCanvas.drawText("PITOT + DRAIN", 16f + w * 0.125f, h * 0.31f, paint)
        paint.configureLabel(amberInt, 24f, android.graphics.Paint.Align.CENTER)
        drawContext.canvas.nativeCanvas.drawText("STATIC PORT", 16f + w * 0.125f, h * 0.73f, paint)

        paint.configureLabel(whiteInt, 25f, android.graphics.Paint.Align.CENTER)
        drawContext.canvas.nativeCanvas.drawText("AIRSPEED (ASI)", ix + iw / 2, ys[0] + ih * 0.62f, paint)
        drawContext.canvas.nativeCanvas.drawText("ALTIMETER", ix + iw / 2, ys[1] + ih * 0.62f, paint)
        drawContext.canvas.nativeCanvas.drawText("VSI", ix + iw / 2, ys[2] + ih * 0.62f, paint)

        paint.configureLabel(coralInt, 19f, android.graphics.Paint.Align.CENTER)
        drawContext.canvas.nativeCanvas.drawText("RAM + STATIC", w * 0.43f, h * 0.14f, paint)
    }
}

@Composable
private fun CompassErrorsDiagram() {
    val grid = IfrTheme.colors.diagramGrid
    val whiteInt = android.graphics.Color.parseColor("#EAF1FB")
    val cyanInt = android.graphics.Color.parseColor("#38BDF8")
    val amberInt = android.graphics.Color.parseColor("#F59E0B")
    val greenInt = android.graphics.Color.parseColor("#10B981")

    Canvas(modifier = Modifier.fillMaxWidth().height(172.dp)) {
        val cx = size.width * 0.32f
        val cy = size.height * 0.50f
        val r = minOf(size.width * 0.25f, size.height * 0.42f)

        drawCircle(color = Color(0xFF142238), radius = r, center = Offset(cx, cy))
        drawCircle(color = grid, radius = r, center = Offset(cx, cy), style = Stroke(3.5f))

        // North lag arc
        drawArc(
            color = CautionAmber,
            startAngle = -118f,
            sweepAngle = 56f,
            useCenter = false,
            topLeft = Offset(cx - r * 0.85f, cy - r * 0.85f),
            size = Size(r * 1.7f, r * 1.7f),
            style = Stroke(width = 6f, cap = StrokeCap.Round),
        )
        // South lead arc
        drawArc(
            color = IfrEmerald,
            startAngle = 62f,
            sweepAngle = 56f,
            useCenter = false,
            topLeft = Offset(cx - r * 0.85f, cy - r * 0.85f),
            size = Size(r * 1.7f, r * 1.7f),
            style = Stroke(width = 6f, cap = StrokeCap.Round),
        )

        val paint = android.graphics.Paint()
        paint.configureLabel(amberInt, 28f, android.graphics.Paint.Align.CENTER)
        drawContext.canvas.nativeCanvas.drawText("N", cx, cy - r * 0.52f, paint)
        paint.configureLabel(greenInt, 28f, android.graphics.Paint.Align.CENTER)
        drawContext.canvas.nativeCanvas.drawText("S", cx, cy + r * 0.66f, paint)
        paint.configureLabel(cyanInt, 26f, android.graphics.Paint.Align.CENTER)
        drawContext.canvas.nativeCanvas.drawText("W", cx - r * 0.64f, cy + 10f, paint)
        drawContext.canvas.nativeCanvas.drawText("E", cx + r * 0.64f, cy + 10f, paint)

        val rx = size.width * 0.58f
        paint.configureLabel(cyanInt, 26f, android.graphics.Paint.Align.LEFT)
        drawContext.canvas.nativeCanvas.drawText("ANDS (E / W hdgs)", rx, size.height * 0.28f, paint)
        paint.configureLabel(whiteInt, 22f, android.graphics.Paint.Align.LEFT)
        drawContext.canvas.nativeCanvas.drawText("Accelerate → North", rx, size.height * 0.42f, paint)
        drawContext.canvas.nativeCanvas.drawText("Decelerate → South", rx, size.height * 0.54f, paint)

        paint.configureLabel(amberInt, 26f, android.graphics.Paint.Align.LEFT)
        drawContext.canvas.nativeCanvas.drawText("UNOS (N / S turns)", rx, size.height * 0.72f, paint)
        paint.configureLabel(whiteInt, 22f, android.graphics.Paint.Align.LEFT)
        drawContext.canvas.nativeCanvas.drawText("Undershoot N · Overshoot S", rx, size.height * 0.86f, paint)
    }
}

@Composable
private fun CruiseAltitudeDiagram() {
    val whiteInt = android.graphics.Color.parseColor("#EAF1FB")
    val cyanInt = android.graphics.Color.parseColor("#38BDF8")
    val greenInt = android.graphics.Color.parseColor("#10B981")

    Canvas(modifier = Modifier.fillMaxWidth().height(172.dp)) {
        val cx = size.width * 0.50f
        val cy = size.height * 0.52f
        val r = minOf(size.width * 0.34f, size.height * 0.42f)

        // West semicircle (180–359°) left half -> EVEN
        drawArc(
            color = PfdCyan.copy(alpha = 0.22f),
            startAngle = 90f,
            sweepAngle = 180f,
            useCenter = true,
            topLeft = Offset(cx - r, cy - r),
            size = Size(r * 2, r * 2),
        )
        // East semicircle (000–179°) right half -> ODD
        drawArc(
            color = IfrEmerald.copy(alpha = 0.22f),
            startAngle = -90f,
            sweepAngle = 180f,
            useCenter = true,
            topLeft = Offset(cx - r, cy - r),
            size = Size(r * 2, r * 2),
        )

        drawLine(Color.White.copy(alpha = 0.7f), Offset(cx, cy - r - 8f), Offset(cx, cy + r + 8f), strokeWidth = 3f)

        val paint = android.graphics.Paint()
        paint.configureLabel(whiteInt, 24f, android.graphics.Paint.Align.CENTER)
        drawContext.canvas.nativeCanvas.drawText("360°", cx, cy - r - 12f, paint)
        drawContext.canvas.nativeCanvas.drawText("180°", cx, cy + r + 24f, paint)

        paint.configureLabel(cyanInt, 26f, android.graphics.Paint.Align.CENTER)
        drawContext.canvas.nativeCanvas.drawText("EVEN+500", cx - r * 0.50f, cy - 10f, paint)
        paint.configureLabel(whiteInt, 20f, android.graphics.Paint.Align.CENTER)
        drawContext.canvas.nativeCanvas.drawText("4.5 · 6.5 · 8.5", cx - r * 0.50f, cy + 20f, paint)
        drawContext.canvas.nativeCanvas.drawText("180°–359° MC", cx - r * 0.50f, cy + 44f, paint)

        paint.configureLabel(greenInt, 26f, android.graphics.Paint.Align.CENTER)
        drawContext.canvas.nativeCanvas.drawText("ODD+500", cx + r * 0.50f, cy - 10f, paint)
        paint.configureLabel(whiteInt, 20f, android.graphics.Paint.Align.CENTER)
        drawContext.canvas.nativeCanvas.drawText("3.5 · 5.5 · 7.5", cx + r * 0.50f, cy + 20f, paint)
        drawContext.canvas.nativeCanvas.drawText("000°–179° MC", cx + r * 0.50f, cy + 44f, paint)
    }
}
