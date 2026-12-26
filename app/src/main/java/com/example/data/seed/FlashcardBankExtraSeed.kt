package com.example.data.seed

import com.example.data.local.FlashcardEntity

object FlashcardBankExtraSeed {
    fun build(): List<FlashcardEntity> = listOf(
        // Charts & Navigation (5)
        FlashcardEntity(
            id = "fc_nav_1",
            category = IfrCategory.NAVIGATION.id,
            front = "True to Compass Heading Conversion Formula",
            back = "True Course ± Variation = Magnetic Course\nMagnetic Course ± WCA = Magnetic Heading\nMagnetic Heading ± Deviation = Compass Heading",
            codeBadge = "TVMDC",
            memoryHook = "West is Best (+), East is Least (−). True Virgins Make Dull Company.",
        ),
        FlashcardEntity(
            id = "fc_nav_2",
            category = IfrCategory.NAVIGATION.id,
            front = "VFR Lost Procedures",
            back = "Climb (visibility & radio range) · Communicate (121.5 / ATC) · Confess (be honest!) · Comply (follow instructions).",
            codeBadge = "4 C's",
            memoryHook = "Conserve fuel while maintaining safe altitude above terrain / MEF.",
        ),
        FlashcardEntity(
            id = "fc_nav_3",
            category = IfrCategory.NAVIGATION.id,
            front = "Sectional Chart Airport Colors",
            back = "BLUE airport = Operating control tower (Class B/C/D).\nMAGENTA airport = Non-towered (CTAF) or part-time tower when closed.",
            codeBadge = "BLUE / MAG",
            memoryHook = "Circle with runways inside = hard surface 1,500–8,069 ft (elongated shape > 8,069 ft); outward tick marks show fuel available during normal hours.",
        ),
        FlashcardEntity(
            id = "fc_nav_4",
            category = IfrCategory.NAVIGATION.id,
            front = "Special Use Airspace: P, R, W, MOA",
            back = "Prohibited (P): No unauthorized flight.\nRestricted (R): Permission needed when hot.\nWarning (W): Offshore hazardous.\nMOA: VFR legal — watch for jets!",
            codeBadge = "SUA",
            memoryHook = "Alert Areas (A) denote high student training volume; keep eyes outside.",
        ),
        FlashcardEntity(
            id = "fc_nav_5",
            category = IfrCategory.NAVIGATION.id,
            front = "VOR Navigation Quick Check",
            back = "Match heading ≈ OBS to avoid reverse sensing. Needle tells you which direction to fly to re-center on the radial.",
            codeBadge = "VOR CDI",
            memoryHook = "1 full dot ≈ 2° off radial; full-scale deflection (5 dots) = 10° off.",
            diagramType = DiagramType.VOR_CDI,
        ),

        // Airports & Comms (5)
        FlashcardEntity(
            id = "fc_app_1",
            category = IfrCategory.APPROACHES.id,
            front = "Tower Light Gun Signals — IN FLIGHT",
            back = "Steady Green: Cleared to land\nFlashing Green: Return for landing\nSteady Red: Give way, continue circling\nFlashing Red: Airport unsafe — do not land\nAlternating R/G: Extreme caution",
            codeBadge = "LIGHT GUN (AIR)",
            memoryHook = "On Ground: SG=Takeoff, FG=Taxi, SR=Stop, FR=Clear runway, FW=Return to start.",
        ),
        FlashcardEntity(
            id = "fc_app_2",
            category = IfrCategory.APPROACHES.id,
            front = "Standard Traffic Pattern Entry (Non-Towered)",
            back = "45° angle to the downwind leg at midfield, at published Traffic Pattern Altitude (typically 1,000 ft AGL for piston singles).",
            codeBadge = "45° ENTRY",
            memoryHook = "Announce position on CTAF ~10 NM out, entering 45°, downwind, base, final, and clear of runway.",
            diagramType = DiagramType.HOLDING_ENTRY,
        ),
        FlashcardEntity(
            id = "fc_app_3",
            category = IfrCategory.APPROACHES.id,
            front = "Airport Sign Color Meanings",
            back = "Red / White text: Mandatory (Hold Short)\nBlack / Yellow text: Location ('You are here')\nYellow / Black text: Direction / Destination",
            codeBadge = "SIGNS",
            memoryHook = "Think: 'Black square, you are there. Yellow arrow, tells you where to go.'",
        ),
        FlashcardEntity(
            id = "fc_app_4",
            category = IfrCategory.APPROACHES.id,
            front = "4-Light PAPI Indications",
            back = "4 White: Way high\n3 White / 1 Red: Slightly high\n2 White / 2 Red: ON GLIDEPATH\n1 White / 3 Red: Slightly low\n4 Red: Way low",
            codeBadge = "2W / 2R",
            memoryHook = "White = high, Red = low.",
        ),
        FlashcardEntity(
            id = "fc_app_5",
            category = IfrCategory.APPROACHES.id,
            front = "Emergency & Standard Squawk Codes",
            back = "1200: Standard VFR\n7500: Hijack (Unlawful interference)\n7600: Lost communications\n7700: General emergency",
            codeBadge = "SQUAWK",
            memoryHook = "75 taken alive · 76 radio fix · 77 going to heaven.",
        ),

        // Performance, W&B & ADM (6)
        FlashcardEntity(
            id = "fc_pln_1",
            category = IfrCategory.PLANNING.id,
            front = "VFR Cruising Altitudes (> 3,000 ft AGL)",
            back = "Magnetic course 000°–179° (East): ODD + 500 ft (3,500, 5,500, 7,500)\nMagnetic course 180°–359° (West): EVEN + 500 ft (4,500, 6,500, 8,500)",
            codeBadge = "ODD+500 / EVEN+500",
            memoryHook = "NEODD SWEVEN + 500 keeps VFR separated vertically from IFR!",
            diagramType = DiagramType.CRUISE_ALTITUDES,
        ),
        FlashcardEntity(
            id = "fc_pln_2",
            category = IfrCategory.PLANNING.id,
            front = "Supplemental Oxygen Requirements (§91.211)",
            back = "Above 12,500–14,000 ft MSL (> 30 min): Crew only\n> 14,000 ft MSL: Crew at all times\n> 15,000 ft MSL: Provided to every occupant",
            codeBadge = "12.5 / 14 / 15",
            memoryHook = "Recommended at night above 5,000 ft MSL for sharp vision!",
        ),
        FlashcardEntity(
            id = "fc_pln_3",
            category = IfrCategory.PLANNING.id,
            front = "Preflight Information Required (14 CFR §91.103)",
            back = "NOTAMs · Weather reports & forecasts · Known ATC delays · Runway lengths · Alternates · Fuel requirements · Takeoff & landing distances.",
            codeBadge = "NWKRAFT",
            memoryHook = "Weather/alternates/delays/fuel apply IFR or away from vicinity; runway lengths & TO/LDG distances (§91.103(b)) apply to ALL flights.",
        ),
        FlashcardEntity(
            id = "fc_pln_4",
            category = IfrCategory.PLANNING.id,
            front = "Personal Minimums Self-Check",
            back = "Illness · Medication · Stress · Alcohol (8 hrs & <0.04%) · Fatigue · Emotion / Eating.",
            codeBadge = "IMSAFE",
            memoryHook = "Pilot is the first link in the PAVE risk assessment chain.",
        ),
        FlashcardEntity(
            id = "fc_pln_5",
            category = IfrCategory.PLANNING.id,
            front = "VFR Fuel Reserve Minimums (§91.151)",
            back = "DAY VFR: Destination + 30 min at normal cruise.\nNIGHT VFR: Destination + 45 min at normal cruise.",
            codeBadge = "30 / 45 MIN",
            memoryHook = "Always add personal reserve margin for headwinds and diversions!",
        ),
        FlashcardEntity(
            id = "fc_pln_6",
            category = IfrCategory.PLANNING.id,
            front = "Engine Failure In-Flight Memory Flow",
            back = "Airspeed (best glide VG) · Best landing field · Checklist (fuel/mixture/mags/carb heat) · Declare (121.5 / 7700) · Execute landing (doors unlatched, masters off).",
            codeBadge = "ABCDE",
            memoryHook = "Never trade safe flying speed for a steep turn back to the runway at low altitude.",
        ),
    )
}
