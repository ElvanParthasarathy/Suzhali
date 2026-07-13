package tn.suzhali

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import tn.suzhali.navigation.NavGraph
import tn.suzhali.navigation.Screen
import tn.suzhali.ui.components.BottomNavBar

/**
 * SuzhaliApp.kt — Top-level composable that defines the app shell.
 *
 * Structure:
 *   • TopAppBar — shows the current screen title + settings icon
 *   • BottomNavBar — main tab navigation (Home, Report, Pickup, Status)
 *   • NavHost content — rendered inside the Scaffold body
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SuzhaliApp() {
    val navController = rememberNavController()

    // Observe the current back-stack entry to highlight the active tab
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // Resolve the title for the TopAppBar based on the current route
    val currentTitle = when (currentRoute) {
        Screen.Home.route -> Screen.Home.title
        Screen.Report.route -> Screen.Report.title
        Screen.Pickup.route -> Screen.Pickup.title
        Screen.Status.route -> Screen.Status.title
        Screen.Settings.route -> Screen.Settings.title
        else -> "Suzhali"
    }

    Scaffold(
        // ── Top App Bar ────────────────────────────────────────
        topBar = {
            TopAppBar(
                title = { Text(text = currentTitle) },
                actions = {
                    // Settings gear icon — navigates to Settings screen
                    IconButton(onClick = {
                        navController.navigate(Screen.Settings.route) {
                            launchSingleTop = true
                        }
                    }) {
                        Icon(
                            imageVector = Icons.Filled.Settings,
                            contentDescription = "Settings"
                        )
                    }
                }
            )
        },

        // ── Bottom Navigation Bar ──────────────────────────────
        bottomBar = {
            BottomNavBar(
                currentRoute = currentRoute,
                onNavigate = { screen ->
                    navController.navigate(screen.route) {
                        // Pop up to the start destination to avoid stacking
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }
    ) { innerPadding ->
        // ── Screen content (NavHost) ───────────────────────────
        NavGraph(
            navController = navController,
            modifier = Modifier.padding(innerPadding)
        )
    }
}
