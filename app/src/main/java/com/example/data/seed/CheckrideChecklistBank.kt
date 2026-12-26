package com.example.data.seed

data class CheckrideChecklistItem(
    val id: String,
    val area: String,
    val acsRef: String,
    val title: String,
    val detail: String,
)

data class CheatSheetEntry(
    val id: String,
    val tag: String,
    val title: String,
    val citation: String,
    val lines: List<String>,
)

object CheckrideChecklistBank {
    val areas: List<String> = listOf(
        "I · Preflight Prep",
        "II · Preflight Procedures",
        "III · Airport Ops",
        "IV · Takeoffs & Landings",
        "VI · Navigation",
        "VII · Slow Flight & Stalls",
        "IX · Emergency Ops",
    )

    val items: List<CheckrideChecklistItem> = listOf(
        CheckrideChecklistItem(
            id = "acs_i_a1",
            area = "I · Preflight Prep",
            acsRef = "PA.I.A",
            title = "Privileges, currency & flight review",
            detail = "90-day day/night passenger currency, 24-mo flight review, pro-rata expense sharing, medical/BasicMed.",
        ),
        CheckrideChecklistItem(
            id = "acs_i_b1",
            area = "I · Preflight Prep",
            acsRef = "PA.I.B",
            title = "ARROW, AVIATE & inop equipment",
            detail = "Required docs, ATOMATOFLAMES/FLAPS, §91.213(d) deferral steps, KOEL, AD compliance.",
        ),
        CheckrideChecklistItem(
            id = "acs_i_c1",
            area = "I · Preflight Prep",
            acsRef = "PA.I.C",
            title = "Weather products & go/no-go",
            detail = "METAR/TAF, Prog charts, AIRMET S-T-Z (G-AIRMETs), SIGMETs, PIREPs, fog, icing, thunderstorms, mountain wave.",
        ),
        CheckrideChecklistItem(
            id = "acs_i_d1",
            area = "I · Preflight Prep",
            acsRef = "PA.I.D",
            title = "Cross-country nav log & fuel reserves",
            detail = "NWKRAFT, sectional chart symbols, TVMDC headings, 30/45 min VFR fuel reserves, odd/even + 500.",
        ),
        CheckrideChecklistItem(
            id = "acs_i_e1",
            area = "I · Preflight Prep",
            acsRef = "PA.I.E",
            title = "National Airspace & VFR weather mins",
            detail = "Class A–G entry/equipment/radio rules, 3-152s & 5-111 cloud clearances, SUA (P/R/W/MOA), SVFR.",
        ),
        CheckrideChecklistItem(
            id = "acs_i_f1",
            area = "I · Preflight Prep",
            acsRef = "PA.I.F",
            title = "Performance & Weight & Balance",
            detail = "Pressure/Density altitude, takeoff/landing roll charts, CG moment formula, aft vs forward CG.",
        ),
        CheckrideChecklistItem(
            id = "acs_i_g1",
            area = "I · Preflight Prep",
            acsRef = "PA.I.G",
            title = "Aircraft systems & pitot-static",
            detail = "Engine, magnetos, carb ice, electrical, fuel, hydraulic brakes, pitot/static & compass errors.",
        ),
        CheckrideChecklistItem(
            id = "acs_i_h1",
            area = "I · Preflight Prep",
            acsRef = "PA.I.H",
            title = "Human factors, IMSAFE & oxygen",
            detail = "PAVE, 5 hazardous attitudes & antidotes, hypoxia, §91.211 oxygen rules, SCUBA & alcohol limits.",
        ),
        CheckrideChecklistItem(
            id = "acs_ii_a1",
            area = "II · Preflight Procedures",
            acsRef = "PA.II.A",
            title = "Preflight inspection & taxi safety",
            detail = "Walkaround checks, fuel sampling, brake check, airport signs/markings, hold-short readbacks.",
        ),
        CheckrideChecklistItem(
            id = "acs_iii_a1",
            area = "III · Airport Ops",
            acsRef = "PA.III.A",
            title = "Radio comms & light gun signals",
            detail = "CTAF 5 W's, Class B/C/D calls, Flight Following, lost-comms squawk 7600 & light gun meanings.",
        ),
        CheckrideChecklistItem(
            id = "acs_iii_b1",
            area = "III · Airport Ops",
            acsRef = "PA.III.B",
            title = "Traffic pattern entries & spacing",
            detail = "45° midfield downwind entry, TPA, right vs left patterns, wake turbulence avoidance.",
        ),
        CheckrideChecklistItem(
            id = "acs_iv_a1",
            area = "IV · Takeoffs & Landings",
            acsRef = "PA.IV.A",
            title = "Normal, crosswind, short & soft field",
            detail = "Sideslip crosswind correction, VX vs VY, stabilized final, go-around readiness.",
        ),
        CheckrideChecklistItem(
            id = "acs_vi_a1",
            area = "VI · Navigation",
            acsRef = "PA.VI.A",
            title = "Pilotage, DR, VOR & lost procedures",
            detail = "Checkpoints, time/fuel estimates, VOR radial tracking, 4 C's diversion workflow.",
        ),
        CheckrideChecklistItem(
            id = "acs_vii_a1",
            area = "VII · Slow Flight & Stalls",
            acsRef = "PA.VII.A",
            title = "Power-off/on stalls & spin awareness",
            detail = "Critical AOA, left-turning tendencies, PARE spin recovery, coordinated steep turns (45°).",
        ),
        CheckrideChecklistItem(
            id = "acs_ix_a1",
            area = "IX · Emergency Ops",
            acsRef = "PA.IX.A",
            title = "Engine failure, fire & inadvertent IMC",
            detail = "ABCDE glide flow, field selection, fire/electrical shedding, calm 180° turn out of clouds.",
        ),
    )

    val cheatSheet: List<CheatSheetEntry> = listOf(
        CheatSheetEntry(
            id = "cs_tomato",
            tag = "DAY VFR",
            title = "ATOMATOFLAMES + FLAPS",
            citation = "14 CFR §91.205 / §91.207",
            lines = listOf(
                "A-T-O-M-A-T-O: Airspeed · Tach · Oil press · Manifold press (alt. eng.) · Altimeter · Temp (liq.-cooled) · Oil temp (air-cooled)",
                "F-L-A-M-E-S: Fuel gauge · Landing gear pos. (retract.) · Anti-collision* · Mag compass · ELT (§91.207) · Seatbelts**",
                "Night add FLAPS: Fuses · Landing light (hire) · Anti-collision · Position · Source (elec)",
                "*Day anti-collision: cert. post–Mar 11, 1996. **Shoulder harnesses: front post–Jul 18, 1978; all post–Dec 12, 1986.",
            ),
        ),
        CheatSheetEntry(
            id = "cs_wx_mins",
            tag = "VFR MINS",
            title = "Airspace Weather Minimums",
            citation = "14 CFR §91.155",
            lines = listOf(
                "Class B: 3 SM & Clear of Clouds (explicit clearance required)",
                "Class C / D / E (<10,000 MSL): 3 SM · 500 below · 1,000 above · 2,000 horiz",
                "Class E / G (≥10,000 MSL): 5 SM · 1,000 below · 1,000 above · 1 SM horiz",
                "Class G (day ≤1,200 AGL): 1 SM & Clear of Clouds; (>1,200 AGL <10k MSL): 1-152s",
                "Class G (night ≤1,200 AGL): 3-152s (1 SM CoC within ½ NM in pattern)",
            ),
        ),
        CheatSheetEntry(
            id = "cs_light_gun",
            tag = "LIGHT GUN",
            title = "Tower Light Gun Signals",
            citation = "14 CFR §91.125",
            lines = listOf(
                "AIR: SG Land · FG Return to land · SR Give way/circle · FR Unsafe",
                "GND: SG Takeoff · FG Taxi · SR Stop · FR Clear rwy · FW Return to start",
                "Alternating Red / Green: Exercise extreme caution",
            ),
        ),
        CheatSheetEntry(
            id = "cs_cruise",
            tag = "91.159",
            title = "VFR Cruising Altitudes (>3,000 AGL)",
            citation = "14 CFR §91.159",
            lines = listOf(
                "East (MC 000°–179°): ODD + 500 ft (3,500 · 5,500 · 7,500)",
                "West (MC 180°–359°): EVEN + 500 ft (4,500 · 6,500 · 8,500)",
                "Remember: Based on Magnetic Course, not Magnetic Heading",
            ),
        ),
        CheatSheetEntry(
            id = "cs_oxygen",
            tag = "OXYGEN",
            title = "Supplemental Oxygen (§91.211)",
            citation = "14 CFR §91.211",
            lines = listOf(
                "Above 12,500–14,000 ft MSL (> 30 min): Required flight crew",
                "Above 14,000 ft MSL: Crew at ALL times",
                "Above 15,000 ft MSL: Must be PROVIDED to every occupant",
            ),
        ),
        CheatSheetEntry(
            id = "cs_adm",
            tag = "ADM",
            title = "IMSAFE · PAVE · NWKRAFT",
            citation = "PHAK Ch. 2 / §91.103",
            lines = listOf(
                "IMSAFE: Illness · Medication · Stress · Alcohol · Fatigue · Emotion",
                "PAVE: Pilot · Aircraft · enVironment · External pressures",
                "NWKRAFT: NOTAMs · Wx · Known delays · Rwy lengths · Alt · Fuel · TO/LDG dist",
            ),
        ),
        CheatSheetEntry(
            id = "cs_emg",
            tag = "EMERGENCY",
            title = "ABCDE · 4 C's · PARE · Squawks",
            citation = "AFH Ch. 5 / 18 · PHAK Ch. 16",
            lines = listOf(
                "Engine out: Airspeed (VG) · Best field · Checklist · Declare · Execute",
                "Lost VFR: Climb · Communicate · Confess · Comply",
                "Spin: Power idle · Ailerons neutral · Rudder opposite · Elevator fwd",
                "Squawks: 1200 VFR · 7500 Hijack · 7600 Lost Comms · 7700 Emergency",
            ),
        ),
    )
}
