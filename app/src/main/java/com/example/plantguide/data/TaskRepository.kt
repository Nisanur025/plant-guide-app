package com.example.plantguide.data

import android.os.Build
import androidx.annotation.RequiresApi
import com.example.plantguide.ui.screens.calendar.components.GardenTask
import com.example.plantguide.ui.screens.calendar.components.sampleTasks
import com.example.plantguide.ui.theme.EventType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.time.LocalDate
import java.time.LocalDateTime

// Takvim ve ana sayfanın ortak görev kaynağı.
@RequiresApi(Build.VERSION_CODES.O)
object TaskRepository {

    private val _tasks = MutableStateFlow(sampleTasks())
    val tasks = _tasks.asStateFlow()

    fun toggle(id: Long) {
        _tasks.update { list ->
            list.map { task ->
                if (task.id != id) task
                else task.copy(
                    isDone = !task.isDone,
                    completedAt = if (task.isDone) null
                    else LocalDateTime.now().withSecond(0).withNano(0)
                )
            }
        }
    }

    fun add(title: String, date: LocalDate, type: EventType) {
        _tasks.update { list ->
            val id = (list.maxOfOrNull { it.id } ?: 0L) + 1
            list + GardenTask(id = id, date = date, type = type, title = title)
        }
    }
}