package com.example.plantguide.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class NoteRow(
    val id : Long,
    val title: String,
    val content : String,
    @SerialName("plant_name") val plantName: String,
    val type: String,
    @SerialName("note_date") val noteDate: String
)

@Serializable
data class NewNoteRow(
    val title: String,
    val content: String,
    @SerialName("plant_name") val plantName: String,
    val type: String,
    @SerialName("note_date") val noteDate: String
)