package com.example.plantguide.data

import com.example.plantguide.model.PlantingCalendarDto
import com.example.plantguide.model.toUiModel
import com.example.plantguide.ui.screens.plantingcalendar.components.PlantingCalendarItem
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class PlantingCalendarRepository(
    private val supabaseClient: SupabaseClient
) {
    suspend fun getCalendarPlants(
        region: String = "TR"
    ): Result<List<PlantingCalendarItem>> = withContext(Dispatchers.IO) {
        runCatching {
            val rows = supabaseClient
                .from("planting_calendar")
                .select {
                    filter {
                        eq("region", region)
                    }
                    order("name", Order.ASCENDING)
                }
                .decodeList<PlantingCalendarDto>()

            rows.map { it.toUiModel() }
        }
    }
}