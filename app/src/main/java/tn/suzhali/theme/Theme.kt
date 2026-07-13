package tn.suzhali.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import tn.suzhali.settings.ThemeMode

/**
 * Theme.kt — Central theme configuration for the Suzhali app.
 *
 * Supports:
 *   • Light and Dark color schemes
 *   • Dynamic Color (Material You) on Android 12+ (API 31+)
 *   • Theme mode toggling from Settings (System / Light / Dark)
 */

// Default fallback color schemes (used on devices without Dynamic Color)
private val LightColors = lightColorScheme()
private val DarkColors = darkColorScheme()

@Composable
fun SuzhaliTheme(
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    content: @Composable () -> Unit
) {
    // Resolve whether to use dark theme based on user preference
    val useDarkTheme = when (themeMode) {
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
    }

    // Pick the color scheme: prefer Dynamic Color on API 31+
    val colorScheme = when {
        Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (useDarkTheme) dynamicDarkColorScheme(context)
            else dynamicLightColorScheme(context)
        }
        useDarkTheme -> DarkColors
        else -> LightColors
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = SuzhaliTypography,
        content = content
    )
}
