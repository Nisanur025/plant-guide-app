package com.example.plantguide.ui.screens.plantingcalendar.components


import androidx.compose.ui.graphics.Color
import com.example.plantguide.ui.theme.ScanGold

data class PlantingCalendarItem(
    val id: Int,
    val name: String,
    val status: String,
    val activeMonths: List<Int>, // 1..12 arası aylar
    val dotColor: Color = ScanGold
)