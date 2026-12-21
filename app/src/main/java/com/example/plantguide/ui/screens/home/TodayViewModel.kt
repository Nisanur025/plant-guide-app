package com.example.plantguide.ui.screens.home

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.plantguide.data.TaskRepository as SharedTaskRepository
import com.example.plantguide.ui.screens.calendar.components.GardenTask
import com.example.plantguide.ui.screens.calendar.components.todayList
import com.example.plantguide.ui.screens.calendar.components.todaySubtitle
import com.example.plantguide.ui.screens.calendar.components.upcomingSubtitle
import com.example.plantguide.ui.screens.home.data.TodoTask
import com.example.plantguide.ui.screens.home.data.TodoType
import com.example.plantguide.ui.theme.EventType
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@RequiresApi(Build.VERSION_CODES.O)
class TodayViewModel : ViewModel() {

    val uiState: StateFlow<TodayUiState> = SharedTaskRepository.tasks
        .map<List<GardenTask>, TodayUiState> { all ->
            val today = LocalDate.now()
            TodayUiState.Success(
                all.todayList(today).map { it.toTodoTask(today) }
            )
        }
        .catch { emit(TodayUiState.Error(it.message ?: "Bir hata oluştu")) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = TodayUiState.Loading
        )

    fun load() = Unit

    fun toggle(task: TodoTask) = SharedTaskRepository.toggle(task.id.toLong())
}

@RequiresApi(Build.VERSION_CODES.O)
private fun GardenTask.toTodoTask(today: LocalDate) = TodoTask(
    id = id.toInt(),
    title = title,
    subtitle = if (date.isAfter(today)) upcomingSubtitle(today) else todaySubtitle(today),
    type = type.toTodoType(),
    time = time?.format(DateTimeFormatter.ofPattern("HH:mm")) ?: "",
    isDone = isDone
)

private fun EventType.toTodoType(): TodoType = when (this) {
    EventType.EKIM -> TodoType.HATIRLATMA
    EventType.BAKIM -> TodoType.SULAMA
    EventType.HASAT -> TodoType.YAKLASAN
}