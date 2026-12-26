package com.example.data.seed

data class OralQuestion(
    val prompt: String,
    val modelAnswer: String,
    val referenceTag: String,
    val followUpTrap: String,
)

data class OralScenario(
    val id: String,
    val title: String,
    val acsFocus: String,
    val briefing: String,
    val questions: List<OralQuestion>,
)

object OralPrepBank {
    val scenarios: List<OralScenario> = listOf(
        OralScenario(
            id = "oral_xc_airspace",
            title = "Cross-Country & Airspace Entry",
            acsFocus = "PA.I.D · PA.I.E",
            briefing = "You're planning a daytime VFR cross-country in a Skyhawk from a non-towered field through Class E, brushing a Class C outer shelf, and landing at a Class D airport beneath a Class B 30 NM veil.",
            questions = listOf(
                OralQuestion(
                    prompt = "1. What do you need before entering the Class C, Class D, and Class B airspace?",
                    modelAnswer = "Class D: two-way radio comms (ATC says your callsign). Class C: two-way radio comms + Mode C transponder + ADS-B Out. Class B: EXPLICIT ATC clearance ('Cleared into Class Bravo') + Mode C + ADS-B Out + Private Pilot cert (or endorsed student).",
                    referenceTag = "14 CFR §91.129–§91.131",
                    followUpTrap = "Trap: If ATC replies 'Aircraft calling, standby,' you have NOT established two-way comms and must remain outside Class C/D!",
                ),
                OralQuestion(
                    prompt = "2. Which VFR cruising altitude applies assuming a magnetic course of 085° at 5,000+ ft MSL?",
                    modelAnswer = "Odd thousands + 500 ft (e.g., 5,500 or 7,500 ft MSL) for magnetic courses 000°–179° above 3,000 ft AGL.",
                    referenceTag = "14 CFR §91.159",
                    followUpTrap = "Trap: It's based on MAGNETIC COURSE (ground track), not heading! If wind pushes a 085° heading onto a magnetic course west of 000° (e.g., 355°), it flips to even thousands + 500 ft.",
                ),
                OralQuestion(
                    prompt = "3. What fuel reserve must you plan for day vs. night VFR?",
                    modelAnswer = "Day VFR: destination + 30 minutes at normal cruise. Night VFR: destination + 45 minutes at normal cruise.",
                    referenceTag = "14 CFR §91.151",
                    followUpTrap = "Trap: DPEs love asking if you actually stop at 30 minutes or carry a higher personal minimum (e.g., 1 hour).",
                ),
            ),
        ),
        OralScenario(
            id = "oral_docs_inop",
            title = "Documents, Currency & Inop Equipment",
            acsFocus = "PA.I.A · PA.I.B",
            briefing = "Right before your checkride flight, you notice the landing light bulb is burned out and the aircraft's last 100-hour inspection was 98.5 hours ago. Your buddy offers to split the rental 50/50 if you fly him to his meeting.",
            questions = listOf(
                OralQuestion(
                    prompt = "1. Is the aircraft legal for daytime VFR with an inoperative landing light?",
                    modelAnswer = "Yes, if NOT operated for hire: under §91.213(d), landing light is not required by §91.205 for day VFR (only night for hire under FLAPS). Deactivate/pull breaker, placard INOP, and confirm with POH KOEL & ADs that it's safe.",
                    referenceTag = "14 CFR §91.213(d) & §91.205",
                    followUpTrap = "Trap: If the checkride happens in a rented school aircraft with a KOEL requiring a landing light, you still cannot fly it!",
                ),
                OralQuestion(
                    prompt = "2. Can you split the cost 50/50 to fly your friend strictly to his business meeting?",
                    modelAnswer = "No! Under §61.113(c), you must pay at least your pro-rata share AND you and your passenger must share a bona fide common purpose (going to the same event/reason).",
                    referenceTag = "14 CFR §61.113(c)",
                    followUpTrap = "Trap: Advertising flights on social media or 'holding out' is strictly prohibited for Private Pilots.",
                ),
                OralQuestion(
                    prompt = "3. Name the mandatory documents on board the aircraft (ARROW) and required pilot docs.",
                    modelAnswer = "Aircraft: Airworthiness, Registration, Radio license (intl), Operating limitations (POH), Weight & Balance. Pilot: Pilot certificate, Medical/BasicMed, Government photo ID.",
                    referenceTag = "14 CFR §91.203 / §61.3",
                    followUpTrap = "Trap: Check the Registration certificate expiration date — FAA registrations expire every 7 years!",
                ),
                OralQuestion(
                    prompt = "4. With 98.5 hours since the last 100-hour inspection, when is the next one due and can you go over?",
                    modelAnswer = "1.5 hours remain. A 100-hour inspection is required when carrying passengers for hire or giving flight instruction for hire in an aircraft provided by the instructor/school. It may be exceeded by up to 10 hours solely to fly to a maintenance shop, and any overrun is deducted from the next 100-hour interval.",
                    referenceTag = "14 CFR §91.409(b)",
                    followUpTrap = "Trap: A checkride flight itself is not 'for hire,' but your instructor flying with you earlier in a school-provided aircraft was — and the 10-hour overflow is NOT free bonus time!",
                ),
            ),
        ),
        OralScenario(
            id = "oral_weather_go",
            title = "Weather Brief & Personal Minimums",
            acsFocus = "PA.I.C · PA.I.H",
            briefing = "Forecast along your route shows surface temps of 18°C / dewpoint 15°C, scattered cumulonimbus developing in the afternoon, and AIRMET Tango valid across the ridge you plan to cross.",
            questions = listOf(
                OralQuestion(
                    prompt = "1. What does AIRMET Tango warn you about, and how does it differ from Sierra and Zulu?",
                    modelAnswer = "Tango warns of moderate turbulence, strong surface winds (≥ 30 kt), and low-level wind shear. Sierra = IFR / mountain obscuration. Zulu = icing & freezing levels. (CONUS text AIRMETs retired Jan 27, 2025 and were replaced by G-AIRMETs; text AIRMETs remain active in AK/HI.)",
                    referenceTag = "FAA-H-8083-28 / AIM 7-1-6",
                    followUpTrap = "Trap: Remember AIRMETs/G-AIRMETs cover hazards mainly affecting light GA aircraft; SIGMETs are hazardous to ALL aircraft!",
                ),
                OralQuestion(
                    prompt = "2. What three ingredients create thunderstorms, and how far do you stay from severe cells?",
                    modelAnswer = "Moisture, unstable lapse rate, and a lifting action. Stay at least 20 NM away from severe thunderstorms due to hail ejected under the anvil and microbursts.",
                    referenceTag = "AIM 7-1-27",
                    followUpTrap = "Trap: Never fly underneath a thunderstorm anvil or between two closely spaced red cells.",
                ),
            ),
        ),
        OralScenario(
            id = "oral_perf_wb",
            title = "Density Altitude, W&B & CG Limits",
            acsFocus = "PA.I.F",
            briefing = "Mid-summer afternoon, field elevation 3,800 ft MSL, temp 34°C, altimeter 29.75. You loaded 3 adults and heavy baggage right near the aft CG limit.",
            questions = listOf(
                OralQuestion(
                    prompt = "1. How do high density altitude and an aft CG affect takeoff, climb, and stall recovery?",
                    modelAnswer = "High DA reduces engine power, prop thrust, and wing lift → longer ground roll and poor climb. Aft CG lowers stall speed and improves cruise slightly, BUT sharply reduces longitudinal stability and makes spin recovery harder.",
                    referenceTag = "PHAK Ch. 10 & 11",
                    followUpTrap = "Trap: Double-check landing W&B too — fuel burn can push CG aft out of envelope by destination!",
                ),
                OralQuestion(
                    prompt = "2. What happens to maneuvering speed (VA) when aircraft weight drops?",
                    modelAnswer = "VA DECREASES as weight decreases. Lighter aircraft reach critical AOA at a lower airspeed before hitting structural G limits (approx rule: −1% VA for every 2% weight reduction).",
                    referenceTag = "PHAK Ch. 5",
                    followUpTrap = "Trap: VA only guarantees structural protection against FULL abrupt deflection of ONE control axis at a time.",
                ),
            ),
        ),
        OralScenario(
            id = "oral_airports_comms",
            title = "Traffic Patterns, Signs & Light Guns",
            acsFocus = "PA.III.A · PA.III.B",
            briefing = "Arriving at an unfamiliar airport with a part-time tower that closes at 2000Z. At 2015Z you verify wind favors Runway 27, and there is a large jet departing just ahead of you.",
            questions = listOf(
                OralQuestion(
                    prompt = "1. What changes when the Class D tower closes?",
                    modelAnswer = "Check the Chart Supplement: it usually reverts to Class E surface (if weather reporting & comms exist) or Class G. Switch to the CTAF frequency, check the segmented circle for pattern direction, and use PCL clicks if needed to light the runway.",
                    referenceTag = "AIM 4-1-9",
                    followUpTrap = "Trap: Some airports keep right-hand traffic on specific runways even when the tower closes!",
                ),
                OralQuestion(
                    prompt = "2. How do you avoid wake turbulence behind the departing jet?",
                    modelAnswer = "Plan to rotate PRIOR to the jet's rotation point and stay ABOVE its climb path, or turn upwind early if safe/cleared. Remember vortices are strongest when the jet is heavy, clean, and slow.",
                    referenceTag = "AIM 7-4-6",
                    followUpTrap = "Trap: A light quartering tailwind of 3–5 kt can hold vortices right over the touchdown zone!",
                ),
            ),
        ),
        OralScenario(
            id = "oral_systems_emg",
            title = "Systems, Stalls & Emergencies",
            acsFocus = "PA.I.G · PA.IX.A",
            briefing = "During cruise your ammeter shows a steady −15 amp discharge and the low-voltage light comes on. Twenty minutes later the sky darkens and weather ahead deteriorates.",
            questions = listOf(
                OralQuestion(
                    prompt = "1. Will the engine quit when the battery completely dies?",
                    modelAnswer = "No! Standard piston aircraft use self-contained, engine-driven magnetos that keep firing spark plugs with zero electrical power. Shed non-essential loads to preserve your radios, transponder, and flaps.",
                    referenceTag = "PHAK Ch. 7",
                    followUpTrap = "Trap: Remember on a G1000 or electric-fuel-pump airplane, know how long the standby battery lasts!",
                ),
                OralQuestion(
                    prompt = "2. If you inadvertently enter a spin, walk through the recovery steps (PARE).",
                    modelAnswer = "Power idle, Ailerons neutral, Rudder full opposite the spin rotation, Elevator briskly forward to break the stall. Once rotation stops, neutralize rudder immediately and smoothly pull out of the dive.",
                    referenceTag = "AFH Ch. 5",
                    followUpTrap = "Trap: Using opposite aileron in a spin can actually flatten or worsen the spin!",
                ),
            ),
        ),
    )
}
