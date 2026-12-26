package com.example.data.seed

enum class EmergencyCategory(val label: String) {
    LOST_COMMS("Lost / IMC"),
    PARTIAL_PANEL("Engine / Forced"),
    SYSTEMS("Comms / Systems"),
}

data class ScenarioOption(
    val id: String,
    val text: String,
    val isOptimal: Boolean,
    val feedback: String,
    val citation: String,
    val nextNodeId: String? = null,
)

data class ScenarioNode(
    val id: String,
    val stageLabel: String,
    val panelSnapshot: List<Pair<String, String>>,
    val prompt: String,
    val options: List<ScenarioOption>,
)

data class EmergencyScenario(
    val id: String,
    val category: EmergencyCategory,
    val title: String,
    val summary: String,
    val startNodeId: String,
    val nodes: Map<String, ScenarioNode>,
)

object EmergencyScenarioBank {
    val scenarios: List<EmergencyScenario> = listOf(
        EmergencyScenario(
            id = "emg_engine_out",
            category = EmergencyCategory.PARTIAL_PANEL,
            title = "Engine Failure in Cruise",
            summary = "ABCDE flow: Best glide, field selection, restart checklist & declare.",
            startNodeId = "eo_s1",
            nodes = mapOf(
                "eo_s1" to ScenarioNode(
                    id = "eo_s1",
                    stageLabel = "STEP 1 · IMMEDIATE ACTION",
                    panelSnapshot = listOf(
                        "ALT" to "4,200 ft AGL",
                        "IAS" to "105 kt → dropping",
                        "RPM" to "Windmilling ~800",
                        "TERR" to "Farmland & highway",
                    ),
                    prompt = "Your single-engine piston suddenly sputters and loses all thrust in cruise. What is your very first action?",
                    options = listOf(
                        ScenarioOption(
                            id = "eo_s1_a",
                            text = "Pull back strongly to climb for extra altitude while reading the checklist.",
                            isOptimal = false,
                            feedback = "Pulling back rapidly bleeds airspeed and risks a stall. Pitch smoothly to maintain best glide speed (VG).",
                            citation = "AFH Ch. 18",
                        ),
                        ScenarioOption(
                            id = "eo_s1_b",
                            text = "Pitch immediately for Best Glide speed (VG), trim, and turn toward the best landing field within glide.",
                            isOptimal = true,
                            feedback = "Correct! 'A & B' in ABCDE: Airspeed (VG) and Best field come first before any troubleshooting.",
                            citation = "AFH Ch. 18",
                            nextNodeId = "eo_s2",
                        ),
                        ScenarioOption(
                            id = "eo_s1_c",
                            text = "Turn off the master switch right away to save battery.",
                            isOptimal = false,
                            feedback = "Wait until just before touchdown to secure electricals — you still need radios and flaps.",
                            citation = "POH Sec. 3",
                        ),
                    ),
                ),
                "eo_s2" to ScenarioNode(
                    id = "eo_s2",
                    stageLabel = "STEP 2 · RESTART & DECLARE",
                    panelSnapshot = listOf(
                        "ALT" to "2,800 ft AGL",
                        "IAS" to "68 kt (VG)",
                        "FIELD" to "Plowed field · 11 o'clock",
                        "WIND" to "Calm / light W",
                    ),
                    prompt = "You are trimmed at VG aiming for a long flat field into the wind. What should you check while circling down?",
                    options = listOf(
                        ScenarioOption(
                            id = "eo_s2_a",
                            text = "Fuel selector (Both/full tank), Mixture rich, Carb heat ON, Primer locked, Mags Both/check, Auxiliary fuel pump if equipped — then Mayday 121.5 / Squawk 7700.",
                            isOptimal = true,
                            feedback = "Spot on! Flow through the engine-restart checklist quickly; if no restart, declare early and focus on flying the final pattern.",
                            citation = "AFH Ch. 18",
                            nextNodeId = "eo_s3",
                        ),
                        ScenarioOption(
                            id = "eo_s2_b",
                            text = "Unlatch doors right away and hold the nose high to slow descent.",
                            isOptimal = false,
                            feedback = "Troubleshoot fuel/ignition first while you have altitude, and keep airspeed at VG.",
                            citation = "POH Sec. 3",
                        ),
                    ),
                ),
                "eo_s3" to ScenarioNode(
                    id = "eo_s3",
                    stageLabel = "STEP 3 · TOUCHDOWN PREP",
                    panelSnapshot = listOf(
                        "ALT" to "400 ft AGL",
                        "IAS" to "65 kt · Final",
                        "FIELD" to "Clear green pasture",
                        "MSTR" to "Still ON",
                    ),
                    prompt = "Final approach into the chosen field is assured with landing checklist pending. What is the key survival step before touchdown?",
                    options = listOf(
                        ScenarioOption(
                            id = "eo_s3_a",
                            text = "Keep master ON and fuel selector open until you stop rolling.",
                            isOptimal = false,
                            feedback = "Cutting fuel/mixture and securing electricals before impact sharply lowers post-crash fire risk.",
                            citation = "AFH Ch. 18",
                        ),
                        ScenarioOption(
                            id = "eo_s3_b",
                            text = "Mixture idle cut-off, fuel selector OFF, mags OFF, crack/unlatch cabin doors, seatbelts tight, master OFF after flaps set.",
                            isOptimal = true,
                            feedback = "Excellent! Unlatching doors prevents jamming after a hard touchdown, and shutting off fuel/ignition/master protects against fire.",
                            citation = "AFH Ch. 18",
                        ),
                    ),
                ),
            ),
        ),
        EmergencyScenario(
            id = "emg_inadv_imc",
            category = EmergencyCategory.LOST_COMMS,
            title = "Inadvertent VFR into IMC",
            summary = "Transition to instruments, level wings, gentle 180° turn out of clouds.",
            startNodeId = "imc_s1",
            nodes = mapOf(
                "imc_s1" to ScenarioNode(
                    id = "imc_s1",
                    stageLabel = "STEP 1 · LOSS OF HORIZON",
                    panelSnapshot = listOf(
                        "WX" to "Lowered ceiling · mist",
                        "VIS" to "0 SM — whiteout",
                        "ATT" to "Slight left bank",
                        "RATING" to "VFR Private Pilot",
                    ),
                    prompt = "On a hazy afternoon flight, a low stratus deck closes in around you and outside visual references vanish. What do you do FIRST?",
                    options = listOf(
                        ScenarioOption(
                            id = "imc_s1_a",
                            text = "Keep staring out the side window trying to spot highways below.",
                            isOptimal = false,
                            feedback = "Chasing ground glimpses in zero visibility triggers spatial disorientation rapidly — a classic study found an average of ~178 seconds until loss of control!",
                            citation = "PHAK Ch. 17",
                        ),
                        ScenarioOption(
                            id = "imc_s1_b",
                            text = "Stop looking outside, trust your flight instruments (Attitude Indicator, Heading, Altimeter), level the wings, and maintain altitude.",
                            isOptimal = true,
                            feedback = "Perfect! Immediate trust in the instruments prevents somatogravic illusions and buys you calm control.",
                            citation = "AFH Ch. 18",
                            nextNodeId = "imc_s2",
                        ),
                    ),
                ),
                "imc_s2" to ScenarioNode(
                    id = "imc_s2",
                    stageLabel = "STEP 2 · EXIT STRATEGY",
                    panelSnapshot = listOf(
                        "ALT" to "3,500 ft MSL (level)",
                        "HDG" to "090°",
                        "TERR" to "2,200 ft hills ahead",
                        "WX" to "Clear air behind you",
                    ),
                    prompt = "Wings are level and you are holding 3,500 ft MSL. You know you just entered the leading edge of a cloud layer from the west. Next step?",
                    options = listOf(
                        ScenarioOption(
                            id = "imc_s2_a",
                            text = "Execute a calm, shallow standard-rate 180° turn back toward 270° while scanning attitude, heading, and altimeter (or climb if terrain ahead & request ATC help).",
                            isOptimal = true,
                            feedback = "Yes! A smooth 180° turn takes you right back into the VFR conditions you just left. Call ATC early if you need radar vectors!",
                            citation = "AFH Ch. 18",
                        ),
                        ScenarioOption(
                            id = "imc_s2_b",
                            text = "Push nose down rapidly to drop below the cloud deck.",
                            isOptimal = false,
                            feedback = "Diving blind toward unknown terrain or obstacles is a leading cause of CFIT.",
                            citation = "PHAK Ch. 17",
                        ),
                    ),
                ),
            ),
        ),
        EmergencyScenario(
            id = "emg_lost_comms_d",
            category = EmergencyCategory.SYSTEMS,
            title = "Lost Radios at Class D Tower",
            summary = "Squawk 7600, check audio/breakers, orbit outside & read light gun signals.",
            startNodeId = "lcd_s1",
            nodes = mapOf(
                "lcd_s1" to ScenarioNode(
                    id = "lcd_s1",
                    stageLabel = "STEP 1 · TROUBLESHOOT & SQUAWK",
                    panelSnapshot = listOf(
                        "COM1" to "Static / dead",
                        "COM2" to "No sidetone",
                        "XPDR" to "1200",
                        "POS" to "8 NM south Class D",
                    ),
                    prompt = "Approaching your Class D home airport in clear VFR weather, both radios stop transmitting and receiving. What should you do?",
                    options = listOf(
                        ScenarioOption(
                            id = "lcd_s1_a",
                            text = "Fly straight into the final approach path unannounced.",
                            isOptimal = false,
                            feedback = "Stay outside Class D until you observe traffic flow and alert the tower.",
                            citation = "AIM 4-2-13",
                        ),
                        ScenarioOption(
                            id = "lcd_s1_b",
                            text = "Check headset plugs/volume/breakers/squelch, squawk 7600, observe the active runway flow from outside Class D, and enter pattern rocking wings if needed.",
                            isOptimal = true,
                            feedback = "Exactly right! Squawking 7600 alerts ATC immediately while you troubleshoot and watch for light-gun signals.",
                            citation = "AIM 4-2-13 / 14 CFR §91.129",
                            nextNodeId = "lcd_s2",
                        ),
                    ),
                ),
                "lcd_s2" to ScenarioNode(
                    id = "lcd_s2",
                    stageLabel = "STEP 2 · LIGHT GUN SIGNAL",
                    panelSnapshot = listOf(
                        "POS" to "Downwind / Base",
                        "XPDR" to "7600",
                        "TOWER" to "STEADY GREEN BEAM",
                    ),
                    prompt = "Looking toward the control tower cab on downwind, you see a STEADY GREEN light aimed directly at you. What is your clearance?",
                    options = listOf(
                        ScenarioOption(
                            id = "lcd_s2_a",
                            text = "Cleared to land.",
                            isOptimal = true,
                            feedback = "Correct! Acknowledge in daylight by rocking your wings (or flashing landing/nav lights at night) and continue to land.",
                            citation = "14 CFR §91.125",
                        ),
                        ScenarioOption(
                            id = "lcd_s2_b",
                            text = "Airport unsafe — do not land.",
                            isOptimal = false,
                            feedback = "Flashing RED means airport unsafe. Steady GREEN in flight means Cleared to Land.",
                            citation = "14 CFR §91.125",
                        ),
                    ),
                ),
            ),
        ),
        EmergencyScenario(
            id = "emg_lost_vfr",
            category = EmergencyCategory.LOST_COMMS,
            title = "Lost on VFR Cross-Country",
            summary = "Apply the 4 C's, protect fuel reserves, and use VOR/ATC triangulation.",
            startNodeId = "lv_s1",
            nodes = mapOf(
                "lv_s1" to ScenarioNode(
                    id = "lv_s1",
                    stageLabel = "STEP 1 · RECOGNIZE & CONSERVE",
                    panelSnapshot = listOf(
                        "ALT" to "3,500 ft MSL",
                        "GPS" to "Tablet battery dead",
                        "FUEL" to "1 hr 45 min left",
                        "WX" to "Haze 5 SM",
                    ),
                    prompt = "Your tablet shut off and ground landmarks no longer match your sectional chart. Which sequence keeps you safest?",
                    options = listOf(
                        ScenarioOption(
                            id = "lv_s1_a",
                            text = "Descend low to read water towers and highway exit signs.",
                            isOptimal = false,
                            feedback = "Descending burns visibility, reduces radio/VOR reception, and puts you near towers/wires!",
                            citation = "PHAK Ch. 16",
                        ),
                        ScenarioOption(
                            id = "lv_s1_b",
                            text = "Climb (safely above terrain/MEF), Communicate on ATC/121.5, Confess you're unsure of position, and Comply with radar/VOR vectors.",
                            isOptimal = true,
                            feedback = "Textbook 4 C's! Climbing improves VHF range, radar coverage, and ground perspective immediately.",
                            citation = "PHAK Ch. 16",
                        ),
                    ),
                ),
            ),
        ),
        EmergencyScenario(
            id = "emg_carb_ice",
            category = EmergencyCategory.SYSTEMS,
            title = "Suspected Carburetor Icing",
            summary = "Full carb heat application, mixture check, and power recovery expectations.",
            startNodeId = "ci_s1",
            nodes = mapOf(
                "ci_s1" to ScenarioNode(
                    id = "ci_s1",
                    stageLabel = "STEP 1 · RPM DROP",
                    panelSnapshot = listOf(
                        "OAT" to "60°F (16°C)",
                        "DEW" to "56°F (13°C)",
                        "RPM" to "2350 → 2050",
                        "RUN" to "Slightly rough",
                    ),
                    prompt = "Cruising through humid air at 5,500 ft, RPM steadily drops by 300 with minor vibration. You pull FULL Carb Heat ON — and RPM drops ANOTHER 100 briefly! What do you do?",
                    options = listOf(
                        ScenarioOption(
                            id = "ci_s1_a",
                            text = "Immediately turn Carb Heat back OFF because RPM went down.",
                            isOptimal = false,
                            feedback = "Hot air is less dense (causing an initial ~100 RPM drop) AND melting ice ingests water briefly. Turning it off early leaves the ice!",
                            citation = "PHAK Ch. 7",
                        ),
                        ScenarioOption(
                            id = "ci_s1_b",
                            text = "LEAVE Full Carb Heat ON, watch for engine roughness as ice melts, then expect RPM to rebound above 2,050; lean slightly if needed.",
                            isOptimal = true,
                            feedback = "Exactly right! Be patient for 30–60 seconds while the ice clears; keep carb heat on through the affected regime.",
                            citation = "PHAK Ch. 7",
                        ),
                    ),
                ),
            ),
        ),
    )
}
