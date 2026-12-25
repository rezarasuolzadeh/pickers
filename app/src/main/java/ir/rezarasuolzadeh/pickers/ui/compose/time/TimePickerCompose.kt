package ir.rezarasuolzadeh.pickers.ui.compose.time

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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
import ir.rezarasuolzadeh.pickers.ui.compose.picker.rememberPickerState
import ir.rezarasuolzadeh.pickers.ui.theme.Gray
import ir.rezarasuolzadeh.pickers.ui.theme.White
import ir.rezarasuolzadeh.pickers.utils.enums.TimeOutputType
import ir.rezarasuolzadeh.pickers.utils.enums.TimeType
import ir.rezarasuolzadeh.pickers.utils.extensions.noRippleClickable

////////////////////////////////////////////////////////////////////////////////////////////////////
//                                         screen                                                 //
////////////////////////////////////////////////////////////////////////////////////////////////////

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
    var timeType by rememberSaveable(initialTimeType) { mutableStateOf(initialTimeType ?: TimeType.AM) }
    val hours = remember(initialHour, is12Hour) { timeOptions(initialHour, if (is12Hour) 12 else 23) }
    val minutes = remember(initialMinute) { timeOptions(initialMinute, 59) }
    val seconds = remember(initialSecond) { timeOptions(initialSecond, 59) }

    TimePickerContent(
        hours = hours,
        minutes = minutes,
        seconds = seconds,
        fontFamily = fontFamily,
        is12Hour = is12Hour,
        showSeconds = showSeconds,
        hourColor = hourColor,
        minuteColor = minuteColor,
        secondColor = secondColor,
        timeTypeColor = timeTypeColor,
        colonColor = colonColor,
        outputSeparator = outputSeparator,
        outputType = outputType,
        timeType = timeType,
        onTimeTypeChange = { timeType = it },
        onTimeSelected = onTimeSelected
    )
}

private fun timeOptions(initial: Int?, maximum: Int): List<String> {
    val start = initial ?: 0
    return (start..maximum).map { if (it < 10) "0$it" else it.toString() } +
        (0 until start).map { it.toString().padStart(2, '0') }
}

////////////////////////////////////////////////////////////////////////////////////////////////////
//                                           content                                              //
////////////////////////////////////////////////////////////////////////////////////////////////////

@Composable
internal fun TimePickerContent(
    hours: List<String>,
    minutes: List<String>,
    seconds: List<String>,
    fontFamily: FontFamily?,
    is12Hour: Boolean,
    showSeconds: Boolean,
    hourColor: Color?,
    minuteColor: Color?,
    secondColor: Color?,
    timeTypeColor: Color?,
    colonColor: Color?,
    outputSeparator: String?,
    outputType: TimeOutputType?,
    timeType: TimeType,
    onTimeTypeChange: (TimeType) -> Unit,
    onTimeSelected: (String) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        val hourPickerState = rememberPickerState()
        val minutePickerState = rememberPickerState()
        val secondPickerState = rememberPickerState()
//        Text(
//            modifier = Modifier
//                .padding(top = 18.dp)
//                .fillMaxWidth(),
//            text = title ?: "انتخاب زمان",
//            color = titleColor ?: White,
//            fontFamily = fontFamily ?: FontFamily(Font(resId = R.font.vazir_num)),
//            fontWeight = FontWeight.Bold,
//            textAlign = TextAlign.Center
//        )
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            if (hours.isNotEmpty()) {
                Picker(
                    state = hourPickerState,
                    items = hours,
                    visibleItemsCount = 3,
                    modifier = Modifier
                        .padding(top = 25.dp)
                        .width(width = 65.dp),
                    fontFamily = fontFamily ?: FontFamily(Font(resId = R.font.vazir_num)),
                    itemColor = hourColor ?: White,
                    textModifier = Modifier.padding(all = 8.dp),
                    textStyle = TextStyle(fontSize = 20.sp)
                )
            }
            Text(
                modifier = Modifier
                    .padding(top = 20.dp),
                text = ":",
                color = colonColor ?: White,
                fontFamily = fontFamily ?: FontFamily(Font(resId = R.font.vazir_num)),
                fontWeight = FontWeight.ExtraBold
            )
            if (minutes.isNotEmpty()) {
                Picker(
                    state = minutePickerState,
                    items = minutes,
                    visibleItemsCount = 3,
                    modifier = Modifier
                        .padding(top = 25.dp)
                        .width(width = 65.dp),
                    fontFamily = fontFamily ?: FontFamily(Font(resId = R.font.vazir_num)),
                    itemColor = minuteColor ?: White,
                    textModifier = Modifier.padding(all = 8.dp),
                    textStyle = TextStyle(fontSize = 20.sp)
                )
            }
            if (showSeconds) {
                Text(
                    modifier = Modifier
                        .padding(top = 20.dp),
                    text = ":",
                    color = colonColor ?: White,
                    fontFamily = fontFamily ?: FontFamily(Font(resId = R.font.vazir_num)),
                    fontWeight = FontWeight.ExtraBold
                )
                if (seconds.isNotEmpty()) {
                    Picker(
                        state = secondPickerState,
                        items = seconds,
                        visibleItemsCount = 3,
                        modifier = Modifier
                            .padding(top = 25.dp)
                            .width(width = 65.dp),
                        fontFamily = fontFamily ?: FontFamily(Font(resId = R.font.vazir_num)),
                        itemColor = secondColor ?: White,
                        textModifier = Modifier.padding(all = 8.dp),
                        textStyle = TextStyle(fontSize = 20.sp)
                    )
                }
            }
            if (is12Hour) {
                Column(
                    modifier = Modifier
                        .padding(top = 15.dp)
                        .height(height = 60.dp)
                        .width(width = 45.dp)
                        .border(
                            width = 0.5.dp,
                            color = timeTypeColor ?: White,
                            shape = RoundedCornerShape(size = 10.dp)
                        )
                ) {
                    Text(
                        modifier = if (timeType == TimeType.AM) {
                            Modifier
                                .width(width = 45.dp)
                                .height(height = 30.dp)
                                .clip(shape = RoundedCornerShape(topStart = 10.dp, topEnd = 10.dp))
                                .background(
                                    color = timeTypeColor?.copy(alpha = 0.3f) ?: White.copy(
                                        alpha = 0.3f
                                    )
                                )
                                .noRippleClickable {
                                    onTimeTypeChange(TimeType.AM)
                                }
                        } else {
                            Modifier
                                .width(width = 45.dp)
                                .height(height = 30.dp)
                                .noRippleClickable {
                                    onTimeTypeChange(TimeType.AM)
                                }
                        },
                        text = if (outputType == TimeOutputType.ENGLISH) TimeType.AM.englishTitle else TimeType.AM.persianTitle,
                        color = if (timeType == TimeType.AM) timeTypeColor ?: White else Gray,
                        fontFamily = fontFamily ?: FontFamily(Font(resId = R.font.vazir)),
                        fontWeight = FontWeight.Light,
                        textAlign = TextAlign.Center,
                        fontSize = 13.sp
                    )
                    Box(
                        modifier = Modifier
                            .height(height = 0.5.dp)
                            .fillMaxWidth()
                            .background(color = timeTypeColor ?: White)
                    )
                    Text(
                        modifier = if (timeType == TimeType.PM) {
                            Modifier
                                .width(width = 45.dp)
                                .height(height = 30.dp)
                                .clip(
                                    shape = RoundedCornerShape(
                                        bottomStart = 10.dp,
                                        bottomEnd = 10.dp
                                    )
                                )
                                .background(
                                    color = timeTypeColor?.copy(alpha = 0.3f) ?: White.copy(
                                        alpha = 0.3f
                                    )
                                )
                                .noRippleClickable {
                                    onTimeTypeChange(TimeType.PM)
                                }
                        } else {
                            Modifier
                                .width(width = 45.dp)
                                .height(height = 30.dp)
                                .noRippleClickable {
                                    onTimeTypeChange(TimeType.PM)
                                }
                        },
                        text = if (outputType == TimeOutputType.ENGLISH) TimeType.PM.englishTitle else TimeType.PM.persianTitle,
                        color = if (timeType == TimeType.PM) timeTypeColor ?: White else Gray,
                        fontFamily = fontFamily ?: FontFamily(Font(resId = R.font.vazir)),
                        fontWeight = FontWeight.Light,
                        textAlign = TextAlign.Center,
                        fontSize = 13.sp
                    )
                }
            }
        }
//        Box(
//            modifier = Modifier
//                .padding(top = 25.dp)
//                .height(height = 0.5.dp)
//                .fillMaxWidth()
//                .background(color = dividerColor ?: White)
//        )
//        ConstraintLayout(
//            modifier = Modifier
//                .height(height = 50.dp)
//                .fillMaxWidth()
//        ) {
//            val (confirm, cancel, divider) = createRefs()
//            Box(
//                modifier = Modifier
//                    .padding(vertical = 10.dp)
//                    .height(height = 50.dp)
//                    .width(width = 0.5.dp)
//                    .background(color = dividerColor ?: White)
//                    .constrainAs(ref = divider) {
//                        start.linkTo(anchor = parent.start)
//                        end.linkTo(anchor = parent.end)
//                        bottom.linkTo(anchor = parent.bottom)
//                        top.linkTo(anchor = parent.top)
//                    }
//            )
//            Box(
//                modifier = Modifier
//                    .fillMaxHeight()
//                    .height(height = 50.dp)
//                    .constrainAs(ref = confirm) {
//                        start.linkTo(anchor = parent.start)
//                        end.linkTo(anchor = cancel.start)
//                        width = Dimension.fillToConstraints
//                        bottom.linkTo(anchor = parent.bottom)
//                        top.linkTo(anchor = parent.top)
//                    }
//                    .noRippleClickable {
//                        onCancel()
//                    },
//                contentAlignment = Alignment.Center
//            ) {
//                Text(
//                    modifier = Modifier
//                        .fillMaxWidth(),
//                    text = cancelTitle ?: "انصراف",
//                    color = cancelColor ?: White,
//                    fontFamily = fontFamily ?: FontFamily(Font(resId = R.font.vazir_num)),
//                    fontWeight = FontWeight.Bold,
//                    textAlign = TextAlign.Center
//                )
//            }
//            Box(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .height(height = 50.dp)
//                    .constrainAs(ref = cancel) {
//                        start.linkTo(anchor = confirm.end)
//                        end.linkTo(anchor = parent.end)
//                        width = Dimension.fillToConstraints
//                        bottom.linkTo(anchor = parent.bottom)
//                        top.linkTo(anchor = parent.top)
//                    }
//                    .noRippleClickable {
                        if (showSeconds) {
                            if (is12Hour) {
                                when (outputType) {
                                    TimeOutputType.PERSIAN -> {
                                        onTimeSelected("${hourPickerState.selectedItem}${outputSeparator ?: ":"}${minutePickerState.selectedItem}${outputSeparator ?: ":"}${secondPickerState.selectedItem}${outputSeparator ?: ":"}${timeType.persianTitle}")
                                    }

                                    TimeOutputType.ENGLISH -> {
                                        onTimeSelected("${hourPickerState.selectedItem}${outputSeparator ?: ":"}${minutePickerState.selectedItem}${outputSeparator ?: ":"}${secondPickerState.selectedItem}${outputSeparator ?: ":"}${timeType.englishTitle}")
                                    }

                                    else -> {
                                        onTimeSelected("${hourPickerState.selectedItem}${outputSeparator ?: ":"}${minutePickerState.selectedItem}${outputSeparator ?: ":"}${secondPickerState.selectedItem}${outputSeparator ?: ":"}${timeType.englishTitle}")
                                    }
                                }
                            } else {
                                onTimeSelected("${hourPickerState.selectedItem}${outputSeparator ?: ":"}${minutePickerState.selectedItem}${outputSeparator ?: ":"}${secondPickerState.selectedItem}")
                            }
                        } else {
                            if (is12Hour) {
                                when (outputType) {
                                    TimeOutputType.PERSIAN -> {
                                        onTimeSelected("${hourPickerState.selectedItem}${outputSeparator ?: ":"}${minutePickerState.selectedItem}${outputSeparator ?: ":"}${timeType.persianTitle}")
                                    }

                                    TimeOutputType.ENGLISH -> {
                                        onTimeSelected("${hourPickerState.selectedItem}${outputSeparator ?: ":"}${minutePickerState.selectedItem}${outputSeparator ?: ":"}${timeType.englishTitle}")
                                    }

                                    else -> {
                                        onTimeSelected("${hourPickerState.selectedItem}${outputSeparator ?: ":"}${minutePickerState.selectedItem}${outputSeparator ?: ":"}${timeType.englishTitle}")
                                    }
                                }
                            } else {
                                onTimeSelected("${hourPickerState.selectedItem}${outputSeparator ?: ":"}${minutePickerState.selectedItem}")
                            }
                        }
//                    },
//                contentAlignment = Alignment.Center
//            ) {
//                Text(
//                    modifier = Modifier
//                        .fillMaxWidth(),
//                    text = confirmTitle ?: "ثبت",
//                    color = confirmColor ?: White,
//                    fontFamily = fontFamily ?: FontFamily(Font(resId = R.font.vazir_num)),
//                    fontWeight = FontWeight.Bold,
//                    textAlign = TextAlign.Center
//                )
//            }
//        }
    }
}

////////////////////////////////////////////////////////////////////////////////////////////////////
//                                           preview                                              //
////////////////////////////////////////////////////////////////////////////////////////////////////

@Preview
@Composable
internal fun TimePickerDialogPreview() {
    TimePicker(
        initialHour = null,
        initialMinute = null,
        initialSecond = null,
        initialTimeType = null,
        fontFamily = null,
        is12Hour = false,
        showSeconds = true,
        hourColor = null,
        minuteColor = null,
        secondColor = null,
        timeTypeColor = null,
        outputSeparator = null,
        outputType = null,
        colonColor = null,
        onTimeSelected = {}
    )
}