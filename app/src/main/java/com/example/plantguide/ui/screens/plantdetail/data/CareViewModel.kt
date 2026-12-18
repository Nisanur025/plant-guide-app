package com.example.plantguide.ui.screens.plantdetail.data

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class CareUiState(
    val vitalityPoints: List<Float> = emptyList(),
    val vitalityDates: List<Long> = emptyList(),
    val vitalityPercent: Int = 0,
    val analysisCount: Int = 0,
    val wateringCount: Int = 0,
    val careCount: Int = 0,
    val logs: List<CareLog> = emptyList()
)

class CareViewModel(
    private val plantId: String,
    private val repository: CareRepository
) : ViewModel() {

    private val thirtyDaysAgo = System.currentTimeMillis() - 30L * 24 * 60 * 60 * 1000

    val uiState: StateFlow<CareUiState> = combine(
        repository.observeLogs(plantId, thirtyDaysAgo),
        repository.observeVitality(plantId, thirtyDaysAgo)
    ) { logs, vitality ->
        CareUiState(
            vitalityPoints = vitality.map { it.score.toFloat() },
            vitalityDates = vitality.map { it.dateMillis },
            vitalityPercent = vitality.lastOrNull()?.score ?: 0,
            analysisCount = logs.count { it.type == CareType.ANALYSIS },
            wateringCount = logs.count { it.type == CareType.WATERING },
            careCount = logs.count { it.type == CareType.PRUNING || it.type == CareType.FERTILIZER },
            logs = logs
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), CareUiState())

    fun addLog(log: CareLog) {
        viewModelScope.launch { repository.addLog(log) }
    }
}

class CareViewModelFactory(
    private val plantId: String,
    private val repository: CareRepository
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T =
        CareViewModel(plantId, repository) as T
}