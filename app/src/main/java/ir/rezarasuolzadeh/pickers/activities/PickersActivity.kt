package ir.rezarasuolzadeh.pickers.activities

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import ir.rezarasuolzadeh.pickers.R
import ir.rezarasuolzadeh.pickers.activities.components.PickersScreen
import ir.rezarasuolzadeh.pickers.ui.theme.PickersTheme

/** Hosts the date and time picker demo. */
class PickersActivity : ComponentActivity() {

    /** Sets up the system bars and opens the picker screen. */
    override fun onCreate(savedInstanceState: Bundle?) {
        setTheme(R.style.Theme_Pickers)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(
                scrim = Color.Transparent.toArgb(),
                darkScrim = Color.Transparent.toArgb()
            )
        )
        setContent {
            PickersTheme {
                PickersScreen()
            }
        }
    }
}
