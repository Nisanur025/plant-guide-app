package com.example.plantguide.ui.screens.plantingcalendar

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.plantguide.model.PlantingCalendarDto
import com.example.plantguide.model.toUiModel
import com.example.plantguide.supabase
import com.example.plantguide.ui.screens.plantingcalendar.components.PlantingCalendarUiState
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class PlantingCalendarViewModel(
    private val region: String = "TR"
) : ViewModel() {

    private val _uiState = MutableStateFlow(PlantingCalendarUiState(isLoading = true))
    val uiState: StateFlow<PlantingCalendarUiState> = _uiState.asStateFlow()

    init {
        load()
    }

    fun load() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                val rows = supabase
                    .from("planting_calendar")
                    .select {
                        filter { eq("region", region) }
                        order("name", Order.ASCENDING)
                    }
                    .decodeList<PlantingCalendarDto>()

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        plants = rows.map { dto -> dto.toUiModel() },
                        errorMessage = null
                    )
                }
            } catch (e: Exception) {
                Log.e(
                    "PlantingCalendar",
                    "Yükleme hatası (${e::class.simpleName}): ${e.message}",
                    e
                )
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = "Ekim takvimi yüklenemedi."
                    )
                }
            }
        }
    }
}