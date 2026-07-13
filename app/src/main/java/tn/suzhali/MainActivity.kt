package tn.suzhali

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import tn.suzhali.theme.SuzhaliTheme
import tn.suzhali.viewmodel.SettingsViewModel

/**
 * MainActivity.kt — Single Activity entry point.
 *
 * Sets up edge-to-edge display, reads the persisted theme preference,
 * and wraps the entire UI in SuzhaliTheme.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Enable edge-to-edge rendering (status bar, navigation bar)
        enableEdgeToEdge()

        setContent {
            // Obtain the SettingsViewModel (scoped to the Activity)
            val settingsViewModel: SettingsViewModel = viewModel()
            val themeMode by settingsViewModel.themeMode.collectAsState()

            // Apply the selected theme to the entire app
            SuzhaliTheme(themeMode = themeMode) {
                SuzhaliApp()
            }
        }
    }
}
