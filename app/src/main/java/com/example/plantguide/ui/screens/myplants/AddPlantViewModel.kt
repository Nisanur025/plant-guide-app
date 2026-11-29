package com.example.plantguide.ui.screens.myplants

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.plantguide.model.AddPlantUiState
import com.example.plantguide.model.AnalysisState
import com.example.plantguide.model.LastWatered
import com.example.plantguide.model.LightLevel
import com.example.plantguide.model.PlantLocation
import com.example.plantguide.model.PotType
import com.example.plantguide.model.SaveState
import com.example.plantguide.ui.screens.myplants.data.NewPlant
import com.example.plantguide.ui.screens.myplants.data.PlantRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AddPlantViewModel(
    private val repository: PlantRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(AddPlantUiState())
    val state: StateFlow<AddPlantUiState> = _state.asStateFlow()

    private var analysisJob: Job? = null

    fun onPhotoTaken(uri: Uri) {
        analysisJob?.cancel() // eski istek yeni sonucun üstüne yazmasın
        _state.update {
            it.copy(photoUri = uri, analysis = AnalysisState.Analyzing, confirmedName = null)
        }
        analysisJob = viewModelScope.launch {
            val next = runCatching { repository.identify(uri) }.fold(
                onSuccess = { r ->
                    if (r.confidence >= 0.6f) AnalysisState.Identified(r.name, r.latinName)
                    else AnalysisState.Unsure
                },
                onFailure = { e ->
                    if (e is CancellationException) throw e
                    AnalysisState.Error
                },
            )
            _state.update { it.copy(analysis = next) }
        }
    }

    fun onConfirmSuggestion() {
        val a = _state.value.analysis
        if (a is AnalysisState.Identified) {
            _state.update { it.copy(confirmedName = a.name) }
        }
    }

    fun onChangeSuggestion() =
        _state.update { it.copy(analysis = AnalysisState.Unsure, confirmedName = null) }

    fun onRetryAnalysis() {
        _state.value.photoUri?.let { onPhotoTaken(it) }
    }

    fun onManualNameChange(v: String) = _state.update { it.copy(manualName = v) }
    fun onLocationChange(v: PlantLocation) = _state.update { it.copy(location = v) }
    fun onLightChange(v: LightLevel) = _state.update { it.copy(light = v) }
    fun onPotChange(v: PotType) = _state.update { it.copy(pot = v) }
    fun onLastWateredChange(v: LastWatered) = _state.update { it.copy(lastWatered = v) }
    fun onNoteChange(v: String) = _state.update { it.copy(note = v) }

    fun onSave() {
        val s = _state.value
        val name = s.finalName ?: return
        val photo = s.photoUri ?: return
        if (!s.canSave) return // çift tıklamaya karşı koruma

        _state.update { it.copy(save = SaveState.Saving) }
        viewModelScope.launch {
            val result = repository.save(
                NewPlant(name, photo, s.location, s.light, s.pot, s.lastWatered, s.note)
            )
            _state.update { cur ->
                cur.copy(
                    save = result.fold(
                        onSuccess = { SaveState.Success },
                        onFailure = { SaveState.Failed(it.message ?: "Kaydedilemedi") },
                    )
                )
            }
        }
    }

    // Sheet kapanınca durumu sıfırla
    fun reset() {
        analysisJob?.cancel()
        _state.value = AddPlantUiState()
    }

    // Debug için: durumları elle görmek
    fun debugSetAnalysis(a: AnalysisState) = _state.update { it.copy(analysis = a) }

    companion object {
        fun factory(repository: PlantRepository) = viewModelFactory {
            initializer { AddPlantViewModel(repository) }
        }
    }
}