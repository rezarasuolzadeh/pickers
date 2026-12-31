package ir.rezarasuolzadeh.pickers.ui.compose.picker

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

/** Keeps a wheel selection across recompositions. */
@Composable
internal fun rememberPickerState() = remember { PickerState() }

/** Holds the text currently centered on a wheel. */
internal class PickerState {
    var selectedItem by mutableStateOf("")
}
