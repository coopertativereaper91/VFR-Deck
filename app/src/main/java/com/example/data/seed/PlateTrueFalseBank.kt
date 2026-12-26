package com.example.data.seed

object PlateTrueFalseBank {

    private fun tfPair(
        conceptId: String,
        trueStatement: String,
        falseStatement: String,
        explanation: String,
        referenceTag: String,
        relatedRect: NormalizedRect? = null,
    ): List<ChartTrueFalseQuestion> = listOf(
        ChartTrueFalseQuestion(
            id = "${conceptId}_t",
            conceptId = conceptId,
            statement = trueStatement,
            isTrue = true,
            explanation = explanation,
            referenceTag = referenceTag,
            relatedRect = relatedRect,
        ),
        ChartTrueFalseQuestion(
            id = "${conceptId}_f",
            conceptId = conceptId,
            statement = falseStatement,
            isTrue = false,
            explanation = explanation,
            referenceTag = referenceTag,
            relatedRect = relatedRect,
        ),
    )

    fun questionsFor(plate: ProcedurePlate): List<ChartTrueFalseQuestion> = when (plate.id) {
        "vfr_airspace_cake" -> airspaceQuestions
        "vfr_sectional_nav" -> sectionalQuestions
        "vfr_traffic_pattern" -> patternQuestions
        "vfr_airport_signs" -> signsQuestions
        "vfr_light_guns" -> lightGunQuestions
        "vfr_right_of_way",
        "vfr_special_use",
        "vfr_wx_minimums",
        "vfr_runway_markings",
        -> PlateTrueFalseExtraBank.questionsFor(plate.id)
        else -> cruiseAltitudeQuestions
    }

    /**
     * Picks one phrasing (either True or False) per concept, balances True vs False counts,
     * and shuffles the order so every quiz attempt offers a fresh mix of alternate wordings.
     */
    fun buildSession(plate: ProcedurePlate, maxQuestions: Int = 10): List<ChartTrueFalseQuestion> {
        val grouped = questionsFor(plate).groupBy { it.conceptId }.values.toList().shuffled()
        val chosenConcepts = grouped.take(maxQuestions.coerceAtLeast(1))
        val targetTrue = (chosenConcepts.size / 2) + if (chosenConcepts.size % 2 == 1 && kotlin.random.Random.nextBoolean()) 1 else 0
        val trueFlags = List(chosenConcepts.size) { index -> index < targetTrue }.shuffled()

        return chosenConcepts.mapIndexed { idx, variants ->
            val wantTrue = trueFlags[idx]
            variants.firstOrNull { it.isTrue == wantTrue } ?: variants.random()
        }.shuffled()
    }

    private val classARect = NormalizedRect(0.06f, 0.14f, 0.94f, 0.25f)
    private val classBRect = NormalizedRect(0.32f, 0.28f, 0.68f, 0.58f)
    private val classCRect = NormalizedRect(0.08f, 0.59f, 0.46f, 0.77f)
    private val classDRect = NormalizedRect(0.54f, 0.59f, 0.92f, 0.77f)
    private val weatherRect = NormalizedRect(0.06f, 0.84f, 0.94f, 0.95f)

    private val airspaceQuestions: List<ChartTrueFalseQuestion> = buildList {
        addAll(
            tfPair(
                conceptId = "a_class_a",
                trueStatement = "Class A airspace (18,000' MSL to FL600) is IFR-only and requires an instrument rating.",
                falseStatement = "A VFR pilot may legally fly inside Class A airspace without an instrument rating.",
                explanation = "Class A runs from 18,000' MSL to FL600. All operations must be conducted under IFR with an instrument rating and ATC clearance.",
                referenceTag = "14 CFR §91.135",
                relatedRect = classARect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "a_class_b_entry",
                trueStatement = "Entering Class B airspace requires an explicit ATC clearance before crossing the boundary.",
                falseStatement = "Establishing two-way radio communication alone is enough to enter Class B airspace.",
                explanation = "Unlike Class C or D, Class B requires ATC to explicitly say you are cleared into the Bravo airspace.",
                referenceTag = "14 CFR §91.131",
                relatedRect = classBRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "a_class_b_wx",
                trueStatement = "The basic VFR weather minimum inside Class B airspace is 3 SM visibility and Clear of Clouds.",
                falseStatement = "Inside Class B airspace, VFR pilots must maintain 3 SM visibility and 500' below / 1,000' above / 2,000' horizontal from clouds.",
                explanation = "Class B uses 3 SM and Clear of Clouds because ATC provides separation between all aircraft inside the airspace.",
                referenceTag = "14 CFR §91.155",
                relatedRect = classBRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "a_class_c_entry",
                trueStatement = "Class C airspace typically tops out around 4,000' AGL and requires two-way radio comms plus Mode C/ADS-B Out.",
                falseStatement = "Entering Class C airspace requires an explicit clearance to enter, just like Class B.",
                explanation = "Class C requires established two-way radio communication (ATC reads back your callsign), a Mode C transponder, and ADS-B Out.",
                referenceTag = "14 CFR §91.130",
                relatedRect = classCRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "a_class_d_equip",
                trueStatement = "Standard Class D airspace outside a 30 NM Mode C veil does not require a transponder or ADS-B Out.",
                falseStatement = "All Class D airspace always requires a Mode C transponder and ADS-B Out to enter.",
                explanation = "Class D generally requires only two-way radio comms with the tower unless it sits under a Class B veil or other equipment rule.",
                referenceTag = "14 CFR §91.215",
                relatedRect = classDRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "a_class_d_standby",
                trueStatement = "If Tower responds with your callsign and 'standby,' two-way radio communication is established for Class D entry.",
                falseStatement = "If Tower says 'aircraft calling, standby,' you are cleared to enter Class D airspace.",
                explanation = "ATC must acknowledge your specific callsign to establish two-way radio comms; a generic 'aircraft calling' does not permit entry.",
                referenceTag = "14 CFR §91.129",
                relatedRect = classDRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "a_class_e_low",
                trueStatement = "Below 10,000' MSL in Class E airspace, basic VFR weather minimums are 3 SM and 500' below, 1,000' above, 2,000' horizontal.",
                falseStatement = "Below 10,000' MSL in Class E airspace, VFR pilots only need 1 SM visibility and Clear of Clouds.",
                explanation = "Use the '3-152s' rule in Class C, D, and E below 10,000' MSL (3 SM, 1,000' above, 500' below, 2,000' horizontal).",
                referenceTag = "14 CFR §91.155",
                relatedRect = weatherRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "a_class_e_high",
                trueStatement = "At or above 10,000' MSL in Class E or G airspace, VFR minimums increase to 5 SM visibility and 1,000' below / 1,000' above / 1 SM horizontal.",
                falseStatement = "At or above 10,000' MSL in Class E airspace, basic VFR minimums remain 3 SM visibility and 3-152s cloud clearances.",
                explanation = "Above 10,000' MSL, aircraft may fly faster than 250 KIAS, so VFR minimums step up to the '5-111' rule.",
                referenceTag = "14 CFR §91.155",
                relatedRect = weatherRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "a_class_g_day",
                trueStatement = "In Class G airspace during the day at or below 1,200' AGL, VFR requires 1 SM visibility and Clear of Clouds.",
                falseStatement = "In Class G airspace during the day at or below 1,200' AGL, VFR pilots must maintain 3-152s cloud clearances.",
                explanation = "Daytime Class G at or below 1,200' AGL is 1 SM Clear of Clouds; at night it increases to 3-152s (unless remaining in the traffic pattern).",
                referenceTag = "14 CFR §91.155",
                relatedRect = weatherRect,
            ),
        )
    }

    private val mefRect = NormalizedRect(0.08f, 0.18f, 0.36f, 0.38f)
    private val classDRingRect = NormalizedRect(0.42f, 0.38f, 0.72f, 0.62f)
    private val nonTowerRect = NormalizedRect(0.72f, 0.20f, 0.90f, 0.36f)
    private val vorRect = NormalizedRect(0.10f, 0.62f, 0.44f, 0.84f)
    private val legendRect = NormalizedRect(0.06f, 0.84f, 0.94f, 0.95f)

    private val sectionalQuestions: List<ChartTrueFalseQuestion> = buildList {
        addAll(
            tfPair(
                conceptId = "s_airport_color",
                trueStatement = "A blue airport symbol on a VFR sectional chart indicates an operating control tower.",
                falseStatement = "A magenta airport symbol on a VFR sectional chart indicates an operating control tower.",
                explanation = "Blue airports have a control tower; magenta airports are non-towered.",
                referenceTag = "PHAK Ch. 16",
                relatedRect = classDRingRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "s_mef",
                trueStatement = "A Maximum Elevation Figure (MEF) of 4² represents 4,200 feet MSL.",
                falseStatement = "A Maximum Elevation Figure (MEF) of 4² represents an IFR Minimum Enroute Altitude of 4,020 feet MSL.",
                explanation = "The large digit indicates thousands of feet and the superscript indicates hundreds, giving terrain/obstacle clearance rounded up plus a buffer.",
                referenceTag = "PHAK Ch. 16",
                relatedRect = mefRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "s_lat_nm",
                trueStatement = "On a sectional chart, 1 degree of latitude equals approximately 60 nautical miles.",
                falseStatement = "On a sectional chart, 1 degree of latitude equals approximately 10 nautical miles.",
                explanation = "Each minute of latitude equals 1 NM, so 60 minutes (1 degree) equals 60 NM everywhere on the chart.",
                referenceTag = "PHAK Ch. 16",
                relatedRect = legendRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "s_vor_north",
                trueStatement = "The 0° north arrow on a VOR compass rose points to Magnetic North.",
                falseStatement = "The 0° north arrow on a VOR compass rose is aligned to True North.",
                explanation = "VOR stations and compass roses are oriented to Magnetic North so radials align with your aircraft's heading indicator.",
                referenceTag = "AIM 1-1-3",
                relatedRect = vorRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "s_class_d_ring",
                trueStatement = "A dashed blue circle with [27] indicates Class D airspace extending up to and including 2,700 ft MSL.",
                falseStatement = "A dashed blue circle with [27] indicates Class D airspace extending up to 2,700 ft AGL.",
                explanation = "Bracketed figures inside dashed blue Class D rings are always in hundreds of feet MSL.",
                referenceTag = "AIM 3-2-5",
                relatedRect = classDRingRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "s_scale",
                trueStatement = "A standard VFR sectional chart uses a scale of 1:500,000 (~6.86 NM per inch).",
                falseStatement = "A standard VFR sectional chart uses a scale of 1:1,000,000 (~13.7 NM per inch).",
                explanation = "Sectional charts are 1:500,000 (~6.86 NM/in). WAC charts were 1:1,000,000 and Terminal Area Charts are 1:250,000.",
                referenceTag = "PHAK Ch. 16",
                relatedRect = legendRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "s_class_c_ring",
                trueStatement = "Class C airspace is depicted with solid magenta circles on a sectional chart.",
                falseStatement = "Class D airspace is depicted with solid magenta circles on a sectional chart.",
                explanation = "Solid magenta circles = Class C. Dashed blue circle = Class D. Solid blue shapes = Class B.",
                referenceTag = "AIM 3-2-4",
                relatedRect = classDRingRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "s_ctaf_field",
                trueStatement = "Magenta airport symbols denote non-towered airports where pilots self-announce on CTAF.",
                falseStatement = "Non-towered airports using CTAF 122.8 are always depicted in solid blue on a sectional chart.",
                explanation = "Non-towered fields are magenta; contact CTAF (often 122.8 or 122.7) and announce intentions.",
                referenceTag = "PHAK Ch. 16",
                relatedRect = nonTowerRect,
            ),
        )
    }

    private val entryRect = NormalizedRect(0.28f, 0.62f, 0.62f, 0.80f)
    private val legsRect = NormalizedRect(0.20f, 0.34f, 0.88f, 0.66f)
    private val rwyRect = NormalizedRect(0.24f, 0.16f, 0.76f, 0.42f)
    private val patFooterRect = NormalizedRect(0.06f, 0.84f, 0.94f, 0.95f)

    private val patternQuestions: List<ChartTrueFalseQuestion> = buildList {
        addAll(
            tfPair(
                conceptId = "p_turns",
                trueStatement = "At U.S. airports, all traffic pattern turns are made to the left unless otherwise indicated.",
                falseStatement = "Right-hand traffic pattern turns are standard at U.S. airports unless left traffic is published.",
                explanation = "Standard turns are left-hand so the pilot sitting in the left seat has the best view of the runway and traffic.",
                referenceTag = "14 CFR §91.126",
                relatedRect = rwyRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "p_45_entry",
                trueStatement = "The recommended pattern entry is a 45° angle to the midfield downwind leg at Traffic Pattern Altitude.",
                falseStatement = "The recommended non-towered pattern entry is straight onto the base leg at 500 ft below TPA.",
                explanation = "A 45° midfield downwind entry at TPA maximizes see-and-avoid separation with traffic already in the pattern.",
                referenceTag = "AC 90-66C",
                relatedRect = entryRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "p_overfly",
                trueStatement = "When crossing midfield from the opposite side of the airport, overfly at least 500 ft above TPA.",
                falseStatement = "When crossing midfield from the opposite side of the airport, overfly right at Traffic Pattern Altitude.",
                explanation = "Overfly at least 500 ft above TPA to stay clear of pattern traffic before descending on the non-traffic side to enter downwind.",
                referenceTag = "AC 90-66C",
                relatedRect = entryRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "p_bank",
                trueStatement = "Keep bank angles at 30° or less when turning base-to-final, and go around if you overshoot centerline.",
                falseStatement = "If you overshoot the final approach centerline, use a steep 45°+ bank to quickly rejoin final.",
                explanation = "Steep banks at low altitude raise stall speed sharply and risk a base-to-final stall/spin. Never force an overshoot.",
                referenceTag = "AFH Ch. 9",
                relatedRect = legsRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "p_tpa",
                trueStatement = "Standard piston-aircraft Traffic Pattern Altitude is typically 1,000 ft AGL unless published otherwise.",
                falseStatement = "Standard piston-aircraft Traffic Pattern Altitude is always 2,500 ft AGL at all airports.",
                explanation = "Most general aviation airports publish TPA at 1,000 ft AGL; verify in the Chart Supplement before arriving.",
                referenceTag = "AIM 4-3-3",
                relatedRect = patFooterRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "p_leg_order",
                trueStatement = "After departing on the departure leg, the standard pattern order is crosswind, downwind, base, then final.",
                falseStatement = "In a standard rectangular pattern, the crosswind leg turns directly onto final approach.",
                explanation = "The standard pattern legs in order are departure, crosswind, downwind, base, and final (upwind is the parallel leg opposite downwind).",
                referenceTag = "PHAK Ch. 14",
                relatedRect = legsRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "p_seg_circle",
                trueStatement = "A segmented circle with L-shaped landing strip indicators shows the traffic pattern turn direction from the air.",
                falseStatement = "A segmented circle around a wind sock is only used to mark helicopter landing pads.",
                explanation = "The segmented circle surrounds the wind indicator and uses L-markers to show whether each runway has left or right traffic.",
                referenceTag = "AIM 4-3-4",
                relatedRect = rwyRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "p_ctaf",
                trueStatement = "At non-towered airports, pilots should self-announce position on CTAF around 10 NM out and on each pattern leg.",
                falseStatement = "CTAF self-announcements are only recommended for departing aircraft, never for arriving aircraft.",
                explanation = "Announce at 10 NM, 45° entry, downwind, base, final, and clear of runway — starting and ending each call with the airport name.",
                referenceTag = "AC 90-66C",
                relatedRect = patFooterRect,
            ),
        )
    }

    private val redSignRect = NormalizedRect(0.08f, 0.22f, 0.46f, 0.42f)
    private val blackSignRect = NormalizedRect(0.54f, 0.22f, 0.92f, 0.42f)
    private val holdLineRect = NormalizedRect(0.10f, 0.48f, 0.90f, 0.62f)
    private val papiRect = NormalizedRect(0.12f, 0.66f, 0.88f, 0.84f)
    private val signFooterRect = NormalizedRect(0.06f, 0.86f, 0.94f, 0.96f)

    private val signsQuestions: List<ChartTrueFalseQuestion> = buildList {
        addAll(
            tfPair(
                conceptId = "g_loc_sign",
                trueStatement = "A black airport sign with yellow text is a Location sign showing the taxiway or runway you are on.",
                falseStatement = "A black airport sign with yellow text indicates a mandatory hold-short instruction.",
                explanation = "Think 'Black square — you're there.' Mandatory hold-short signs are red with white text.",
                referenceTag = "AIM 2-3-9",
                relatedRect = blackSignRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "g_red_sign",
                trueStatement = "A red sign with white text may not be crossed without an explicit ATC clearance.",
                falseStatement = "A red sign with white text is advisory only and may be crossed whenever no traffic is visible.",
                explanation = "Red mandatory instruction signs protect runways and critical areas — never cross without ATC clearance.",
                referenceTag = "AIM 2-3-8",
                relatedRect = redSignRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "g_displaced",
                trueStatement = "A displaced threshold area marked with white arrows is usable for takeoff and taxi, but not landing touchdown.",
                falseStatement = "The white-arrowed area of a displaced threshold may be used for normal landing touchdown.",
                explanation = "Displaced thresholds allow taxi, takeoff, and rollout from the opposite direction, while keeping landing aircraft clear of obstacles.",
                referenceTag = "AIM 2-3-3",
                relatedRect = signFooterRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "g_hold_line",
                trueStatement = "When approaching yellow hold-short lines with the dashed lines on your side, you are exiting the runway.",
                falseStatement = "When approaching yellow hold-short lines with the solid lines on your side, you may cross without clearance.",
                explanation = "Solid lines face the taxiway (hold short until cleared); dashed lines face the runway side (clear to exit).",
                referenceTag = "AIM 2-3-5",
                relatedRect = holdLineRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "g_papi_on",
                trueStatement = "A 4-light PAPI showing 2 white lights and 2 red lights means you are on the proper glidepath.",
                falseStatement = "A 4-light PAPI showing 3 white lights and 1 red light means you are right on glidepath.",
                explanation = "2 White / 2 Red = on glidepath. 3 White / 1 Red = slightly high.",
                referenceTag = "AIM 2-1-2",
                relatedRect = papiRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "g_papi_high",
                trueStatement = "A 4-light PAPI showing all 4 white lights means you are well above the glidepath.",
                falseStatement = "A 4-light PAPI showing all 4 white lights means you are dangerously below the glidepath.",
                explanation = "On a 4-light PAPI, all 4 white lights indicate well above glidepath; all 4 red indicate well below.",
                referenceTag = "AIM 2-1-2",
                relatedRect = papiRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "g_papi_low",
                trueStatement = "A 4-light PAPI showing all 4 red lights warns that you are well below the glidepath.",
                falseStatement = "A 4-light PAPI showing all 4 red lights means you are high on the approach glidepath.",
                explanation = "On a 4-light PAPI, all 4 red lights indicate dangerously below glidepath. Add power and arrest the descent rate immediately.",
                referenceTag = "AIM 2-1-2",
                relatedRect = papiRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "g_dir_sign",
                trueStatement = "Yellow signs with black text and arrows are Direction signs pointing toward intersecting taxiways.",
                falseStatement = "Yellow signs with black text mark mandatory runway hold-short points requiring ATC clearance.",
                explanation = "Yellow/black signs provide direction and destination guidance; red/white signs are mandatory.",
                referenceTag = "AIM 2-3-10",
                relatedRect = signFooterRect,
            ),
        )
    }

    private val groundColRect = NormalizedRect(0.06f, 0.22f, 0.50f, 0.78f)
    private val airColRect = NormalizedRect(0.50f, 0.22f, 0.94f, 0.78f)
    private val lightFooterRect = NormalizedRect(0.06f, 0.82f, 0.94f, 0.95f)

    private val lightGunQuestions: List<ChartTrueFalseQuestion> = buildList {
        addAll(
            tfPair(
                conceptId = "l_sg_air",
                trueStatement = "A steady green light gun signal directed at an aircraft in flight means 'Cleared to land.'",
                falseStatement = "A steady green light gun signal in flight means 'Return for landing' rather than cleared to land.",
                explanation = "In flight: Steady Green = Cleared to land. Flashing Green = Return for landing.",
                referenceTag = "14 CFR §91.125",
                relatedRect = airColRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "l_sg_gnd",
                trueStatement = "A steady green light gun signal directed at an aircraft on the ground means 'Cleared for takeoff.'",
                falseStatement = "A steady green light gun signal on the ground means 'Cleared to taxi only.'",
                explanation = "On the ground: Steady Green = Cleared for takeoff. Flashing Green = Cleared to taxi.",
                referenceTag = "14 CFR §91.125",
                relatedRect = groundColRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "l_fg_air",
                trueStatement = "A flashing green light gun signal in flight means 'Return for landing' (clearance to land follows).",
                falseStatement = "A flashing green light gun signal in flight gives immediate clearance to land without waiting.",
                explanation = "Flashing Green in flight tells you to return toward the airport; wait for a steady green for landing clearance.",
                referenceTag = "14 CFR §91.125",
                relatedRect = airColRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "l_fg_gnd",
                trueStatement = "A flashing green light gun signal on the ground means 'Cleared to taxi.'",
                falseStatement = "A flashing green light gun signal on the ground means 'Cleared for takeoff.'",
                explanation = "Flashing Green on the ground = Cleared to taxi. Steady Green = Cleared for takeoff.",
                referenceTag = "14 CFR §91.125",
                relatedRect = groundColRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "l_sr_air",
                trueStatement = "A steady red light gun signal in flight means 'Give way to other aircraft and continue circling.'",
                falseStatement = "A steady red light gun signal in flight means 'Airport unsafe, do not land.'",
                explanation = "In flight: Steady Red = Give way / continue circling. Flashing Red = Airport unsafe, do not land.",
                referenceTag = "14 CFR §91.125",
                relatedRect = airColRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "l_fr_air",
                trueStatement = "A flashing red light gun signal in flight means 'Airport unsafe, do not land.'",
                falseStatement = "A flashing red light gun signal in flight means 'Give way to other aircraft and continue circling.'",
                explanation = "Flashing Red in flight is an urgent warning: the airport is unsafe — do not land.",
                referenceTag = "14 CFR §91.125",
                relatedRect = airColRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "l_sr_gnd",
                trueStatement = "A steady red light gun signal on the ground means 'STOP.'",
                falseStatement = "A steady red light gun signal on the ground instructs the pilot to taxi clear of the runway in use.",
                explanation = "On the ground: Steady Red = STOP. Flashing Red = Taxi clear of the runway in use.",
                referenceTag = "14 CFR §91.125",
                relatedRect = groundColRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "l_fw_gnd",
                trueStatement = "A flashing white light gun signal on the ground means 'Return to starting point on airport.'",
                falseStatement = "A flashing white light gun signal on the ground clears the pilot to cross the active runway.",
                explanation = "Flashing White only has meaning on the ground (return to starting point); it has no meaning in flight.",
                referenceTag = "14 CFR §91.125",
                relatedRect = groundColRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "l_squawk",
                trueStatement = "When experiencing lost radio communications, the standard transponder squawk code is 7600.",
                falseStatement = "When experiencing lost radio communications, you should squawk 7700 strictly for radio failure.",
                explanation = "7600 = Lost communications (7500 = hijack, 7700 = general emergency).",
                referenceTag = "AIM 6-4-1",
                relatedRect = lightFooterRect,
            ),
        )
    }

    private val westRect = NormalizedRect(0.08f, 0.20f, 0.50f, 0.62f)
    private val eastRect = NormalizedRect(0.50f, 0.20f, 0.92f, 0.62f)
    private val bothSemiRect = NormalizedRect(0.08f, 0.20f, 0.92f, 0.62f)
    private val oxygenRect = NormalizedRect(0.06f, 0.70f, 0.94f, 0.92f)

    private val cruiseAltitudeQuestions: List<ChartTrueFalseQuestion> = buildList {
        addAll(
            tfPair(
                conceptId = "c_east",
                trueStatement = "Above 3,000 ft AGL, an eastbound magnetic course (000°–179°) uses odd thousands plus 500 ft.",
                falseStatement = "Above 3,000 ft AGL, an eastbound magnetic course (000°–179°) uses even thousands plus 500 ft.",
                explanation = "East is Odd (3,500 · 5,500 · 7,500 ft MSL); West is Even (4,500 · 6,500 · 8,500 ft MSL).",
                referenceTag = "14 CFR §91.159",
                relatedRect = eastRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "c_course",
                trueStatement = "VFR hemispherical cruising altitudes are based on Magnetic Course (ground track), not heading.",
                falseStatement = "VFR cruising altitudes are determined by your Magnetic Heading rather than your Magnetic Course.",
                explanation = "Always use Magnetic Course so wind correction angles don't push opposite-direction traffic into the same altitude.",
                referenceTag = "14 CFR §91.159",
                relatedRect = bothSemiRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "c_west_ex",
                trueStatement = "At 6,500 ft MSL on a magnetic course of 270°, a VFR pilot is at a legal cruising altitude.",
                falseStatement = "At 5,500 ft MSL on a magnetic course of 270°, a VFR pilot is at a legal cruising altitude.",
                explanation = "270° is westbound (180°–359°), requiring even thousands plus 500 ft (4,500 · 6,500 · 8,500 ft MSL).",
                referenceTag = "14 CFR §91.159",
                relatedRect = westRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "c_east_ex",
                trueStatement = "At 5,500 ft MSL on a magnetic course of 090°, a VFR pilot is at a legal cruising altitude.",
                falseStatement = "At 4,500 ft MSL on a magnetic course of 090°, a VFR pilot is at a legal cruising altitude.",
                explanation = "090° is eastbound (000°–179°), requiring odd thousands plus 500 ft (3,500 · 5,500 · 7,500 ft MSL).",
                referenceTag = "14 CFR §91.159",
                relatedRect = eastRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "c_3000_agl",
                trueStatement = "VFR hemispherical cruising altitudes apply whenever flying above 3,000 ft AGL (below 18,000' MSL).",
                falseStatement = "VFR hemispherical cruising altitudes are required starting at 500 ft AGL.",
                explanation = "14 CFR §91.159 applies to level cruising flight more than 3,000 ft above the surface.",
                referenceTag = "14 CFR §91.159",
                relatedRect = bothSemiRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "c_o2_14k",
                trueStatement = "Above 14,000 ft MSL, required flight crew must use supplemental oxygen at all times.",
                falseStatement = "Above 14,000 ft MSL, required flight crew only need supplemental oxygen after 30 minutes.",
                explanation = "Above 14,000' MSL, crew must use O₂ continuously. The 30-minute rule only applies between 12,500' and 14,000' MSL.",
                referenceTag = "14 CFR §91.211",
                relatedRect = oxygenRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "c_o2_125",
                trueStatement = "Between 12,500' and 14,000' MSL, required flight crew must use supplemental oxygen for the part of flight exceeding 30 minutes.",
                falseStatement = "Between 12,500' and 14,000' MSL, required flight crew must use supplemental oxygen immediately at all times.",
                explanation = "Crew may operate up to 30 minutes between 12,500' and 14,000' MSL without O₂; beyond 30 minutes, O₂ is required.",
                referenceTag = "14 CFR §91.211",
                relatedRect = oxygenRect,
            ),
        )
        addAll(
            tfPair(
                conceptId = "c_o2_15k",
                trueStatement = "Above 15,000 ft MSL, each occupant of the aircraft must be provided with supplemental oxygen.",
                falseStatement = "Every occupant including passengers must be provided with supplemental oxygen above 12,500 ft MSL.",
                explanation = "Passengers must be provided O₂ above 15,000' MSL (they are not legally forced to use it). 12,500' applies only to required crew.",
                referenceTag = "14 CFR §91.211",
                relatedRect = oxygenRect,
            ),
        )
    }
}
