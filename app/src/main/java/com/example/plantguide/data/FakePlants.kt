package com.example.plantguide.data

import androidx.compose.ui.graphics.Color
import com.example.plantguide.R
import com.example.plantguide.model.Plant
import com.example.plantguide.model.PlantNeed

enum class NoteType(val label: String, val color: Color) {
    WATERING("Sulama", Color(0xFFDDEFF7)),
    LIGHT("Işık", Color(0xFFFEF0C7)),
    FERTILIZER("Gübre", Color(0xFFE8F1D4)),
    PRUNING("Budama", Color(0xFFF3E4E1)),
    PEST("Hastalık", Color(0xFFFBE3DC)),
    GENERAL("Genel", Color(0xFFF5EBCB)),
    OTHER("Diğer", Color(0xFFECEAE2))
}
data class PlantNote(
    val id: Int,
    val plantName: String,
    val title: String,
    val content: String,
    val date: String,
    val type: NoteType
)

val FakeNotes = listOf(
    PlantNote(1, "Monstera", "Sulama düzeni", "Haftada bir kez, toprak üstten 2 cm kuruyunca sula. Kışın aralığı 10 güne çıkar.", "12 Ara", NoteType.WATERING),
    PlantNote(2, "Fesleğen", "Yaprak sararması", "Alt yapraklar sararıyor. Fazla sulama olabilir, saksı deliğini kontrol et.", "10 Ara", NoteType.PEST),
    PlantNote(3, "Sukulent", "Gübre", "Ayda bir sıvı kaktüs gübresi ver.", "8 Ara", NoteType.FERTILIZER),
    PlantNote(4, "Orkide", "Işık", "Doğrudan güneşten uzak, doğu penceresinde dursun.", "5 Ara", NoteType.GENERAL)
)
val FakePlants = listOf(
    Plant("1", "Gül", "İç Mekan", 0.5f, R.drawable.plant_rose,
        needs = setOf(PlantNeed.PRUNING)),
    Plant("2", "Limon Ağacı", "Dış Mekan", 0.5f, R.drawable.plant_lemon,
        isIndoor = false, needs = setOf(PlantNeed.WATER)),
    Plant("3", "Aloe Vera", "İç Mekan", 0.5f, R.drawable.plant_aloe),
    Plant("4", "Devetabanı", "İç Mekan", 0.5f, R.drawable.plant_monstera),
)