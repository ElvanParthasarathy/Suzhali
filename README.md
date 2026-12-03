# Suzhali (`tn.suzhali`)

Native Android application built with Kotlin and Jetpack Compose (`compileSdk 36`, `minSdk 24`).

## Screens & Structure

- `HomeScreen.kt`: Main overview screen
- `PickupScreen.kt`: Pickup scheduling workflow
- `ReportScreen.kt`: Issue / activity reporting screen
- `StatusScreen.kt`: Live tracking and request status view
- `SettingsScreen.kt`: Theme preference (`ThemePreference.kt`) and app settings
- Navigation orchestrated via `NavGraph.kt`, `Screen.kt`, and `BottomNavBar.kt`

## Building

Open in Android Studio or build with Gradle:

```bash
./gradlew assembleDebug
```

## License

Licensed under the [Apache License 2.0](LICENSE) (see [NOTICE](NOTICE) for required attribution) — Copyright (c) 2026 Elvan Parthasarathy.
