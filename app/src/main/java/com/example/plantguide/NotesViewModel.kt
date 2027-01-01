package com.example.plantguide

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.plantguide.data.NoteType
import com.example.plantguide.data.PlantNote
import com.example.plantguide.model.NewNoteRow
import com.example.plantguide.model.NoteRow
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class NotesViewModel : ViewModel() {
    var notes by mutableStateOf<List<PlantNote>>(emptyList())
        private set
    var error by mutableStateOf("")
        private set

    fun load() = launchSafely { }

    fun add(note: PlantNote) = launchSafely {
        supabase.from("plant_notes").insert(
            NewNoteRow(note.title, note.content, note.plantName, note.type.name, toDbDate(note.date))
        )
    }

    fun update(note: PlantNote) = launchSafely {
        supabase.from("plant_notes").update({
            set("title", note.title)
            set("content", note.content)
            set("plant_name", note.plantName)
            set("type", note.type.name)
            set("note_date", toDbDate(note.date))
        }) {
            filter { eq("id", note.id) }
        }
    }

    fun delete(id: Int) = launchSafely {
        supabase.from("plant_notes").delete { filter { eq("id", id) } }
    }

    fun clearError() { error = "" }

    private fun launchSafely(action: suspend () -> Unit) {
        viewModelScope.launch {
            try {
                action()
                notes = supabase.from("plant_notes")
                    .select { order("id", Order.DESCENDING) }
                    .decodeList<NoteRow>()
                    .map { it.toPlantNote() }
            } catch (e: Exception) {
                Log.e("Notes", "İşlem hatası", e)
                error = "Not işlemi yapılamadı."
            }
        }
    }

    private fun NoteRow.toPlantNote() = PlantNote(
        id = id.toInt(),
        title = title,
        content = content,
        plantName = plantName,
        date = fromDbDate(noteDate),
        type = NoteType.entries.find { it.name == type } ?: NoteType.WATERING
    )

    // Ekranda gg.aa.yyyy, veritabanında yyyy-aa-gg
    private fun toDbDate(text: String): String {
        val date = if (text == "Bugün") Date()
        else SimpleDateFormat("dd.MM.yyyy", Locale.US).parse(text) ?: Date()
        return SimpleDateFormat("yyyy-MM-dd", Locale.US).format(date)
    }

    private fun fromDbDate(text: String): String {
        val date = SimpleDateFormat("yyyy-MM-dd", Locale.US).parse(text) ?: Date()
        return SimpleDateFormat("dd.MM.yyyy", Locale.US).format(date)
    }
}