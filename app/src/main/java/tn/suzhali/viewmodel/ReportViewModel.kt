package tn.suzhali.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * ReportViewModel.kt — Holds the form state for the Report screen.
 *
 * Stores user input temporarily in memory. No database connection yet —
 * add repository integration when the backend is ready.
 */

/** Available waste type categories. */
enum class WasteType(val label: String) {
    WET("Wet"),
    DRY("Dry"),
    PLASTIC("Plastic"),
    E_WASTE("E-waste")
}

/** Data class representing the current state of the report form. */
data class ReportFormState(
    val wasteType: WasteType? = null,
    val locationSelected: Boolean = false,
    val photoTaken: Boolean = false,
    val notes: String = "",
    val isSubmitted: Boolean = false
)

class ReportViewModel : ViewModel() {

    private val _formState = MutableStateFlow(ReportFormState())
    val formState: StateFlow<ReportFormState> = _formState.asStateFlow()

    fun setWasteType(type: WasteType) {
        _formState.value = _formState.value.copy(wasteType = type)
    }

    fun setLocationSelected() {
        _formState.value = _formState.value.copy(locationSelected = true)
    }

    fun setPhotoTaken() {
        _formState.value = _formState.value.copy(photoTaken = true)
    }

    fun setNotes(notes: String) {
        _formState.value = _formState.value.copy(notes = notes)
    }

    /** Placeholder submit — just marks the form as submitted. */
    fun submit() {
        _formState.value = _formState.value.copy(isSubmitted = true)
    }

    /** Reset the form to its initial state. */
    fun reset() {
        _formState.value = ReportFormState()
    }
}
