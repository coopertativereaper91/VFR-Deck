package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.ui.components.StatusPill
import com.example.ui.theme.IfrTheme
import com.example.ui.theme.MonoMetricMedium
import java.util.Locale
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.pow
import kotlin.math.roundToInt
import kotlin.math.sin

@Composable
fun IfrCalculatorScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val cs = MaterialTheme.colorScheme
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Density Alt", "Crosswind", "Fuel / Glide")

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
            IconButton(onClick = onBack, modifier = Modifier.testTag("calc_back_button")) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back", tint = cs.onBackground)
            }
            Column(modifier = Modifier.weight(1f)) {
                Text("VFR E6B & Performance", style = MaterialTheme.typography.titleLarge, color = cs.onBackground)
                Text("Density Altitude · Crosswind · Fuel & Glide", style = MaterialTheme.typography.labelSmall, color = cs.onSurfaceVariant)
            }
            StatusPill("OFFLINE", cs.primaryContainer, cs.onPrimaryContainer)
        }

        TabRow(selectedTabIndex = selectedTab) {
            tabs.forEachIndexed { idx, title ->
                Tab(
                    selected = selectedTab == idx,
                    onClick = { selectedTab = idx },
                    text = { Text(title, maxLines = 1) },
                )
            }
        }

        Box(contentAlignment = Alignment.TopCenter, modifier = Modifier.fillMaxSize()) {
            LazyColumn(
                modifier = Modifier.fillMaxSize().widthIn(max = 700.dp),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                when (selectedTab) {
                    0 -> item { DensityAltitudeCard() }
                    1 -> item { CrosswindCard() }
                    else -> item { FuelAndGlideCard() }
                }
            }
        }
    }
}

@Composable
private fun DensityAltitudeCard() {
    val cs = MaterialTheme.colorScheme
    val ext = IfrTheme.colors

    var fieldElevText by remember { mutableStateOf("2500") }
    var altimText by remember { mutableStateOf("29.92") }
    var oatCText by remember { mutableStateOf("28") }
    var iasText by remember { mutableStateOf("105") }

    val elev = fieldElevText.toDoubleOrNull() ?: 0.0
    val altim = (altimText.toDoubleOrNull() ?: 29.92).coerceIn(27.0, 32.0)
    val oatC = oatCText.toDoubleOrNull() ?: 15.0
    val ias = iasText.toDoubleOrNull() ?: 100.0

    val pressureAlt = elev + (29.92 - altim) * 1000.0
    val isaTemp = 15.0 - 2.0 * (pressureAlt / 1000.0)
    val densityAlt = pressureAlt + 120.0 * (oatC - isaTemp)
    val estTas = ias * (1.0 + 0.02 * (densityAlt / 1000.0))

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = cs.surfaceContainer),
        modifier = Modifier.fillMaxWidth().border(1.dp, cs.outlineVariant, RoundedCornerShape(20.dp)),
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Pressure Altitude, Density Altitude & TAS", style = MaterialTheme.typography.titleMedium, color = cs.onSurface)
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = fieldElevText,
                    onValueChange = { fieldElevText = it },
                    label = { Text("Field Elev (ft)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.weight(1f),
                )
                OutlinedTextField(
                    value = altimText,
                    onValueChange = { altimText = it },
                    label = { Text("Altimeter (inHg)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                    modifier = Modifier.weight(1f),
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = oatCText,
                    onValueChange = { oatCText = it },
                    label = { Text("OAT (°C)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                    trailingIcon = {
                        androidx.compose.material3.IconButton(
                            onClick = {
                                oatCText = if (oatCText.startsWith("-")) {
                                    oatCText.removePrefix("-")
                                } else {
                                    "-$oatCText"
                                }
                            },
                        ) {
                            Text("±", style = MaterialTheme.typography.titleMedium, color = cs.primary)
                        }
                    },
                    modifier = Modifier.weight(1f),
                )
                OutlinedTextField(
                    value = iasText,
                    onValueChange = { iasText = it },
                    label = { Text("IAS (kt)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.weight(1f),
                )
            }
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = if (densityAlt >= 6000) ext.warningContainer else cs.primaryContainer,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("Density Altitude: ${densityAlt.roundToInt()} ft", style = MonoMetricMedium, color = cs.onSurface)
                    Text("Pressure Altitude: ${pressureAlt.roundToInt()} ft  ·  ISA Temp: ${String.format(Locale.US, "%.1f", isaTemp)}°C", style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant)
                    Text("Estimated TAS: ${estTas.roundToInt()} kt (+2% per 1,000 ft rule)", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold), color = cs.onSurface)
                }
            }
        }
    }
}

@Composable
private fun CrosswindCard() {
    val cs = MaterialTheme.colorScheme
    val ext = IfrTheme.colors

    var rwyText by remember { mutableStateOf("270") }
    var windDirText by remember { mutableStateOf("310") }
    var windSpdText by remember { mutableStateOf("14") }

    val rwy = rwyText.toDoubleOrNull() ?: 0.0
    val wDir = windDirText.toDoubleOrNull() ?: 0.0
    val wSpd = (windSpdText.toDoubleOrNull() ?: 0.0).coerceAtLeast(0.0)

    val diff = (((wDir - rwy) % 360.0) + 540.0) % 360.0 - 180.0
    val rad = abs(diff) * PI / 180.0
    val headwind = wSpd * cos(rad)
    val crosswind = wSpd * sin(rad)
    val side = if (diff >= 0) "RIGHT" else "LEFT"

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = cs.surfaceContainer),
        modifier = Modifier.fillMaxWidth().border(1.dp, cs.outlineVariant, RoundedCornerShape(20.dp)),
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Runway Crosswind & Headwind Components", style = MaterialTheme.typography.titleMedium, color = cs.onSurface)
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = rwyText,
                    onValueChange = { rwyText = it },
                    label = { Text("Runway Hdg°") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.weight(1f),
                )
                OutlinedTextField(
                    value = windDirText,
                    onValueChange = { windDirText = it },
                    label = { Text("Wind Dir°") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.weight(1f),
                )
                OutlinedTextField(
                    value = windSpdText,
                    onValueChange = { windSpdText = it },
                    label = { Text("Knots") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.weight(1f),
                )
            }
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = if (crosswind >= 15.0) ext.dangerContainer else cs.secondaryContainer,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = if (crosswind < 0.05) {
                            "Crosswind: 0.0 kt (aligned)"
                        } else {
                            "Crosswind: ${String.format(Locale.US, "%.1f", crosswind)} kt from $side"
                        },
                        style = MonoMetricMedium,
                        color = cs.onSurface,
                    )
                    Text(
                        text = if (headwind >= 0) "Headwind: ${String.format(Locale.US, "%.1f", headwind)} kt"
                        else "Tailwind: ${String.format(Locale.US, "%.1f", -headwind)} kt",
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = if (headwind >= 0) ext.success else ext.danger,
                    )
                    Text("Wind angle offset: ${abs(diff).roundToInt()}° off centerline", style = MaterialTheme.typography.bodySmall, color = cs.onSurfaceVariant)
                }
            }
        }
    }
}

@Composable
private fun FuelAndGlideCard() {
    val cs = MaterialTheme.colorScheme
    val ext = IfrTheme.colors

    var distText by remember { mutableStateOf("145") }
    var gsText by remember { mutableStateOf("102") }
    var gphText by remember { mutableStateOf("8.5") }
    var aglText by remember { mutableStateOf("4500") }
    var glideRatioText by remember { mutableStateOf("9") }

    val dist = distText.toDoubleOrNull() ?: 0.0
    val gs = (gsText.toDoubleOrNull() ?: 1.0).coerceAtLeast(1.0)
    val gph = (gphText.toDoubleOrNull() ?: 0.0).coerceAtLeast(0.0)
    val agl = aglText.toDoubleOrNull() ?: 0.0
    val ratio = glideRatioText.toDoubleOrNull() ?: 9.0

    val eteHours = dist / gs
    val eteMins = (eteHours * 60.0).roundToInt()
    val tripGal = eteHours * gph
    val dayTotal = tripGal + (0.5 * gph)
    val nightTotal = tripGal + (0.75 * gph)
    val glideNm = (agl * ratio) / 6076.12

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = cs.surfaceContainer),
        modifier = Modifier.fillMaxWidth().border(1.dp, cs.outlineVariant, RoundedCornerShape(20.dp)),
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("VFR Fuel Burn (§91.151) & Glide Range", style = MaterialTheme.typography.titleMedium, color = cs.onSurface)
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(value = distText, onValueChange = { distText = it }, label = { Text("Dist (NM)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), singleLine = true, modifier = Modifier.weight(1f))
                OutlinedTextField(value = gsText, onValueChange = { gsText = it }, label = { Text("GS (kt)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), singleLine = true, modifier = Modifier.weight(1f))
                OutlinedTextField(value = gphText, onValueChange = { gphText = it }, label = { Text("GPH") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), singleLine = true, modifier = Modifier.weight(1f))
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(value = aglText, onValueChange = { aglText = it }, label = { Text("Height (AGL ft)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), singleLine = true, modifier = Modifier.weight(1f))
                OutlinedTextField(value = glideRatioText, onValueChange = { glideRatioText = it }, label = { Text("Glide Ratio (:1)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), singleLine = true, modifier = Modifier.weight(1f))
            }
            Spacer(modifier = Modifier.height(2.dp))
            Surface(shape = RoundedCornerShape(14.dp), color = cs.primaryContainer, modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                    Text("ETE: ${eteMins / 60}h ${eteMins % 60}m  ·  Trip Fuel: ${String.format(Locale.US, "%.1f", tripGal)} gal", style = MaterialTheme.typography.titleSmall, color = cs.onPrimaryContainer)
                    Text("Day Min (+30m): ${String.format(Locale.US, "%.1f", dayTotal)} gal", style = MaterialTheme.typography.bodySmall, color = cs.onPrimaryContainer)
                    Text("Night Min (+45m): ${String.format(Locale.US, "%.1f", nightTotal)} gal", style = MaterialTheme.typography.bodySmall, color = cs.onPrimaryContainer)
                    Text("Zero-Wind Glide Range: ${String.format(Locale.US, "%.1f", glideNm)} NM", style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold), color = ext.success)
                }
            }
        }
    }
}
