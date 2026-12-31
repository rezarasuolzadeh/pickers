package ir.rezarasuolzadeh.pickers.ui.compose.time.utils

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ir.rezarasuolzadeh.pickers.ui.theme.Gray
import ir.rezarasuolzadeh.pickers.utils.enums.TimeOutputType
import ir.rezarasuolzadeh.pickers.utils.enums.TimeType
import ir.rezarasuolzadeh.pickers.utils.extensions.noRippleClickable

/** Displays the two choices for a 12-hour clock. */
@Composable
internal fun PeriodSelector(
    selected: TimeType,
    format: TimeOutputType?,
    color: Color,
    font: FontFamily,
    onSelect: (TimeType) -> Unit
) {
    Column(
        modifier = Modifier
            .padding(top = 15.dp)
            .height(60.dp)
            .width(45.dp)
            .border(0.5.dp, color, RoundedCornerShape(10.dp))
    ) {
        TimeType.entries.forEach { period ->
            if (period == TimeType.PM) {
                Box(Modifier.height(0.5.dp).fillMaxWidth().background(color))
            }
            val label = if (format == TimeOutputType.ENGLISH) period.englishTitle else period.persianTitle
            Text(
                modifier = Modifier
                    .width(45.dp)
                    .height(30.dp)
                    .periodHighlight(period, selected, color)
                    .noRippleClickable { onSelect(period) },
                text = label,
                color = if (period == selected) color else Gray,
                fontFamily = font,
                fontWeight = FontWeight.Light,
                textAlign = TextAlign.Center,
                fontSize = 13.sp
            )
        }
    }
}

/** Rounds only the outer corners of the selected half. */
private fun Modifier.periodHighlight(period: TimeType, selected: TimeType, color: Color): Modifier {
    if (period != selected) return this
    val shape = when (period) {
        TimeType.AM -> RoundedCornerShape(topStart = 10.dp, topEnd = 10.dp)
        TimeType.PM -> RoundedCornerShape(bottomStart = 10.dp, bottomEnd = 10.dp)
    }
    return clip(shape).background(color.copy(alpha = 0.3f))
}
