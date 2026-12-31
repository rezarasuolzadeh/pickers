package ir.rezarasuolzadeh.pickers.ui.compose.time

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ir.rezarasuolzadeh.pickers.R
import ir.rezarasuolzadeh.pickers.ui.compose.picker.PickerSeparator
import ir.rezarasuolzadeh.pickers.ui.compose.picker.PickerWheel
import ir.rezarasuolzadeh.pickers.ui.compose.picker.WheelStyle
import ir.rezarasuolzadeh.pickers.ui.compose.picker.numberOptions
import ir.rezarasuolzadeh.pickers.ui.compose.picker.rememberPickerState
import ir.rezarasuolzadeh.pickers.ui.compose.time.utils.PeriodSelector
import ir.rezarasuolzadeh.pickers.ui.compose.time.utils.formatTime
import ir.rezarasuolzadeh.pickers.ui.theme.White
import ir.rezarasuolzadeh.pickers.utils.enums.TimeOutputType
import ir.rezarasuolzadeh.pickers.utils.enums.TimeType

/** Coordinates the time wheels and reports the selected time. */
@Composable
internal fun TimePicker(
    initialHour: Int? = null,
    initialMinute: Int? = null,
    initialSecond: Int? = null,
    initialTimeType: TimeType? = null,
    fontFamily: FontFamily? = null,
    is12Hour: Boolean = false,
    showSeconds: Boolean = true,
    hourColor: Color? = null,
    minuteColor: Color? = null,
    secondColor: Color? = null,
    timeTypeColor: Color? = null,
    colonColor: Color? = null,
    outputSeparator: String? = null,
    outputType: TimeOutputType? = null,
    onTimeSelected: (String) -> Unit
) {
    var timeType by rememberSaveable(initialTimeType) {
        mutableStateOf(initialTimeType ?: TimeType.AM)
    }
    val hours = remember(initialHour, is12Hour) {
        numberOptions(if (is12Hour) 0..12 else 0..23, initialHour)
    }
    val minutes = remember(initialMinute) { numberOptions(0..59, initialMinute) }
    val seconds = remember(initialSecond) { numberOptions(0..59, initialSecond) }
    val hour = rememberPickerState()
    val minute = rememberPickerState()
    val second = rememberPickerState()
    val style = WheelStyle(65.dp, 20.sp, fontFamily ?: FontFamily(Font(R.font.vazir_num)))

    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            PickerWheel(hours, hour, style, hourColor)
            PickerSeparator(":", style, colonColor)
            PickerWheel(minutes, minute, style, minuteColor)
            if (showSeconds) {
                PickerSeparator(":", style, colonColor)
                PickerWheel(seconds, second, style, secondColor)
            }
            if (is12Hour) {
                PeriodSelector(
                    selected = timeType,
                    format = outputType,
                    color = timeTypeColor ?: White,
                    font = fontFamily ?: FontFamily(Font(R.font.vazir)),
                    onSelect = { timeType = it }
                )
            }
        }
    }

    val result = formatTime(
        hour = hour.selectedItem,
        minute = minute.selectedItem,
        second = if (showSeconds) second.selectedItem else null,
        period = if (is12Hour) timeType else null,
        format = outputType,
        separator = outputSeparator ?: ":"
    )
    LaunchedEffect(result) {
        if (result != null) onTimeSelected(result)
    }
}

/** Shows the default time wheels in Android Studio. */
@Preview
@Composable
internal fun TimePickerDialogPreview() {
    TimePicker(onTimeSelected = {})
}
