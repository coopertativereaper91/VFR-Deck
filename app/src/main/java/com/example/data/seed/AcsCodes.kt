package com.example.data.seed

/**
 * Maps VFR Deck question IDs to official FAA-S-ACS-6C (Private Pilot - Airplane)
 * Area of Operation and Task codes.
 */
object AcsCodes {
    data class AcsAreaInfo(
        val prefix: String,
        val areaTitle: String,
    )

    val areas: List<AcsAreaInfo> = listOf(
        AcsAreaInfo("PA.I.A", "Pilot Qualifications"),
        AcsAreaInfo("PA.I.B", "Airworthiness Requirements"),
        AcsAreaInfo("PA.I.C", "Weather Information"),
        AcsAreaInfo("PA.I.D", "Cross-Country Flight Planning"),
        AcsAreaInfo("PA.I.E", "National Airspace System"),
        AcsAreaInfo("PA.I.F", "Performance and Limitations"),
        AcsAreaInfo("PA.I.G", "Operation of Systems"),
        AcsAreaInfo("PA.I.H", "Human Factors & ADM"),
        AcsAreaInfo("PA.II.A", "Preflight & Engine Start"),
        AcsAreaInfo("PA.III.A", "Communications & Light Guns"),
        AcsAreaInfo("PA.III.B", "Traffic Patterns"),
        AcsAreaInfo("PA.IV.A", "Takeoffs, Landings & Go-Arounds"),
        AcsAreaInfo("PA.V.A", "Steep Turns"),
        AcsAreaInfo("PA.V.B", "Ground Reference Maneuvers"),
        AcsAreaInfo("PA.VI.A", "Pilotage & Dead Reckoning"),
        AcsAreaInfo("PA.VI.B", "Navigation Systems & VOR"),
        AcsAreaInfo("PA.VI.C", "Diversion & Lost Procedures"),
        AcsAreaInfo("PA.VII.A", "Slow Flight, Stalls & Spin Awareness"),
        AcsAreaInfo("PA.VIII.A", "Basic Instrument Maneuvers"),
        AcsAreaInfo("PA.VIII.D", "Unusual Flight Attitudes"),
        AcsAreaInfo("PA.IX.A", "Emergency Operations"),
        AcsAreaInfo("PA.XI.A", "Night Operations"),
        AcsAreaInfo("PA.XII.A", "Postflight Procedures"),
    )

    private val areaTitleMap: Map<String, String> = areas.associate { it.prefix to it.areaTitle }

    fun taskTitle(acsCode: String): String {
        val parts = acsCode.split(".")
        if (parts.size >= 3) {
            val key = "${parts[0]}.${parts[1]}.${parts[2]}"
            return areaTitleMap[key] ?: acsCode
        }
        return acsCode
    }

    fun taskPrefix(acsCode: String): String {
        val parts = acsCode.split(".")
        return if (parts.size >= 3) "${parts[0]}.${parts[1]}.${parts[2]}" else acsCode
    }

    private val explicitMap: Map<String, String> = mapOf(
        // Airspace & Regulations
        "reg_01" to "PA.I.A.K1",
        "reg_02" to "PA.I.E.K1",
        "reg_03" to "PA.I.E.K2",
        "reg_04" to "PA.I.E.K2",
        "reg_05" to "PA.I.B.K1",
        "reg_06" to "PA.I.B.K2",
        "reg_07" to "PA.I.D.K1",
        "reg_08" to "PA.I.A.K2",
        "reg_09" to "PA.I.E.K1",
        "reg_10" to "PA.I.E.K3",
        // Systems & Aerodynamics
        "ins_01" to "PA.I.G.K1",
        "ins_02" to "PA.I.G.K1",
        "ins_03" to "PA.VII.A.K1",
        "ins_04" to "PA.VII.A.K1",
        "ins_05" to "PA.I.G.K1",
        "ins_06" to "PA.I.G.K1",
        "ins_07" to "PA.I.G.K1",
        "ins_08" to "PA.I.G.K1",
        "ins_09" to "PA.I.F.K1",
        "ins_10" to "PA.I.G.K1",
        // Weather
        "wx_01" to "PA.I.C.K1",
        "wx_02" to "PA.I.C.K2",
        "wx_03" to "PA.I.C.K2",
        "wx_04" to "PA.I.C.K2",
        "wx_05" to "PA.I.C.K3",
        "wx_06" to "PA.I.C.K1",
        "wx_07" to "PA.I.C.K3",
        "wx_08" to "PA.I.C.K2",
        "wx_09" to "PA.I.C.K1",
        "wx_10" to "PA.I.C.K3",
        // Charts & Navigation
        "nav_01" to "PA.VI.A.K1",
        "nav_02" to "PA.VI.B.K1",
        "nav_03" to "PA.VI.A.K2",
        "nav_04" to "PA.VI.B.K1",
        "nav_05" to "PA.VI.A.K1",
        "nav_06" to "PA.VI.C.K1",
        "nav_07" to "PA.I.D.K2",
        "nav_08" to "PA.VI.B.K1",
        "nav_09" to "PA.VI.A.K1",
        "nav_10" to "PA.I.D.K2",
        // Airports & Comms
        "app_01" to "PA.III.B.K1",
        "app_02" to "PA.III.A.K1",
        "app_03" to "PA.III.A.K2",
        "app_04" to "PA.IV.A.K1",
        "app_05" to "PA.III.B.K1",
        "app_06" to "PA.III.A.K1",
        "app_07" to "PA.IV.A.K2",
        "app_08" to "PA.II.A.K1",
        "app_09" to "PA.XI.A.K1",
        "app_10" to "PA.III.A.K1",
        // Performance, W&B & ADM
        "pln_01" to "PA.I.D.K1",
        "pln_02" to "PA.I.H.K1",
        "pln_03" to "PA.I.F.K2",
        "pln_04" to "PA.I.F.K1",
        "pln_05" to "PA.I.H.K2",
        "pln_06" to "PA.VIII.A.K1",
        "pln_07" to "PA.I.H.K1",
        "pln_08" to "PA.I.F.K2",
        "pln_09" to "PA.IX.A.K1",
        "pln_10" to "PA.I.H.K1",
    )

    fun forQuestion(id: String, explicitAcs: String = ""): String {
        if (explicitAcs.isNotBlank()) return explicitAcs
        return explicitMap[id] ?: when {
            id.startsWith("reg_") -> "PA.I.E.K1"
            id.startsWith("ins_") -> "PA.I.G.K1"
            id.startsWith("wx_") -> "PA.I.C.K2"
            id.startsWith("nav_") -> "PA.VI.A.K1"
            id.startsWith("app_") -> "PA.III.B.K1"
            else -> "PA.I.H.K1"
        }
    }
}
