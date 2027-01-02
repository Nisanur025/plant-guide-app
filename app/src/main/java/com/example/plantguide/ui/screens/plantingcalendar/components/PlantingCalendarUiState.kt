package com.example.plantguide.ui.screens.plantingcalendar.components


data class PlantingCalendarUiState(
    val isLoading: Boolean = false,
    val plants: List<PlantingCalendarItem> = emptyList(),
    val errorMessage: String? = null
) {
    val isEmpty: Boolean
        get() = !isLoading && errorMessage == null && plants.isEmpty()
}