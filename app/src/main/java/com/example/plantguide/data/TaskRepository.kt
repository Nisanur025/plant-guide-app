package com.example.plantguide.data

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import com.example.plantguide.model.NewTodo
import com.example.plantguide.model.Todo
import com.example.plantguide.supabase
import com.example.plantguide.ui.screens.calendar.components.GardenTask
import com.example.plantguide.ui.theme.EventType
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.postgrest.from
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.time.LocalTime
import java.time.LocalDate
import java.time.LocalDateTime

@RequiresApi(Build.VERSION_CODES.O)
object TaskRepository {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)

    private val _tasks = MutableStateFlow<List<GardenTask>>(emptyList())
    val tasks = _tasks.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    fun load() = runSafely { }

    fun add(title: String, date: LocalDate, type: EventType, time: LocalTime? = null) = runSafely {
        supabase.from("todo").insert(
            NewTodo(title, type.name, date.toString(), time?.toString())
        )
    }

    fun toggle(id: Long) = runSafely {
        val task = _tasks.value.find { it.id == id } ?: return@runSafely
        val done = !task.isDone
        val completedAt =
            if (done) LocalDateTime.now().withSecond(0).withNano(0).toString() else null

        supabase.from("todo").update({
            set("is_completed", done)
            set("completed_at", completedAt)
        }) {
            filter { eq("todo_id", id) }
        }
    }

    fun clear() { _tasks.value = emptyList() }

    fun clearError() { _error.value = null }

    private fun runSafely(action: suspend () -> Unit) {
        scope.launch {
            try {
                action()
                val userId = supabase.auth.currentUserOrNull()?.id ?: return@launch
                val rows = supabase.from("todo").select().decodeList<Todo>()
                // Bu sırada hesap değiştiyse eski listeyi gösterme
                if (userId == supabase.auth.currentUserOrNull()?.id) {
                    _tasks.value = rows.sortedBy { it.id }.map { it.toGardenTask() }
                }
            } catch (e: Exception) {
                Log.e("Todo", "İşlem hatası", e)
                _error.value = "Görev işlemi yapılamadı."
            }
        }
    }
    fun delete(id: Long) = runSafely {
        supabase.from("todo").delete {
            filter { eq("todo_id", id) }
        }
    }

    private fun Todo.toGardenTask() = GardenTask(
        id = id,
        date = dueDate?.let { LocalDate.parse(it) } ?: LocalDate.now(),
        type = EventType.entries.find { it.name == category } ?: EventType.BAKIM,
        title = task,
        isDone = isCompleted,
        completedAt = completedAt?.let { LocalDateTime.parse(it) },
        time = dueTime?.let { LocalTime.parse(it) },
    )
}