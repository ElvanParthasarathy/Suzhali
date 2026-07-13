package tn.suzhali.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.LocalShipping
import androidx.compose.material.icons.outlined.Report
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

/**
 * HomeScreen.kt — Landing / dashboard screen.
 *
 * Shows a welcome section and three quick-action cards that navigate
 * to their respective screens (Report, Pickup, Status).
 */
@Composable
fun HomeScreen(
    onNavigateToReport: () -> Unit = {},
    onNavigateToPickup: () -> Unit = {},
    onNavigateToStatus: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 16.dp)
    ) {
        // ── Welcome section ────────────────────────────────────
        Text(
            text = "Welcome to Suzhali",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            text = "Your clean city companion",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 4.dp)
        )

        Spacer(modifier = Modifier.height(28.dp))

        // ── Section label ──────────────────────────────────────
        Text(
            text = "Quick Actions",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(12.dp))

        // ── Action cards ───────────────────────────────────────
        QuickActionCard(
            icon = Icons.Outlined.Report,
            title = "Report Garbage",
            subtitle = "Report garbage issues in your area",
            onClick = onNavigateToReport
        )

        Spacer(modifier = Modifier.height(12.dp))

        QuickActionCard(
            icon = Icons.Outlined.LocalShipping,
            title = "Request Pickup",
            subtitle = "Schedule a garbage pickup request",
            onClick = onNavigateToPickup
        )

        Spacer(modifier = Modifier.height(12.dp))

        QuickActionCard(
            icon = Icons.Outlined.BarChart,
            title = "View Status",
            subtitle = "Check area cleanliness and pickup status",
            onClick = onNavigateToStatus
        )
    }
}

/**
 * Reusable quick-action card component.
 *
 * Uses default Material 3 Card styling (filled tonal variant).
 */
@Composable
private fun QuickActionCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                modifier = Modifier.size(36.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }
        }
    }
}
