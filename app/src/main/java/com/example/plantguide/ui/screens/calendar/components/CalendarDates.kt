package com.example.plantguide.ui.screens.calendar.components

import CalendarMode
import android.os.Build
import androidx.annotation.RequiresApi
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.TextStyle
import java.util.Locale

val TrLocale: Locale = Locale.forLanguageTag("tr")

@RequiresApi(Build.VERSION_CODES.O)
fun weekStartOf(date: LocalDate): LocalDate =
    date.minusDays((date.dayOfWeek.value - 1).toLong())   // Pazartesi

@RequiresApi(Build.VERSION_CODES.O)
fun headerTitle(mode: CalendarMode, month: YearMonth, selected: LocalDate): String {
    fun full(d: LocalDate): String =
        d.month.getDisplayName(TextStyle.FULL_STANDALONE, TrLocale)
    fun short(d: LocalDate): String =
        d.month.getDisplayName(TextStyle.SHORT_STANDALONE, TrLocale)

    return when (mode) {
        CalendarMode.AY -> "${full(month.atDay(1))} ${month.year}"
        CalendarMode.HAFTA -> {
            val s = weekStartOf(selected)
            val e = s.plusDays(6)
            if (s.month == e.month) "${s.dayOfMonth} – ${e.dayOfMonth} ${full(e)}"
            else "${s.dayOfMonth} ${short(s)} – ${e.dayOfMonth} ${short(e)}"
        }
    }
}