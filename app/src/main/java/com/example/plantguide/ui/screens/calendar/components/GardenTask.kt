package com.example.plantguide.ui.screens.calendar.components

import android.os.Build
import androidx.annotation.RequiresApi
import com.example.plantguide.ui.theme.EventType
import java.time.LocalDate


data class GardenTask(
    val id: Long,
    val date: LocalDate,
    val type: EventType,
    val title: String,
    val subtitle: String,
    val isDone: Boolean = false
)

fun sampleTasks(): List<GardenTask> {
    @RequiresApi(Build.VERSION_CODES.O)
    fun d(day: Int) = LocalDate.of(2026, 11, day)
    return listOf(
        GardenTask(1, d(1), EventType.EKIM, "Turp ekimi yap", "Sıra arası 10 cm"),
        GardenTask(2, d(4), EventType.BAKIM, "Domatesi sula", "Sabah erken saatlerde"),
        GardenTask(3, d(7), EventType.EKIM, "Ispanak ekimi yap", "Serin hava uygun"),
        GardenTask(4, d(11), EventType.BAKIM, "Biberi sula", "Toprağı kontrol edin"),
        GardenTask(5, d(14), EventType.EKIM, "Marul fidesi hazırla", "Viyole ekin"),
        GardenTask(6, d(16), EventType.BAKIM, "Salatalığı sula", "Yaprağı ıslatmayın"),
        GardenTask(7, d(18), EventType.EKIM, "Marul ekimi yap", "Son gün bugün"),
        GardenTask(8, d(18), EventType.BAKIM, "Biber fidelerini kontrol et", "Su ve yaprakları kontrol edin"),
        GardenTask(9, d(18), EventType.BAKIM, "Domatese gübre ver", "Tamamlandı", isDone = true),
        GardenTask(10, d(20), EventType.EKIM, "Marul fidelerini dik", "2 gün sonra"),
        GardenTask(11, d(22), EventType.BAKIM, "Salatalığa destek çubuğu tak", "Sarılma başlamış"),
        GardenTask(12, d(25), EventType.HASAT, "Domates hasadı", "Tahmini 4 kg"),
        GardenTask(13, d(28), EventType.HASAT, "Biber hasadı", "Kırmızılaşanları topla"),
        GardenTask(14, d(28), EventType.BAKIM, "Gübreleme", "Organik gübre")
    )
}
