package ir.rezarasuolzadeh.pickers.utils.extensions

/** Uses the existing four-year rule for the picker calendar. */
internal fun Int.isLeapYear() = this % 4 == 3
