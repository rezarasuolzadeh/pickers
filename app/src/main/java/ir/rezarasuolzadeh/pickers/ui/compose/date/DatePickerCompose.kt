package ir.rezarasuolzadeh.pickers.ui.compose.date

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ir.rezarasuolzadeh.pickers.R
import ir.rezarasuolzadeh.pickers.ui.compose.date.utils.daysInMonth
import ir.rezarasuolzadeh.pickers.ui.compose.date.utils.monthForLabel
import ir.rezarasuolzadeh.pickers.ui.compose.date.utils.monthOptions
import ir.rezarasuolzadeh.pickers.ui.compose.picker.PickerSeparator
import ir.rezarasuolzadeh.pickers.ui.compose.picker.PickerWheel
import ir.rezarasuolzadeh.pickers.ui.compose.picker.WheelStyle
import ir.rezarasuolzadeh.pickers.ui.compose.picker.numberOptions
import ir.rezarasuolzadeh.pickers.ui.compose.picker.rememberPickerState
import ir.rezarasuolzadeh.pickers.utils.enums.DateOutputType
import ir.rezarasuolzadeh.pickers.utils.enums.MonthType

/** Keeps the day wheel in sync with the selected Persian month and year. */
@Composable
fun DatePicker(
    initialDay: Int? = null,
    initialMonth: MonthType? = null,
    initialYear: Int? = null,
    yearRange: IntRange = 1380..1410,
    fontFamily: FontFamily? = null,
    yearColor: Color? = null,
    monthColor: Color? = null,
    dayColor: Color? = null,
    slashColor: Color? = null,
    outputSeparator: String? = null,
    outputType: DateOutputType = DateOutputType.NUMERIC,
    onDateSelected: (String) -> Unit
) {
    val yearPickerState = rememberPickerState()
    val monthPickerState = rememberPickerState()
    val dayPickerState = rememberPickerState()
    val years = remember(yearRange, initialYear) { numberOptions(yearRange, initialYear) }
    val months = remember(initialMonth, outputType) {
        monthOptions(initialMonth, outputType)
    }
    val selectedYear = yearPickerState.selectedItem
    val selectedMonth = monthPickerState.selectedItem
    val selectedDay = dayPickerState.selectedItem
    val month = monthForLabel(selectedMonth) ?: initialMonth ?: MonthType.FARVARDIN
    val year = selectedYear.toIntOrNull() ?: years.firstOrNull()?.toIntOrNull()
    val lastDay = daysInMonth(month, year)
    val days = remember(lastDay, initialDay) {
        numberOptions(1..lastDay, selectedDay.toIntOrNull() ?: initialDay)
    }

    LaunchedEffect(selectedYear, selectedMonth, selectedDay, outputType, outputSeparator) {
        if (selectedYear in years && selectedMonth in months && selectedDay in days) {
            val parts = listOf(selectedYear, selectedMonth, selectedDay)
            onDateSelected(parts.joinToString(outputSeparator ?: "/"))
        }
    }

    val style = WheelStyle(90.dp, 16.sp, fontFamily ?: FontFamily(Font(R.font.vazir_num)))
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            PickerWheel(years, yearPickerState, style, yearColor)
            PickerSeparator("/", style, slashColor, TextAlign.Center)
            PickerWheel(months, monthPickerState, style, monthColor)
            PickerSeparator("/", style, slashColor, TextAlign.Center)
            // Reset the scroll position only when the number of days changes.
            key(lastDay) {
                PickerWheel(days, dayPickerState, style, dayColor)
            }
        }
    }
}

/** Shows the default date wheels in Android Studio. */
@Preview
@Composable
internal fun DatePickerDialogPreview() {
    DatePicker(onDateSelected = {})
}
