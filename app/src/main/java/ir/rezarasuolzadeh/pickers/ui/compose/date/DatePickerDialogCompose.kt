package ir.rezarasuolzadeh.pickers.ui.compose.date

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ir.rezarasuolzadeh.pickers.R
import ir.rezarasuolzadeh.pickers.ui.compose.picker.Picker
import ir.rezarasuolzadeh.pickers.ui.compose.picker.PickerState
import ir.rezarasuolzadeh.pickers.ui.compose.picker.rememberPickerState
import ir.rezarasuolzadeh.pickers.ui.theme.White
import ir.rezarasuolzadeh.pickers.utils.enums.DateOutputType
import ir.rezarasuolzadeh.pickers.utils.enums.MonthType
import ir.rezarasuolzadeh.pickers.utils.extensions.isLeapYear
import ir.rezarasuolzadeh.pickers.utils.extensions.toNumericMonth

////////////////////////////////////////////////////////////////////////////////////////////////////
//                                            screen                                              //
////////////////////////////////////////////////////////////////////////////////////////////////////

@Composable
internal fun DatePicker(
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
    val years = remember(yearRange, initialYear) { dateOptions(yearRange, initialYear) }
    val months = remember(initialMonth) {
        val offset = initialMonth?.ordinal ?: 0
        (MonthType.entries.drop(offset) + MonthType.entries.take(offset)).map { it.title }
    }
    val month = MonthType.entries.find { it.title == monthPickerState.selectedItem }
        ?: initialMonth ?: MonthType.FARVARDIN
    val year = yearPickerState.selectedItem.toIntOrNull() ?: years.firstOrNull()?.toIntOrNull()
    val lastDay = when {
        month.index <= 6 -> 31
        month == MonthType.ESFAND && year?.isLeapYear() != true -> 29
        else -> 30
    }
    val days = remember(lastDay, initialDay) {
        dateOptions(1..lastDay, dayPickerState.selectedItem.toIntOrNull() ?: initialDay)
    }

    DatePickerContent(
        fontFamily = fontFamily,
        yearColor = yearColor,
        monthColor = monthColor,
        dayColor = dayColor,
        slashColor = slashColor,
        years = years,
        months = months,
        days = days,
        yearPickerState = yearPickerState,
        monthPickerState = monthPickerState,
        dayPickerState = dayPickerState,
        outputSeparator = outputSeparator,
        outputType = outputType,
        onDateSelected = onDateSelected
    )
}

private fun dateOptions(range: IntRange, initial: Int?): List<String> {
    if (range.isEmpty()) return emptyList()
    val start = (initial ?: range.first).coerceIn(range)
    return ((start..range.last) + (range.first until start)).map { it.toString().padStart(2, '0') }
}

////////////////////////////////////////////////////////////////////////////////////////////////////
//                                           content                                              //
////////////////////////////////////////////////////////////////////////////////////////////////////

@Composable
internal fun DatePickerContent(
    fontFamily: FontFamily?,
    yearColor: Color?,
    monthColor: Color?,
    dayColor: Color?,
    slashColor: Color?,
    years: List<String>,
    months: List<String>,
    days: List<String>,
    yearPickerState: PickerState,
    monthPickerState: PickerState,
    dayPickerState: PickerState,
    outputSeparator: String?,
    outputType: DateOutputType,
    onDateSelected: (String) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            if(years.isNotEmpty()) {
                Picker(
                    state = yearPickerState,
                    items = years,
                    visibleItemsCount = 3,
                    modifier = Modifier
                        .padding(top = 25.dp)
                        .width(width = 90.dp),
                    fontFamily = fontFamily ?: FontFamily(Font(resId = R.font.vazir_num)),
                    itemColor = yearColor ?: White,
                    textModifier = Modifier.padding(all = 8.dp),
                    textStyle = TextStyle(fontSize = 16.sp)
                )
            }
            Text(
                modifier = Modifier
                    .padding(top = 20.dp),
                text = "/",
                color = slashColor ?: White,
                fontFamily = fontFamily ?: FontFamily(Font(resId = R.font.vazir_num)),
                fontWeight = FontWeight.ExtraBold,
                textAlign = TextAlign.Center
            )
            if(months.isNotEmpty()) {
                Picker(
                    state = monthPickerState,
                    items = months,
                    visibleItemsCount = 3,
                    modifier = Modifier
                        .padding(top = 25.dp)
                        .width(width = 90.dp),
                    fontFamily = fontFamily ?: FontFamily(Font(resId = R.font.vazir_num)),
                    itemColor = monthColor ?: White,
                    textModifier = Modifier.padding(all = 8.dp),
                    textStyle = TextStyle(fontSize = 16.sp)
                )
            }
            Text(
                modifier = Modifier
                    .padding(top = 20.dp),
                text = "/",
                color = slashColor ?: White,
                fontFamily = fontFamily ?: FontFamily(Font(resId = R.font.vazir_num)),
                fontWeight = FontWeight.ExtraBold,
                textAlign = TextAlign.Center
            )
            if(days.isNotEmpty()) {
                Picker(
                    state = dayPickerState,
                    items = days,
                    visibleItemsCount = 3,
                    modifier = Modifier
                        .padding(top = 25.dp)
                        .width(width = 90.dp),
                    fontFamily = fontFamily ?: FontFamily(Font(resId = R.font.vazir_num)),
                    itemColor = dayColor ?: White,
                    startIndex = 0,
                    textModifier = Modifier.padding(all = 8.dp),
                    textStyle = TextStyle(fontSize = 16.sp)
                )
            }
        }
        when (outputType) {
            DateOutputType.PERSIAN -> {
                onDateSelected("${yearPickerState.selectedItem}${outputSeparator ?: "/"}${monthPickerState.selectedItem}${outputSeparator ?: "/"}${dayPickerState.selectedItem}")
            }

            DateOutputType.NUMERIC -> {
                onDateSelected("${yearPickerState.selectedItem}${outputSeparator ?: "/"}${monthPickerState.selectedItem.toNumericMonth()}${outputSeparator ?: "/"}${dayPickerState.selectedItem}")
            }
        }
    }
}

////////////////////////////////////////////////////////////////////////////////////////////////////
//                                           preview                                              //
////////////////////////////////////////////////////////////////////////////////////////////////////

@Preview
@Composable
internal fun DatePickerDialogPreview() {
    DatePicker(
        initialDay = null,
        initialMonth = null,
        initialYear = null,
        yearRange = 1380..1410,
        fontFamily = null,
        yearColor = null,
        monthColor = null,
        dayColor = null,
        slashColor = null,
        onDateSelected = {}
    )
}