package ir.rezarasuolzadeh.pickers.activities

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ir.rezarasuolzadeh.pickers.R
import ir.rezarasuolzadeh.pickers.ui.compose.date.DatePicker
import ir.rezarasuolzadeh.pickers.ui.compose.time.TimePicker
import ir.rezarasuolzadeh.pickers.ui.theme.DarkBlue
import ir.rezarasuolzadeh.pickers.ui.theme.Gray
import ir.rezarasuolzadeh.pickers.ui.theme.LightBlue
import ir.rezarasuolzadeh.pickers.ui.theme.PickersTheme
import ir.rezarasuolzadeh.pickers.ui.theme.White
import ir.rezarasuolzadeh.pickers.utils.enums.DateOutputType
import ir.rezarasuolzadeh.pickers.utils.enums.MonthType
import ir.rezarasuolzadeh.pickers.utils.enums.PickerType
import ir.rezarasuolzadeh.pickers.utils.enums.TimeOutputType
import ir.rezarasuolzadeh.pickers.utils.enums.TimeType

class PickersActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(
                scrim = Color.Transparent.toArgb(),
                darkScrim = Color.Transparent.toArgb()
            )
        )
        setContent {
            PickersTheme {
                var activePicker by rememberSaveable { mutableStateOf(PickerType.DATE) }
                var englishTime by rememberSaveable { mutableStateOf(true) }
                var showSeconds by rememberSaveable { mutableStateOf(true) }
                var is12Hour by rememberSaveable { mutableStateOf(true) }
                var persianDate by rememberSaveable { mutableStateOf(true) }
                var output by rememberSaveable { mutableStateOf("") }
                var selectedColorArgb by rememberSaveable { mutableIntStateOf(Color.White.toArgb()) }
                val pickerStates = rememberSaveableStateHolder()
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Brush.verticalGradient(listOf(LightBlue, DarkBlue)))
                        .safeDrawingPadding()
                        .padding(horizontal = 24.dp)
                ) {
                    val onSelect: (String) -> Unit = { value ->
                        output = value
                    }
                    PickerTabs(activePicker) { activePicker = it }
                    Spacer(modifier = Modifier.height(height = 20.dp))
                    PickerOptions {
                        when (activePicker) {
                            PickerType.TIME -> {
                                Option(stringResource(R.string.english_format), englishTime) { englishTime = it }
                                Option(stringResource(R.string.show_seconds), showSeconds) { showSeconds = it }
                                Option(stringResource(R.string.clock_12_hour), is12Hour) { is12Hour = it }
                            }
                            PickerType.DATE -> {
                                Option(stringResource(R.string.persian_format), persianDate) { persianDate = it }
                            }
                        }
                    }
                    pickerStates.SaveableStateProvider(activePicker.name) {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth()
                                .verticalScroll(rememberScrollState()),
                            contentAlignment = Alignment.Center
                        ) {
                            when (activePicker) {
                                PickerType.TIME -> {
                                    ShowTime(
                                        englishTime = englishTime,
                                        showSeconds = showSeconds,
                                        selectedColor = selectedColorArgb,
                                        is12Hour = is12Hour,
                                        onTimeSelect = onSelect
                                    )
                                }
                                PickerType.DATE -> {
                                    ShowDate(
                                        persianDate = persianDate,
                                        selectedColor = selectedColorArgb,
                                        onDateSelect = onSelect
                                    )
                                }
                            }
                        }
                    }
                    val displayOutput = if (activePicker == PickerType.DATE && persianDate) {
                        output.replace("/", "\u200E/\u200E")
                    } else {
                        output
                    }
                    OutputBox(output = displayOutput)
                    ColorPicker(
                        modifier = Modifier.padding(start = 12.dp, end = 12.dp, bottom = 24.dp)
                    ) { color ->
                        selectedColorArgb = color.toArgb()
                    }
                }
            }
        }
    }

    @Composable
    private fun OutputBox(
        output: String
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 26.dp, end = 26.dp, bottom = 12.dp)
                .heightIn(min = 48.dp)
                .border(0.5.dp, White, RoundedCornerShape(10.dp)),
            contentAlignment = Alignment.Center
        ) {
            CompositionLocalProvider(value = LocalLayoutDirection provides LayoutDirection.Ltr) {
                Text(
                    modifier = Modifier.fillMaxWidth(),
                    text = output,
                    color = White,
                    fontFamily = FontFamily(Font(R.font.vazir)),
                    fontWeight = FontWeight.Medium,
                    fontSize = 14.sp,
                    textAlign = TextAlign.Center
                )
            }
        }
    }

    @Composable
    @OptIn(ExperimentalMaterial3Api::class)
    private fun ColorPicker(
        modifier: Modifier = Modifier,
        onColorChange: (Color) -> Unit
    ) {
        val colors = remember {
            val rainbow = (0..360 step 60).map { Color.hsv(it.toFloat(), 1f, 1f) }
            // Give pure white a wider target between the rainbow and grayscale.
            rainbow + listOf(Color.White, Color.White, Color.Gray, Color.Black)
        }
        var position by rememberSaveable {
            mutableFloatStateOf((colors.indexOf(Color.White) + colors.lastIndexOf(Color.White)) / 2f)
        }
        fun colorAt(value: Float): Color {
            val index = value.toInt().coerceAtMost(colors.lastIndex - 1)
            val start = colors[index]
            val end = colors[index + 1]
            val fraction = value - index
            return Color(
                red = start.red + (end.red - start.red) * fraction,
                green = start.green + (end.green - start.green) * fraction,
                blue = start.blue + (end.blue - start.blue) * fraction
            )
        }

        val direction = LocalLayoutDirection.current
        val spectrum = remember(direction) {
            Brush.horizontalGradient(
                if (direction == LayoutDirection.Rtl) colors.reversed() else colors
            )
        }
//        val label = stringResource(R.string.color_picker)
        Slider(
            value = position,
            onValueChange = { value ->
                position = value
                onColorChange(colorAt(value))
            },
            valueRange = 0f..colors.lastIndex.toFloat(),
            modifier = modifier.fillMaxWidth(),
            thumb = {
                Box(
                    Modifier
                        .size(28.dp)
                        .shadow(3.dp, CircleShape)
                        .background(colorAt(position), CircleShape)
                        .border(3.dp, White, CircleShape)
                )
            },
            track = {
                Box(
                    Modifier
                        .fillMaxWidth()
                        .height(20.dp)
                        .background(spectrum, CircleShape)
                        .border(0.5.dp, White, CircleShape)
                )
            }
        )
    }

    @OptIn(ExperimentalLayoutApi::class)
    @Composable
    private fun PickerOptions(content: @Composable () -> Unit) {
        FlowRow(
            modifier = Modifier.fillMaxWidth().padding(top = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) { content() }
    }

    @Composable
    private fun Option(label: String, checked: Boolean, onChange: (Boolean) -> Unit) {
        val shape = RoundedCornerShape(18.dp)
        Box(
            modifier = Modifier
                .wrapContentHeight()
                .border(0.5.dp, White, shape)
                .clip(shape)
                .background(if (checked) White.copy(alpha = 0.3f) else Color.Transparent)
                .toggleable(checked, role = Role.Checkbox, onValueChange = onChange)
                .padding(horizontal = 16.dp, vertical = 8.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = label,
                color = if (checked) White else Gray,
                fontFamily = FontFamily(Font(R.font.vazir)),
                fontWeight = FontWeight.Light,
                fontSize = 11.sp,
                textAlign = TextAlign.Center
            )
        }
    }

    @Composable
    private fun PickerTabs(selected: PickerType, onSelect: (PickerType) -> Unit) {
        val shape = RoundedCornerShape(10.dp)
        Row(
            modifier = Modifier
                .padding(top = 50.dp, start = 26.dp, end = 26.dp)
                .height(IntrinsicSize.Min)
                .border(0.5.dp, White, shape)
                .clip(shape)
                .selectableGroup()
        ) {
            PickerType.entries.forEachIndexed { index, type ->
                if (index > 0) {
                    Box(Modifier.width(0.5.dp).fillMaxHeight().background(White))
                }
                val isSelected = type == selected
                val label = when (type) {
                    PickerType.DATE -> R.string.date
                    PickerType.TIME -> R.string.time
                }
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 48.dp)
                        .fillMaxHeight()
                        .background(if (isSelected) White.copy(alpha = 0.3f) else Color.Transparent)
                        .selectable(
                            selected = isSelected,
                            interactionSource = null,
                            indication = null,
                            role = Role.Tab,
                            onClick = { onSelect(type) }
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(label),
                        color = if (isSelected) White else Gray,
                        fontFamily = FontFamily(Font(R.font.vazir)),
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 15.sp,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }

    /**
     * show the time picker dialog with its parameters.
     */
    @Composable
    private fun ShowTime(
        englishTime: Boolean,
        showSeconds: Boolean,
        selectedColor: Int,
        is12Hour: Boolean,
        onTimeSelect: (String) -> Unit
    ) {
        val color = Color(selectedColor)
        TimePicker(
            initialHour = 2,
            initialMinute = 13,
            initialSecond = 7,
            initialTimeType = TimeType.PM,
            outputType = if (englishTime) TimeOutputType.ENGLISH else TimeOutputType.PERSIAN,
            hourColor = color,
            minuteColor = color,
            secondColor = color,
            timeTypeColor = color,
            colonColor = color,
            is12Hour = is12Hour,
            showSeconds = showSeconds,
            onTimeSelected = onTimeSelect
        )
    }

    /**
     * show the date picker dialog with its parameters.
     */
    @Composable
    private fun ShowDate(
        persianDate: Boolean,
        selectedColor: Int,
        onDateSelect: (String) -> Unit
    ) {
        val color = Color(selectedColor)
        DatePicker(
            outputType = if (persianDate) DateOutputType.PERSIAN else DateOutputType.NUMERIC,
            initialYear = 1401,
            initialMonth = MonthType.ABAN,
            initialDay = 23,
            yearRange = 1375..1409,
            yearColor = color,
            monthColor = color,
            dayColor = color,
            slashColor = color,
            onDateSelected = onDateSelect
        )
    }

}
