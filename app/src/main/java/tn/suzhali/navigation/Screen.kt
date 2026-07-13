package tn.suzhali.navigation

/**
 * Screen.kt — Sealed class defining all navigation destinations.
 *
 * Each object represents one screen in the app. The [route] string is used
 * by Navigation Compose to identify destinations.
 */
sealed class Screen(val route: String, val title: String) {

    /** Home / Dashboard screen */
    data object Home : Screen(route = "home", title = "Home")

    /** Garbage reporting screen */
    data object Report : Screen(route = "report", title = "Report")

    /** Pickup tracking screen */
    data object Pickup : Screen(route = "pickup", title = "Pickup")

    /** Status dashboard screen */
    data object Status : Screen(route = "status", title = "Status")

    /** App settings screen */
    data object Settings : Screen(route = "settings", title = "Settings")
}
