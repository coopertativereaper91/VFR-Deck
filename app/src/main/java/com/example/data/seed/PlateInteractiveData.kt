package com.example.data.seed

enum class PlateSection(val label: String) {
    BRIEFING("Header"),
    PLAN("Chart"),
    PROFILE("Detail"),
    MINIMUMS("Rules"),
}

data class NormalizedRect(
    val left: Float,
    val top: Float,
    val right: Float,
    val bottom: Float,
) {
    fun contains(nx: Float, ny: Float, pad: Float = 0.03f): Boolean =
        nx in (left - pad)..(right + pad) && ny in (top - pad)..(bottom + pad)

    val centerX: Float get() = (left + right) / 2f
    val centerY: Float get() = (top + bottom) / 2f
}

data class PlateExploreItem(
    val id: String,
    val section: PlateSection,
    val title: String,
    val detail: String,
    val faaTip: String,
    val rect: NormalizedRect,
)

data class ChartTrueFalseQuestion(
    val id: String,
    val statement: String,
    val isTrue: Boolean,
    val explanation: String,
    val referenceTag: String,
    val relatedRect: NormalizedRect? = null,
    val conceptId: String = id,
)

data class BriefStep(
    val id: String,
    val label: String,
    val questionPrompt: String,
    val readbackValue: String,
    val note: String,
    val section: PlateSection,
    val rect: NormalizedRect,
)

object PlateInteractiveData {

    fun sectionRect(section: PlateSection): NormalizedRect = when (section) {
        PlateSection.BRIEFING -> NormalizedRect(0.04f, 0.04f, 0.96f, 0.14f)
        PlateSection.PLAN -> NormalizedRect(0.04f, 0.14f, 0.96f, 0.56f)
        PlateSection.PROFILE -> NormalizedRect(0.04f, 0.56f, 0.96f, 0.84f)
        PlateSection.MINIMUMS -> NormalizedRect(0.04f, 0.84f, 0.96f, 0.96f)
    }

    fun sectionAt(nx: Float, ny: Float): PlateSection = when {
        ny < 0.14f -> PlateSection.BRIEFING
        ny < 0.56f -> PlateSection.PLAN
        ny < 0.84f -> PlateSection.PROFILE
        else -> PlateSection.MINIMUMS
    }

    fun exploreItems(plate: ProcedurePlate): List<PlateExploreItem> = when (plate.id) {
        "vfr_airspace_cake" -> listOf(
            PlateExploreItem("ex_a1", PlateSection.BRIEFING, "Class A Floor & IFR Only", "FL180 (18,000' MSL) to FL600. No VFR flight permitted.", "Set altimeter to 29.92 inHg at FL180.", NormalizedRect(0.06f, 0.14f, 0.94f, 0.25f)),
            PlateExploreItem("ex_a2", PlateSection.PLAN, "Class B Inverted Cake", "Explicit ATC clearance + Mode C + ADS-B Out required. 3 SM & Clear of Clouds.", "Mode C veil extends 30 NM around primary Class B airport.", NormalizedRect(0.32f, 0.28f, 0.68f, 0.58f)),
            PlateExploreItem("ex_a3", PlateSection.PROFILE, "Class C & D Shelves", "Two-way radio communication established before entry. 3-152s cloud clearances.", "ATC must state your callsign — 'standby' is NOT entry!", NormalizedRect(0.24f, 0.56f, 0.76f, 0.76f)),
            PlateExploreItem("ex_a4", PlateSection.MINIMUMS, "Class E & G Weather Strip", "E<10k: 3-152s · E≥10k: 5-111 · G day ≤1,200 AGL: 1 SM & Clear of Clouds.", "Always check night vs day minimums in Class G.", NormalizedRect(0.06f, 0.84f, 0.94f, 0.95f)),
        )
        "vfr_sectional_nav" -> listOf(
            PlateExploreItem("ex_s1", PlateSection.PLAN, "MEF 4² Quadrangle", "Maximum Elevation Figure = 4,200 ft MSL (highest obstacle/terrain rounded up + buffer).", "Do not confuse with IFR MEA!", NormalizedRect(0.08f, 0.18f, 0.36f, 0.38f)),
            PlateExploreItem("ex_s2", PlateSection.PLAN, "Class D [27] Symbol", "Blue airport with dashed ring. Ceiling extends up to and including 2,700 ft MSL.", "Contact tower before entering the dashed blue circle.", NormalizedRect(0.42f, 0.38f, 0.72f, 0.62f)),
            PlateExploreItem("ex_s3", PlateSection.PROFILE, "VOR Compass Rose", "0° points to magnetic north; decode freq & Morse in blue box.", "1° latitude along tick lines = 60 NM.", NormalizedRect(0.10f, 0.62f, 0.44f, 0.84f)),
            PlateExploreItem("ex_s4", PlateSection.MINIMUMS, "Chart Scale & Color Key", "1:500,000 (~6.86 NM/inch). Blue = towered · Magenta = non-towered.", "Solid magenta line = 30 NM Mode C veil.", NormalizedRect(0.06f, 0.84f, 0.94f, 0.95f)),
        )
        "vfr_traffic_pattern" -> listOf(
            PlateExploreItem("ex_p1", PlateSection.PLAN, "45° Downwind Entry", "Enter midfield downwind at 45° angle at TPA (1,000' AGL).", "Maximize see-and-avoid separation.", NormalizedRect(0.28f, 0.62f, 0.62f, 0.80f)),
            PlateExploreItem("ex_p2", PlateSection.PLAN, "Downwind & Base Legs", "Parallel opposite runway heading ½–1 NM out; run pre-landing checklist abeam numbers.", "Keep bank ≤ 30° turning base-to-final.", NormalizedRect(0.20f, 0.34f, 0.88f, 0.66f)),
            PlateExploreItem("ex_p3", PlateSection.PROFILE, "Runway 27 & Segmented Circle", "L-marker shows traffic direction from the air; verify wind sock!", "All turns LEFT unless right traffic is specified.", NormalizedRect(0.24f, 0.16f, 0.76f, 0.42f)),
            PlateExploreItem("ex_p4", PlateSection.MINIMUMS, "CTAF Self-Announcements", "10 NM out, 45° entry, downwind, base, final, clear of runway.", "Start AND end every call with airport name.", NormalizedRect(0.06f, 0.84f, 0.94f, 0.95f)),
        )
        "vfr_right_of_way" -> listOf(
            PlateExploreItem("ex_rw1", PlateSection.PLAN, "Distress & Balloon Priority", "1) Distress always #1. 2) Balloon beats glider, towing/refueling, airship, and powered aircraft.", "Least maneuverable wins!", NormalizedRect(0.06f, 0.16f, 0.94f, 0.68f)),
            PlateExploreItem("ex_rw2", PlateSection.PROFILE, "Converging / Head-On / Overtake", "Converging: yield to RIGHT. Head-on: both RIGHT. Overtaking: pass on RIGHT.", "Landing: lower aircraft wins.", NormalizedRect(0.06f, 0.71f, 0.94f, 0.84f)),
            PlateExploreItem("ex_rw3", PlateSection.MINIMUMS, "See-and-Avoid Duty", "Right-of-way never excuses failing to keep a vigilant lookout.", "Never cut off another aircraft on final.", NormalizedRect(0.06f, 0.87f, 0.94f, 0.96f)),
        )
        "vfr_special_use" -> listOf(
            PlateExploreItem("ex_su1", PlateSection.PLAN, "Blue Hash SUA (P / R / W)", "Prohibited = no unauthorized flight. Restricted = clearance if active. Warning = offshore (>3 NM).", "Check sectional margin freqs!", NormalizedRect(0.06f, 0.16f, 0.94f, 0.60f)),
            PlateExploreItem("ex_su2", PlateSection.PROFILE, "Magenta Hash SUA (MOA / Alert)", "MOAs & Alert Areas permit VFR flight — watch for high-speed jets & students.", "Turn on landing lights for visibility.", NormalizedRect(0.06f, 0.60f, 0.94f, 0.80f)),
            PlateExploreItem("ex_su3", PlateSection.MINIMUMS, "Controlled Firing Area (CFA)", "NOT depicted on sectionals because ground spotters stop firing for aircraft.", "Always check TFR NOTAMs!", NormalizedRect(0.06f, 0.84f, 0.94f, 0.96f)),
        )
        "vfr_wx_minimums" -> listOf(
            PlateExploreItem("ex_wm1", PlateSection.PLAN, "Controlled Airspace Matrix", "B: 3 CoC · C/D/E<10k: 3-152s · E≥10k: 5-111 · A: IFR only.", "Memory hook: 3-152s below 10k.", NormalizedRect(0.06f, 0.24f, 0.94f, 0.66f)),
            PlateExploreItem("ex_wm2", PlateSection.PROFILE, "Uncontrolled Class G", "Day ≤1,200' AGL: 1 SM CoC · Night ≤1,200' AGL: 3-152s.", "Traffic pattern exception: ½ NM.", NormalizedRect(0.06f, 0.66f, 0.94f, 0.82f)),
            PlateExploreItem("ex_wm3", PlateSection.MINIMUMS, "Special VFR (§91.157)", "Day SVFR: 1 SM CoC w/ ATC. Night SVFR: IR pilot & IFR airplane required.", "Never at 'NO SVFR' hubs.", NormalizedRect(0.06f, 0.84f, 0.94f, 0.96f)),
        )
        "vfr_runway_markings" -> listOf(
            PlateExploreItem("ex_rm1", PlateSection.PLAN, "Blast Pads & Thresholds", "Yellow chevrons = NO taxi/T/O/landing. White arrows = displaced threshold (T/O ok, no touchdown).", "AIM 2-3-3", NormalizedRect(0.18f, 0.17f, 0.82f, 0.53f)),
            PlateExploreItem("ex_rm2", PlateSection.PROFILE, "Rotating Beacon Colors", "W+G Civil · W+W+G Military · W+Y Water · W+G+Y Heliport · Day beacon = < VFR!", "Double white flash = Military.", NormalizedRect(0.06f, 0.58f, 0.94f, 0.80f)),
            PlateExploreItem("ex_rm3", PlateSection.MINIMUMS, "Edge Lights & PCL 3-5-7", "Taxiway = BLUE · Runway = WHITE (Amber last 2,000'). PCL: 3/5/7 clicks in 5 sec.", "Lights stay on 15 min.", NormalizedRect(0.06f, 0.84f, 0.94f, 0.96f)),
        )
        else -> listOf(
            PlateExploreItem("ex_g1", PlateSection.BRIEFING, "Header & Reference Rule", plate.frequencyLine, plate.courseLine, sectionRect(PlateSection.BRIEFING)),
            PlateExploreItem("ex_g2", PlateSection.PLAN, "Primary Chart Area", plate.summary, "Study the visual zones and check color conventions.", sectionRect(PlateSection.PLAN)),
            PlateExploreItem("ex_g3", PlateSection.PROFILE, "Key Details & Band", plate.minimumsLine, plate.missedLine, sectionRect(PlateSection.PROFILE)),
            PlateExploreItem("ex_g4", PlateSection.MINIMUMS, "Checkride Takeaway", plate.missedLine, "Verify regulations against 14 CFR / AIM.", sectionRect(PlateSection.MINIMUMS)),
        )
    }

    fun trueFalseQuestions(plate: ProcedurePlate): List<ChartTrueFalseQuestion> =
        PlateTrueFalseBank.questionsFor(plate)

    fun buildTrueFalseSession(plate: ProcedurePlate, maxQuestions: Int = 10): List<ChartTrueFalseQuestion> =
        PlateTrueFalseBank.buildSession(plate, maxQuestions)

    fun briefSteps(plate: ProcedurePlate): List<BriefStep> = listOf(
        BriefStep("b1", "Frequencies & ATIS", "Confirm your primary comms & weather frequency:", plate.frequencyLine, "Listen to ATIS/AWOS before calling ATC or entering pattern.", PlateSection.BRIEFING, sectionRect(PlateSection.BRIEFING)),
        BriefStep("b2", "Airspace & Rules", "Verify entry requirements and VFR cloud clearances:", plate.courseLine, "Check TFRs, NOTAMs, and SUA status before launch.", PlateSection.PLAN, sectionRect(PlateSection.PLAN)),
        BriefStep("b3", "Minimums & Margins", "Review key visual cues / minimums:", plate.minimumsLine, "Apply personal minimums above legal FAA floors.", PlateSection.PROFILE, sectionRect(PlateSection.PROFILE)),
        BriefStep("b4", "Out / Contingency", "Plan your exit, go-around, or lost-comms response:", plate.missedLine, "Always have a plan B before entering busy airspace.", PlateSection.MINIMUMS, sectionRect(PlateSection.MINIMUMS)),
    )
}
