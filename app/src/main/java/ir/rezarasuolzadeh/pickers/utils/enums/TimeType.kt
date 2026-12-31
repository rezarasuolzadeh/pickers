package ir.rezarasuolzadeh.pickers.utils.enums

/** Provides both labels for each half of the day. */
enum class TimeType(
    val persianTitle: String,
    val englishTitle: String
) {
    AM(persianTitle = "ق.ظ", englishTitle = "AM"),
    PM(persianTitle = "ب.ظ", englishTitle = "PM")
}
