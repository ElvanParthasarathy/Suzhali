package tn.suzhali.settings

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * ThemePreference.kt — Manages the user's theme preference using DataStore.
 *
 * ThemeMode enum:
 *   SYSTEM — follow the device's system setting (default)
 *   LIGHT  — always light mode
 *   DARK   — always dark mode
 */

// Enum representing the three theme options
enum class ThemeMode {
    SYSTEM,
    LIGHT,
    DARK
}

// Extension property to create a single DataStore instance per app
private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

/**
 * ThemePreferenceManager wraps DataStore read/write operations for the theme setting.
 */
class ThemePreferenceManager(private val context: Context) {

    companion object {
        private val THEME_KEY = stringPreferencesKey("theme_mode")
    }

    /**
     * Observe the current theme preference as a Flow.
     * Defaults to SYSTEM if no preference has been saved.
     */
    val themeMode: Flow<ThemeMode> = context.dataStore.data.map { preferences ->
        val name = preferences[THEME_KEY] ?: ThemeMode.SYSTEM.name
        try {
            ThemeMode.valueOf(name)
        } catch (_: IllegalArgumentException) {
            ThemeMode.SYSTEM
        }
    }

    /**
     * Persist the selected theme mode to DataStore.
     */
    suspend fun setThemeMode(mode: ThemeMode) {
        context.dataStore.edit { preferences ->
            preferences[THEME_KEY] = mode.name
        }
    }
}
