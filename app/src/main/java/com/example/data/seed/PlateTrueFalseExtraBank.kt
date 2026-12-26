package com.example.data.seed

object PlateTrueFalseExtraBank {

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

    fun questionsFor(plateId: String): List<ChartTrueFalseQuestion> = when (plateId) {
        "vfr_right_of_way" -> rightOfWayQuestions
        "vfr_special_use" -> specialUseQuestions
        "vfr_wx_minimums" -> wxMinimumsQuestions
        "vfr_runway_markings" -> runwayMarkingsQuestions
        else -> emptyList()
    }

    private val rowPyramidRect = NormalizedRect(0.06f, 0.16f, 0.94f, 0.68f)
    private val rowEncountersRect = NormalizedRect(0.06f, 0.71f, 0.94f, 0.84f)
    private val rowFooterRect = NormalizedRect(0.06f, 0.87f, 0.94f, 0.96f)

    private val rightOfWayQuestions: List<ChartTrueFalseQuestion> = buildList {
        addAll(tfPair("r_distress", "An aircraft in distress always has the right-of-way over all other air traffic.", "A balloon always has right-of-way over an aircraft in distress.", "14 CFR §91.113(c) places an aircraft in distress at the absolute top of the hierarchy.", "14 CFR §91.113(c)", rowPyramidRect))
        addAll(tfPair("r_balloon", "A free balloon has right-of-way over gliders, airships, and powered airplanes.", "A glider has right-of-way over a free balloon because gliders lack engines.", "Balloons are the least maneuverable aircraft, so they rank above gliders, airships, and powered aircraft.", "14 CFR §91.113(d)", rowPyramidRect))
        addAll(tfPair("r_glider", "A glider has right-of-way over an airship and over a powered airplane.", "A powered airplane towing a banner has right-of-way over a glider.", "Order: Distress → Balloon → Glider → Towing/Refueling → Airship → Powered.", "14 CFR §91.113(d)", rowPyramidRect))
        addAll(tfPair("r_tow", "An aircraft towing or refueling another aircraft has right-of-way over other engine-driven aircraft.", "A single-engine Cessna has right-of-way over a tow plane pulling a glider.", "Towing and refueling operations are restricted in maneuverability and take priority over solo powered aircraft.", "14 CFR §91.113(d)", rowPyramidRect))
        addAll(tfPair("r_converge", "When two airplanes of the same category converge at the same altitude, the aircraft to the other's RIGHT has the right-of-way.", "When two airplanes converge at the same altitude, the aircraft to the other's LEFT has the right-of-way.", "Give way to traffic on your right — just like an uncontrolled road intersection.", "14 CFR §91.113(d)", rowEncountersRect))
        addAll(tfPair("r_headon", "When two aircraft approach each other head-on, both pilots must alter course to the RIGHT.", "When approaching head-on, the faster aircraft climbs while the slower aircraft turns left.", "Both pilots turn right so they pass safely left-wing to left-wing.", "14 CFR §91.113(e)", rowEncountersRect))
        addAll(tfPair("r_overtake", "An overtaking aircraft must pass well clear to the RIGHT of the aircraft being overtaken.", "An overtaking aircraft has the right-of-way and may pass tightly on the left.", "The aircraft being overtaken keeps the right-of-way; pass well clear on the right.", "14 CFR §91.113(f)", rowEncountersRect))
        addAll(tfPair("r_landing", "When two aircraft are approaching to land, the aircraft at the LOWER altitude has the right-of-way.", "When two aircraft are on final approach, the HIGHER aircraft always has the right-of-way.", "The lower aircraft has priority — however, pilots may never abuse this rule to cut in front of another aircraft on final.", "14 CFR §91.113(g)", rowFooterRect))
    }

    private val suaTopRect = NormalizedRect(0.06f, 0.16f, 0.94f, 0.60f)
    private val suaMidRect = NormalizedRect(0.06f, 0.60f, 0.94f, 0.80f)
    private val suaCfaRect = NormalizedRect(0.06f, 0.84f, 0.94f, 0.96f)

    private val specialUseQuestions: List<ChartTrueFalseQuestion> = buildList {
        addAll(tfPair("u_prohibited", "Prohibited Areas (P) forbid all unauthorized flight at all times for security or national welfare.", "VFR pilots may freely fly through a Prohibited Area (P) as long as they squawk 1200.", "Prohibited Areas are depicted with blue hash marks and are completely off-limits without special authorization.", "AIM 3-4-2", suaTopRect))
        addAll(tfPair("u_restricted", "You must obtain permission from the controlling agency before entering an ACTIVE ('hot') Restricted Area.", "Restricted Areas may be transited freely anytime during daylight VFR without calling ATC.", "Active Restricted Areas contain hazardous operations like artillery firing or missiles — stay out unless cleared!", "AIM 3-4-3", suaTopRect))
        addAll(tfPair("u_warning", "Warning Areas (W) generally begin 3 NM offshore in international airspace and denote non-regulatory hazards.", "Warning Areas are always located strictly inland over congested cities.", "The U.S. cannot restrict international airspace, so Warning Areas warn pilots of hazardous military activity offshore.", "AIM 3-4-4", suaTopRect))
        addAll(tfPair("u_moa", "VFR pilots may legally fly through an active Military Operations Area (MOA) without a clearance, though extreme caution is advised.", "VFR pilots are strictly prohibited from entering an active MOA without an IFR clearance.", "Contact FSS or ATC to check active status, keep your lights on, and maintain a sharp lookout for fast jets.", "AIM 3-4-5", suaMidRect))
        addAll(tfPair("u_alert", "Alert Areas (A) are shaded in magenta to warn pilots of high volumes of flight training or unusual aerial activity.", "Alert Areas require an explicit ATC clearance before entering.", "Alert Areas have no clearance requirement, but all pilots share heightened see-and-avoid responsibility.", "AIM 3-4-6", suaMidRect))
        addAll(tfPair("u_cfa", "Controlled Firing Areas (CFAs) are NOT depicted on sectional charts because ground spotters halt firing when aircraft approach.", "Controlled Firing Areas appear as thick solid red rings on every VFR sectional chart.", "CFAs stay invisible on charts because radar or ground spotters suspend activity before any aircraft enters.", "AIM 3-4-7", suaCfaRect))
        addAll(tfPair("u_tfr", "Temporary Flight Restrictions (TFRs) are published via NOTAM and must be checked before every flight.", "TFRs are permanent airspaces printed in blue on sectionals and never change between chart editions.", "TFRs appear suddenly for VIP movement, wildfires, stadiums, and disasters — always check NOTAMs!", "14 CFR §91.137–145", suaMidRect))
        addAll(tfPair("u_colors", "On a sectional chart, Prohibited, Restricted, and Warning Areas use BLUE hash-marked boundaries.", "On a sectional chart, MOAs and Alert Areas use BLUE hash-marked boundaries.", "Remember: Blue = P / R / W · Magenta = MOA / Alert Area.", "PHAK Ch. 16", suaTopRect))
    }

    private val wxGridRect = NormalizedRect(0.06f, 0.24f, 0.94f, 0.82f)
    private val wxFootRect = NormalizedRect(0.06f, 0.84f, 0.94f, 0.96f)

    private val wxMinimumsQuestions: List<ChartTrueFalseQuestion> = buildList {
        addAll(tfPair("w_class_b", "Inside Class B airspace, basic VFR weather minimums are 3 SM visibility and Clear of Clouds.", "Inside Class B airspace, VFR pilots must stay 500 ft below, 1,000 ft above, and 2,000 ft horizontal from clouds.", "ATC separates all aircraft inside Class B, so only 3 SM and Clear of Clouds is required.", "14 CFR §91.155", wxGridRect))
        addAll(tfPair("w_class_cd", "Both Class C and Class D airspace use 3 SM visibility and 3-152s cloud clearances (500↓ 1,000↑ 2,000↔).", "Class D airspace only requires 1 SM visibility and Clear of Clouds during the day.", "Class C, D, and E below 10,000' MSL all share 3 SM and 500' below / 1,000' above / 2,000' horizontal.", "14 CFR §91.155", wxGridRect))
        addAll(tfPair("w_e_high", "At or above 10,000 ft MSL in Class E airspace, VFR requires 5 SM visibility and 1,000↓ / 1,000↑ / 1 SM↔.", "At or above 10,000 ft MSL in Class E, VFR minimums remain 3 SM visibility and 3-152s.", "Higher speeds above 10,000' MSL require extra time to see and avoid: remember '5-111'.", "14 CFR §91.155", wxGridRect))
        addAll(tfPair("w_g_day", "In Class G airspace during the day at or below 1,200 ft AGL, VFR requires 1 SM visibility and Clear of Clouds.", "In Class G airspace during the day at or below 1,200 ft AGL, VFR requires 5 SM visibility.", "Daytime low-altitude Class G is 1 SM and Clear of Clouds.", "14 CFR §91.155", wxGridRect))
        addAll(tfPair("w_g_night", "In Class G airspace at night at or below 1,200 ft AGL, VFR increases to 3 SM and 3-152s cloud clearances.", "Class G weather minimums are identical day and night at or below 1,200 ft AGL.", "Nighttime reduces visual cues, so Class G jumps to 3-152s (exception: staying within ½ NM of runway in pattern needs 1 SM CoC).", "14 CFR §91.155", wxGridRect))
        addAll(tfPair("w_svfr_day", "Daytime Special VFR inside controlled airspace requires ATC clearance, 1 SM visibility, and remaining Clear of Clouds.", "Daytime Special VFR requires 3 SM visibility and staying 1,000 ft above clouds.", "Under 14 CFR §91.157, daytime SVFR requires 1 SM flight visibility and Clear of Clouds (unless airport prohibits SVFR).", "14 CFR §91.157", wxFootRect))
        addAll(tfPair("w_svfr_night", "To fly Special VFR at night, the pilot must hold an instrument rating and the aircraft must be IFR equipped.", "Any student or Private Pilot may fly Special VFR at night without an instrument rating.", "Night SVFR carries much higher spatial disorientation risk, so IR pilot + IFR airplane are mandatory.", "14 CFR §91.157", wxFootRect))
        addAll(tfPair("w_class_a", "No VFR flight visibility minimums exist for Class A airspace because VFR flight is prohibited there.", "Inside Class A airspace, VFR pilots may fly whenever visibility exceeds 5 SM.", "Class A (18,000' MSL to FL600) is strictly IFR-only.", "14 CFR §91.135", wxGridRect))
    }

    private val rmTopRect = NormalizedRect(0.18f, 0.17f, 0.82f, 0.53f)
    private val rmBeaconsRect = NormalizedRect(0.06f, 0.58f, 0.94f, 0.80f)
    private val rmFooterRect = NormalizedRect(0.06f, 0.84f, 0.94f, 0.96f)

    private val runwayMarkingsQuestions: List<ChartTrueFalseQuestion> = buildList {
        addAll(tfPair("m_chevron", "Yellow chevrons at the end of a runway mark a blast pad or stopway that may NOT be used for taxi, takeoff, or landing.", "Yellow chevrons mark a displaced threshold where takeoff and taxi are allowed.", "Yellow chevrons are non-load-bearing; white arrows mark displaced thresholds.", "AIM 2-3-3", rmTopRect))
        addAll(tfPair("m_beacon_civ", "A civilian land airport's rotating beacon alternates white and green flashes.", "A civilian land airport's rotating beacon alternates two white flashes and one green flash.", "W+G = Civilian Land. W+W+G = Military. W+Y = Water. W+G+Y = Heliport.", "AIM 2-1-9", rmBeaconsRect))
        addAll(tfPair("m_beacon_mil", "A rotating beacon flashing white-white-green identifies a military airport.", "A rotating beacon flashing white-white-green identifies a civilian seaplane base.", "Two quick white flashes followed by green always identify a military field.", "AIM 2-1-9", rmBeaconsRect))
        addAll(tfPair("m_beacon_day", "If a rotating beacon is running during daylight in a Class B, C, D, or E surface area, it warns that weather is below basic VFR minimums.", "A rotating beacon operating during the day always means the airport is closed for construction.", "Daylight beacon alerts pilots to ceiling < 1,000 ft and/or ground visibility < 3 SM.", "AIM 2-1-9", rmBeaconsRect))
        addAll(tfPair("m_edge_taxi", "Standard taxiway edge lights are BLUE, while runway edge lights are WHITE (turning amber near the far end).", "Standard taxiway edge lights are WHITE, while runway edge lights are BLUE.", "Remember: 'Blue leads to the runway.'", "AIM 2-1-4 / 2-1-10", rmFooterRect))
        addAll(tfPair("m_amber", "On instrument runways, runway edge lights turn amber/yellow for the last 2,000 ft (or half the runway length, whichever is less).", "Amber runway edge lights mark the first 500 ft of the approach end where landing is prohibited.", "Amber lights warn landing and departing pilots they are nearing the far end of the runway.", "AIM 2-1-4", rmFooterRect))
        addAll(tfPair("m_pcl", "On pilot-controlled lighting (PCL), 7 microphone clicks within 5 seconds set runway lights to HIGH intensity.", "On pilot-controlled lighting (PCL), 3 microphone clicks set runway lights to HIGH intensity.", "3 clicks = LOW · 5 clicks = MEDIUM · 7 clicks = HIGH (lights remain on for 15 minutes).", "AIM 2-1-8", rmFooterRect))
        addAll(tfPair("m_precision", "Precision instrument runways add touchdown zone markings and side stripes beyond what non-precision runways require.", "A basic visual VFR runway requires touchdown zone markings and side stripes.", "Basic VFR = centerline + numbers; Non-precision adds threshold + aiming point; Precision adds TDZ + side stripes.", "AIM 2-3-3", rmTopRect))
    }
}
