package ir.rezarasuolzadeh.pickers.ui.compose.picker

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import ir.rezarasuolzadeh.pickers.ui.theme.White

/** Shares the size and font of all wheels in one row. */
internal data class WheelStyle(
    val width: Dp,
    val fontSize: TextUnit,
    val font: FontFamily
)

/** Displays a single field when it has values to choose from. */
@Composable
internal fun PickerWheel(items: List<String>, state: PickerState, style: WheelStyle, color: Color?) {
    if (items.isEmpty()) return

    Picker(
        state = state,
        items = items,
        modifier = Modifier.padding(top = 25.dp).width(style.width),
        fontFamily = style.font,
        itemColor = color ?: White,
        textModifier = Modifier.padding(8.dp),
        textStyle = TextStyle(fontSize = style.fontSize)
    )
}

/** Draws the fixed symbol between wheels regardless of the output separator. */
@Composable
internal fun PickerSeparator(symbol: String, style: WheelStyle, color: Color?, align: TextAlign? = null) {
    Text(
        modifier = Modifier.padding(top = 20.dp),
        text = symbol,
        color = color ?: White,
        fontFamily = style.font,
        fontWeight = FontWeight.ExtraBold,
        textAlign = align
    )
}
