package com.example.plantguide.ui.screens.plantdetail.data

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight

enum class AnalysisStepStatus {
    COMPLETED,
    ACTIVE,
    PENDING
}

data class AnalysisStepItem(
    val id: Int,
    val title: String,
    val status: AnalysisStepStatus
)

data class PlantAnalysisUiState(
    val contextLabel: String = "Gül · Fotoğraf Analizi",
    val title: String = "Analiz Ediliyor",
    val subtitle: String = "Asistan gül yapraklarını ve tomurcuk dokusunu inceliyor...",
    val progress: Float = 0.68f,
    val estimatedDurationText: String = "Bu işlem genellikle 3–4 saniye sürer.",
    val steps: List<AnalysisStepItem> = emptyList()
)
data class StepVisualStyle(
    @DrawableRes val iconRes: Int,
    val badgeBgColor: Color,
    val iconTintColor: Color,
    val textFontWeight: FontWeight,
    val textColor: Color
)