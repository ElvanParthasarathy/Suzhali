package tn.suzhali.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import tn.suzhali.ui.screens.HomeScreen
import tn.suzhali.ui.screens.PickupScreen
import tn.suzhali.ui.screens.ReportScreen
import tn.suzhali.ui.screens.SettingsScreen
import tn.suzhali.ui.screens.StatusScreen
import tn.suzhali.viewmodel.SettingsViewModel

/**
 * NavGraph.kt — Sets up all composable destinations for the app.
 *
 * The NavHost lives inside the Scaffold content area so that
 * TopAppBar and BottomNavBar remain visible across screens.
 *
 * @param modifier — Modifier from Scaffold's innerPadding to avoid
 *                   content being drawn behind system bars.
 */
@Composable
fun NavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    settingsViewModel: SettingsViewModel = viewModel()
) {
    Box(modifier = modifier) {
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route
        ) {
            // ── Main tabs ──────────────────────────────────────
            composable(Screen.Home.route) {
                HomeScreen(
                    onNavigateToReport = { navController.navigate(Screen.Report.route) },
                    onNavigateToPickup = { navController.navigate(Screen.Pickup.route) },
                    onNavigateToStatus = { navController.navigate(Screen.Status.route) }
                )
            }

            composable(Screen.Report.route) {
                ReportScreen()
            }

            composable(Screen.Pickup.route) {
                PickupScreen()
            }

            composable(Screen.Status.route) {
                StatusScreen()
            }

            // ── Settings ───────────────────────────────────────
            composable(Screen.Settings.route) {
                SettingsScreen(viewModel = settingsViewModel)
            }
        }
    }
}
