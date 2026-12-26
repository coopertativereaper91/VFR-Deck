package com.example.data.seed

enum class IfrCategory(
    val id: String,
    val title: String,
    val shortTitle: String,
    val subtitle: String,
    val code: String,
    val refTag: String,
    val versionTag: String,
    val sizeKb: Int,
) {
    REGULATIONS(
        id = "regulations",
        title = "Airspace & Regulations",
        shortTitle = "Airspace",
        subtitle = "14 CFR 61/91, Class A–G VFR mins, currency, equipment",
        code = "FAR",
        refTag = "14 CFR 61/91",
        versionTag = "v2026.9",
        sizeKb = 440,
    ),
    INSTRUMENTS(
        id = "instruments",
        title = "Systems & Aerodynamics",
        shortTitle = "Systems",
        subtitle = "Lift, stalls, pitot-static, engine, carb ice, V-speeds",
        code = "SYS",
        refTag = "PHAK Ch. 4–8",
        versionTag = "v2026.9",
        sizeKb = 520,
    ),
    WEATHER(
        id = "weather",
        title = "Aviation Weather",
        shortTitle = "Weather",
        subtitle = "METAR/TAF, fronts, fog, thunderstorms, density alt",
        code = "WX",
        refTag = "FAA-H-8083-28",
        versionTag = "v2026.9",
        sizeKb = 480,
    ),
    NAVIGATION(
        id = "navigation",
        title = "Charts & Navigation",
        shortTitle = "Nav",
        subtitle = "Sectional symbols, pilotage, DR, VOR/GPS, magnetic",
        code = "NAV",
        refTag = "PHAK Ch. 16",
        versionTag = "v2026.9",
        sizeKb = 560,
    ),
    APPROACHES(
        id = "approaches",
        title = "Airports & Comms",
        shortTitle = "Airports",
        subtitle = "Traffic patterns, CTAF, signs, lights, wake turbulence",
        code = "APT",
        refTag = "AIM Ch. 4",
        versionTag = "v2026.9",
        sizeKb = 590,
    ),
    PLANNING(
        id = "planning",
        title = "Performance, W&B & ADM",
        shortTitle = "ADM",
        subtitle = "Weight & balance, cruise altitudes, IMSAFE, oxygen",
        code = "ADM",
        refTag = "PHAK Ch. 10/17",
        versionTag = "v2026.9",
        sizeKb = 410,
    );

    companion object {
        fun fromId(id: String): IfrCategory = entries.firstOrNull { it.id == id } ?: REGULATIONS
    }
}

object DiagramType {
    const val NONE = ""
    const val HOLDING_ENTRY = "pattern_entry"
    const val VOR_CDI = "vor_cdi"
    const val ILS_GLIDESLOPE = "airspace_classes"
    const val PITOT_STATIC = "pitot_static"
    const val COMPASS_ERRORS = "compass_errors"
    const val CRUISE_ALTITUDES = "cruise_altitudes"
}
