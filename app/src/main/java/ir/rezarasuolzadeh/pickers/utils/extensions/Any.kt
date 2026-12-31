package ir.rezarasuolzadeh.pickers.utils.extensions

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalDensity

/** Converts the measured wheel height to display units. */
@Composable
internal fun pixelsToDp(pixels: Int) = with(LocalDensity.current) { pixels.toDp() }
