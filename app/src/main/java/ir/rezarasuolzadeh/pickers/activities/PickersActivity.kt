package ir.rezarasuolzadeh.pickers.activities

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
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
                val pickerStates = rememberSaveableStateHolder()
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Brush.verticalGradient(listOf(LightBlue, DarkBlue)))
                        .safeDrawingPadding()
                        .padding(horizontal = 24.dp)
                ) {
                    val onSelect: (String) -> Unit = { value ->
                        Toast.makeText(this@PickersActivity, value, Toast.LENGTH_SHORT).show()
                    }
                    pickerStates.SaveableStateProvider(activePicker.name) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .verticalScroll(rememberScrollState()),
                            contentAlignment = Alignment.Center
                        ) {
                            when (activePicker) {
                                PickerType.TIME -> ShowTime(onTimeSelect = onSelect)
                                PickerType.DATE -> ShowDate(onDateSelect = onSelect)
                            }
                        }
                    }
                    PickerTabs(activePicker) { activePicker = it }
                }
            }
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
        onTimeSelect: (String) -> Unit
    ) {
        TimePicker(
            initialHour = 2,
            initialMinute = 13,
            initialSecond = 7,
            initialTimeType = TimeType.PM,
            outputType = TimeOutputType.ENGLISH,
            is12Hour = true,
            showSeconds = true
        )
    }

    /**
     * show the date picker dialog with its parameters.
     */
    @Composable
    private fun ShowDate(
        onDateSelect: (String) -> Unit
    ) {
        DatePicker(
            initialYear = 1401,
            initialMonth = MonthType.ABAN,
            initialDay = 23,
            yearRange = 1375..1409
        )
    }

}
