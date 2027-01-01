package com.example.plantguide.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Todo(
    @SerialName("todo_id") val id: Long,
    val task: String,
    val category: String,
    @SerialName("is_completed") val isCompleted: Boolean,
    @SerialName("due_date") val dueDate: String? = null,
    @SerialName("completed_at") val completedAt: String? = null,
    @SerialName("due_time") val dueTime: String? = null
)

@Serializable
data class NewTodo(
    val task: String,
    val category: String,
    @SerialName("due_date") val dueDate: String,
    @SerialName("due_time") val dueTime: String? = null
)