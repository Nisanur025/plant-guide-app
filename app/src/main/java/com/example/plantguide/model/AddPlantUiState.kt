package com.example.plantguide.model

import android.net.Uri

enum class PlantLocation { INDOOR, OUTDOOR }
enum class LightLevel { LOW, INDIRECT, DIRECT }
enum class PotType { SMALL, LARGE, GROUND }
enum class LastWatered { TODAY, YESTERDAY, FEW_DAYS }

sealed interface AnalysisState {
    object Idle : AnalysisState
    object Analyzing : AnalysisState
    data class Identified(val name: String, val latinName: String) : AnalysisState
    object Unsure : AnalysisState
    object Error : AnalysisState
}

sealed interface SaveState {
    object Idle : SaveState
    object Saving : SaveState
    object Success : SaveState
    data class Failed(val message: String) : SaveState
}

data class AddPlantUiState(
    val photoUri: Uri? = null,
    val analysis: AnalysisState = AnalysisState.Idle,
    val confirmedName: String? = null,
    val manualName: String = "",
    val location: PlantLocation = PlantLocation.INDOOR,
    val light: LightLevel = LightLevel.INDIRECT,
    val pot: PotType = PotType.SMALL,
    val lastWatered: LastWatered = LastWatered.TODAY,
    val note: String = "",
    val save: SaveState = SaveState.Idle,
) {
    /** Onaylanan isim varsa o, yoksa elle yazılan isim. */
    val finalName: String?
        get() = (confirmedName ?: manualName.trim()).takeIf { it.isNotBlank() }

    val canSave: Boolean
        get() = photoUri != null &&
                finalName != null &&
                analysis !is AnalysisState.Analyzing &&
                save !is SaveState.Saving
}