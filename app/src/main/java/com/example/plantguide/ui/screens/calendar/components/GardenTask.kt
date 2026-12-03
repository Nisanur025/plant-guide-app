package com.example.plantguide.ui.screens.calendar.components

import android.os.Build
import androidx.annotation.RequiresApi
import com.example.plantguide.ui.theme.EventType
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.format.TextStyle
import java.time.temporal.ChronoUnit
import java.util.Locale


data class GardenTask(
    val id: Long,
    val date: LocalDate,
    val type: EventType,
    val title: String,
    val plant: String? = null,
    val detail: String? = null,
    val time: LocalTime? = null,
    val completedAt: LocalDateTime? = null,
    val isDone: Boolean = false
)

@RequiresApi(Build.VERSION_CODES.O)
fun sampleTasks(): List<GardenTask> {
    @RequiresApi(Build.VERSION_CODES.O)
    fun d(day: Int) = LocalDate.of(2026, 11, day)
    return listOf(
        GardenTask(1, d(1), EventType.EKIM, "Turp ekimi yap", detail = "Sıra arası 10 cm"),
        GardenTask(2, d(4), EventType.BAKIM, "Domatesi sula", plant = "Domates", detail = "Sabah erken saatlerde"),
        GardenTask(3, d(7), EventType.EKIM, "Ispanak ekimi yap", detail = "Serin hava uygun"),
        GardenTask(4, d(11), EventType.BAKIM, "Biberi sula", plant = "Biber", detail = "Toprağı kontrol edin"),
        GardenTask(5, d(14), EventType.EKIM, "Marul fidesi hazırla", plant = "Marul", detail = "Viyole ekin"),
        GardenTask(6, d(16), EventType.BAKIM, "Salatalığı sula", plant = "Salatalık", detail = "Yaprağı ıslatmayın"),
        GardenTask(7, d(18), EventType.EKIM, "Marul ekimi yap", time = LocalTime.of(8, 0)),
        GardenTask(8, d(18), EventType.BAKIM, "Biber fidelerini kontrol et", detail = "Su ve yaprakları kontrol edin"),
        GardenTask(
            9, d(18), EventType.BAKIM, "Domatese gübre ver",
            completedAt = d(18).atTime(9, 15), isDone = true
        ),
        GardenTask(10, d(20), EventType.EKIM, "Marul fidelerini dik"),
        GardenTask(11, d(22), EventType.BAKIM, "Salatalığa destek çubuğu tak", detail = "Sarılma başlamış"),
        GardenTask(12, d(25), EventType.HASAT, "Domates hasadı", detail = "tahmini 4 kg"),
        GardenTask(13, d(28), EventType.HASAT, "Biber hasadı", detail = "Kırmızılaşanları topla"),
        GardenTask(14, d(28), EventType.BAKIM, "Gübreleme", detail = "Organik gübre")
    )
}

@RequiresApi(Build.VERSION_CODES.O)
fun List<GardenTask>.todayList(today: LocalDate) =
    filter {
        it.date == today ||
                (it.date.isBefore(today) && (!it.isDone || it.completedAt?.toLocalDate() == today))
    }.sortedWith(compareBy({ it.date }, { it.time }))

@RequiresApi(Build.VERSION_CODES.O)
fun List<GardenTask>.upcoming(today: LocalDate, limit: Int = 3) =
    filter { it.date.isAfter(today) && !it.isDone }
        .sortedBy { it.date }
        .take(limit)

@RequiresApi(Build.VERSION_CODES.O)
fun GardenTask.todaySubtitle(today: LocalDate): String {
    val late = ChronoUnit.DAYS.between(date, today)
    return when {
        isDone -> "Tamamlandı" + (completedAt?.let { " · ${it.toLocalTime()}" } ?: "")
        late > 0 -> "$late gün gecikti" + (plant?.let { " · $it" } ?: "")
        else -> (detail ?: "Son gün bugün") + (time?.let { " · $it" } ?: "")
    }
}

@RequiresApi(Build.VERSION_CODES.O)
fun GardenTask.upcomingSubtitle(today: LocalDate): String {
    val days = ChronoUnit.DAYS.between(today, date)
    return "$days gün sonra" + (detail?.let { " · $it" } ?: "")
}

// Sol taraftaki "20 / Cum"
val GardenTask.dayNumber @RequiresApi(Build.VERSION_CODES.O)
get() = date.dayOfMonth
val GardenTask.dayShort @RequiresApi(Build.VERSION_CODES.O)
get() =
    date.dayOfWeek.getDisplayName(TextStyle.SHORT, Locale.forLanguageTag("tr"))   // Cum, Çar