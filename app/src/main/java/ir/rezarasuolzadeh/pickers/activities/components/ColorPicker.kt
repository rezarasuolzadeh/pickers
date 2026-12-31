package ir.rezarasuolzadeh.pickers.activities.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Slider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import ir.rezarasuolzadeh.pickers.ui.theme.White

/** Lets the user choose a color from a continuous gradient. */
@Composable
@OptIn(ExperimentalMaterial3Api::class)
internal fun ColorPicker(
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
    val direction = LocalLayoutDirection.current
    val spectrum = remember(direction) {
        Brush.horizontalGradient(
            if (direction == LayoutDirection.Rtl) colors.reversed() else colors
        )
    }
    Slider(
        value = position,
        onValueChange = { value ->
            position = value
            onColorChange(colors.colorAt(value))
        },
        valueRange = 0f..colors.lastIndex.toFloat(),
        modifier = modifier.fillMaxWidth(),
        thumb = {
            Box(
                Modifier
                    .size(28.dp)
                    .shadow(3.dp, CircleShape)
                    .background(colors.colorAt(position), CircleShape)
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

/** Blends the two colors around the slider thumb. */
private fun List<Color>.colorAt(value: Float): Color {
    val index = value.toInt().coerceAtMost(lastIndex - 1)
    val start = this[index]
    val end = this[index + 1]
    val fraction = value - index
    return Color(
        red = start.red + (end.red - start.red) * fraction,
        green = start.green + (end.green - start.green) * fraction,
        blue = start.blue + (end.blue - start.blue) * fraction
    )
}
