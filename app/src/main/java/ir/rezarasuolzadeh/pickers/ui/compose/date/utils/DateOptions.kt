package ir.rezarasuolzadeh.pickers.ui.compose.date.utils

import ir.rezarasuolzadeh.pickers.utils.enums.DateOutputType
import ir.rezarasuolzadeh.pickers.utils.enums.MonthType
import ir.rezarasuolzadeh.pickers.utils.extensions.isLeapYear

/** Lists all months starting with the initial selection. */
internal fun monthOptions(initial: MonthType?, format: DateOutputType): List<String> {
    val offset = initial?.ordinal ?: 0
    val months = MonthType.entries
    return (months.drop(offset) + months.take(offset)).map { month ->
        when (format) {
            DateOutputType.PERSIAN -> month.title
            DateOutputType.NUMERIC -> month.index.toString().padStart(2, '0')
        }
    }
}

/** Finds a month by its Persian name or number. */
internal fun monthForLabel(label: String): MonthType? {
    val number = label.toIntOrNull()
    return MonthType.entries.find { it.title == label || it.index == number }
}

/** Returns the last selectable day, including Esfand in leap years. */
internal fun daysInMonth(month: MonthType, year: Int?): Int = when {
    month.index <= 6 -> 31
    month == MonthType.ESFAND && year?.isLeapYear() != true -> 29
    else -> 30
}
