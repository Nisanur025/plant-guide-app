package com.example.plantguide.ui.screens.calendar.components

import android.os.Build
import androidx.annotation.RequiresApi
import com.example.plantguide.ui.theme.EventType
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.temporal.ChronoUnit


data class GardenTask(
    val id: Long,
    val date: LocalDate,
    val type: EventType,
    val title: String,
    val time: LocalTime? = null,
    val completedAt: LocalDateTime? = null,
    val isDone: Boolean = false
)

@RequiresApi(Build.VERSION_CODES.O)
fun List<GardenTask>.todayList(today: LocalDate) =
    filter {
        it.date == today ||
                (it.date.isBefore(today) && (!it.isDone || it.completedAt?.toLocalDate() == today))
    }.sortedWith(compareBy({ it.date }, { it.time }))


@RequiresApi(Build.VERSION_CODES.O)
fun GardenTask.todaySubtitle(today: LocalDate): String {
    val late = ChronoUnit.DAYS.between(date, today)
    return when {
        isDone -> "Tamamlandı" + (completedAt?.let { " · ${it.toLocalTime()}" } ?: "")
        late > 0 -> "$late gün gecikti"
        else -> "Son gün bugün"
    }
}

@RequiresApi(Build.VERSION_CODES.O)
fun GardenTask.upcomingSubtitle(today: LocalDate): String {
    val days = ChronoUnit.DAYS.between(today, date)
    return "$days gün sonra"
}