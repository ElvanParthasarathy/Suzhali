package tn.suzhali.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import tn.suzhali.settings.ThemeMode
import tn.suzhali.settings.ThemePreferenceManager

/**
 * SettingsViewModel.kt — ViewModel for the Settings screen.
 *
 * Exposes the current ThemeMode as a StateFlow and provides a function
 * to persist the user's selection via DataStore.
 */
class SettingsViewModel(application: Application) : AndroidViewModel(application) {

    private val preferenceManager = ThemePreferenceManager(application)

    /** Observable theme mode state — follows DataStore updates in real time. */
    val themeMode: StateFlow<ThemeMode> = preferenceManager.themeMode
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = ThemeMode.SYSTEM
        )

    /** Save the chosen theme mode to DataStore. */
    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch {
            preferenceManager.setThemeMode(mode)
        }
    }
}
