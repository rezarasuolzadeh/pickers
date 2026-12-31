package ir.rezarasuolzadeh.pickers.ui.compose.picker



/** Starts at the requested value and wraps back to the beginning of the range. */
internal fun numberOptions(range: IntRange, initial: Int?): List<String> {
    if (range.isEmpty()) return emptyList()
    val start = (initial ?: range.first).coerceIn(range)
    return buildList {
        for (value in start..range.last) add(value.toString().padStart(2, '0'))
        for (value in range.first until start) add(value.toString().padStart(2, '0'))
    }
}
