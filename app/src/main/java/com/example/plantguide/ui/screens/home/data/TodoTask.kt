package com.example.plantguide.ui.screens.home.data

import com.example.plantguide.ui.theme.EventType
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TodoTask(
    val id : Int,
    val title :String,
    val subtitle : String = "",
    val type : EventType,
    val time: String = "",
    @SerialName("image_url") val imageUrl : String? = null,
    @SerialName("is_done") val isDone : Boolean = false

)
