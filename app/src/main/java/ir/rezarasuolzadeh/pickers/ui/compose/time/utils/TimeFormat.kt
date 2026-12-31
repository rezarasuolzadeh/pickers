package ir.rezarasuolzadeh.pickers.ui.compose.time.utils

import ir.rezarasuolzadeh.pickers.utils.enums.TimeOutputType
import ir.rezarasuolzadeh.pickers.utils.enums.TimeType

/** Waits for every visible wheel before joining the time fields. */
internal fun formatTime(
    hour: String,
    minute: String,
    second: String?,
    period: TimeType?,
    format: TimeOutputType?,
    separator: String
): String? {
    if (hour.isEmpty() || minute.isEmpty() || second == "") return null
    val suffix = if (format == TimeOutputType.PERSIAN) period?.persianTitle else period?.englishTitle
    return listOfNotNull(hour, minute, second, suffix).joinToString(separator)
}
