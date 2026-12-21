package com.example.plantguide.ui.screens.home.data

import kotlinx.coroutines.delay

class FakeTaskRepository : TaskRepository {
    private val tasks = mutableListOf(
        TodoTask(1, "Gülleri kontrol et", "Yapraklarında sararma var", TodoType.ACIL, "09:00"),
        TodoTask(2, "Limon ağacını sula", "Toprak nemi düşük", TodoType.HATIRLATMA,"08:00"),
        TodoTask(3, "Zeytin ağacını buda", "Budama zamanı yaklaşıyor", TodoType.YAKLASAN,"18:00"),
        TodoTask(4, "Limon ağacını sula", "Toprak nemi düşük", TodoType.SULAMA,"08:00"),
        TodoTask(5, "Limon ağacını sula", "Toprak nemi düşük", TodoType.GUBRE,"05:00"),
        TodoTask(6, "Limon ağacını sula", "Toprak nemi düşük", TodoType.BUDAMA,"12:00")

    )

    override suspend fun getTodayTasks(): List<TodoTask> {
        delay(800) // internet gecikmesini taklit et
        return tasks.toList()
    }

    override suspend fun setDone(id: Int, done: Boolean) {
        val i = tasks.indexOfFirst { it.id == id }
        if (i >= 0) tasks[i] = tasks[i].copy(isDone = done)
    }
}