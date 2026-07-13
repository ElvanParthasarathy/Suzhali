package tn.suzhali.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CameraAlt
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import tn.suzhali.viewmodel.ReportViewModel
import tn.suzhali.viewmodel.WasteType

/**
 * ReportScreen.kt — Garbage reporting form.
 *
 * Contains:
 *   • Waste type dropdown (Wet, Dry, Plastic, E-waste)
 *   • Select Location button (placeholder)
 *   • Capture Photo button (placeholder)
 *   • Notes text field
 *   • Submit button
 *
 * All input is stored temporarily in ReportViewModel state.
 * No database connection yet.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportScreen(
    viewModel: ReportViewModel = viewModel()
) {
    val formState by viewModel.formState.collectAsState()
    var dropdownExpanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 16.dp)
    ) {
        // ── Header ─────────────────────────────────────────────
        Text(
            text = "Report Garbage",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            text = "Fill in the details below to report an issue",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 4.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // ── Waste type dropdown ────────────────────────────────
        ExposedDropdownMenuBox(
            expanded = dropdownExpanded,
            onExpandedChange = { dropdownExpanded = it }
        ) {
            OutlinedTextField(
                value = formState.wasteType?.label ?: "",
                onValueChange = {},
                readOnly = true,
                label = { Text("Waste Type") },
                placeholder = { Text("Select waste type") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = dropdownExpanded) },
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor(MenuAnchorType.PrimaryNotEditable)
            )
            ExposedDropdownMenu(
                expanded = dropdownExpanded,
                onDismissRequest = { dropdownExpanded = false }
            ) {
                WasteType.entries.forEach { type ->
                    DropdownMenuItem(
                        text = { Text(type.label) },
                        onClick = {
                            viewModel.setWasteType(type)
                            dropdownExpanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // ── Select Location button (placeholder) ──────────────
        FilledTonalButton(
            onClick = { viewModel.setLocationSelected() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(
                imageVector = Icons.Outlined.LocationOn,
                contentDescription = "Select Location",
                modifier = Modifier.padding(end = 8.dp)
            )
            Text(
                text = if (formState.locationSelected) "Location Selected ✓" else "Select Location"
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // ── Capture Photo button (placeholder) ────────────────
        FilledTonalButton(
            onClick = { viewModel.setPhotoTaken() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(
                imageVector = Icons.Outlined.CameraAlt,
                contentDescription = "Capture Photo",
                modifier = Modifier.padding(end = 8.dp)
            )
            Text(
                text = if (formState.photoTaken) "Photo Captured ✓" else "Capture Photo"
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // ── Notes text field ───────────────────────────────────
        OutlinedTextField(
            value = formState.notes,
            onValueChange = { viewModel.setNotes(it) },
            label = { Text("Notes") },
            placeholder = { Text("Add any additional details...") },
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp),
            maxLines = 5
        )

        Spacer(modifier = Modifier.height(24.dp))

        // ── Submit button ──────────────────────────────────────
        Button(
            onClick = { viewModel.submit() },
            modifier = Modifier.fillMaxWidth(),
            enabled = formState.wasteType != null && !formState.isSubmitted
        ) {
            Text(text = if (formState.isSubmitted) "Submitted ✓" else "Submit Report")
        }

        // ── Submitted confirmation ─────────────────────────────
        if (formState.isSubmitted) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "Report submitted successfully! (placeholder)",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}
