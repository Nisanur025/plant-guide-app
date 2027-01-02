package com.example.plantguide.model

import androidx.compose.ui.graphics.Color
import com.example.plantguide.ui.screens.plantingcalendar.components.PlantingCalendarItem
import com.example.plantguide.ui.theme.ScanGold
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PlantingCalendarDto(
    val id: Long,
    val name: String,
    @SerialName("active_months") val activeMonths: List<Int>,
    @SerialName("dot_color_hex") val dotColorHex: String = "#D4AF37",
    val region: String = "TR",
    @SerialName("planting_method") val plantingMethod: String = "",
    @SerialName("seed_lead_weeks") val seedLeadWeeks: Int? = null
)

fun PlantingCalendarDto.toUiModel(): PlantingCalendarItem {
    val parsedColor = runCatching {
        Color(android.graphics.Color.parseColor(dotColorHex))
    }.getOrDefault(ScanGold)

    return PlantingCalendarItem(
        id = id.toInt(),
        name = name,
        activeMonths = activeMonths,
        dotColor = parsedColor,
        plantingMethod = plantingMethod,
        seedLeadWeeks = seedLeadWeeks
    )
}