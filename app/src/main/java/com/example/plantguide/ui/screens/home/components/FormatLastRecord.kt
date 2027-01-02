package com.example.plantguide.ui.screens.home.components

import android.os.Build
import androidx.annotation.RequiresApi
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

@RequiresApi(Build.VERSION_CODES.O)
fun formatLastRecord(noteDates: List<String>): String {
    val formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy")

    val lastDate = noteDates
        .mapNotNull { runCatching { LocalDate.parse(it, formatter) }.getOrNull() }
        .maxOrNull() ?: return "Henüz kayıt yok"

    val days = ChronoUnit.DAYS.between(lastDate, LocalDate.now())

    return when {
        days <= 0L -> "Son kayıt: Bugün"
        days == 1L -> "Son kayıt: Dün"
        else -> "Son kayıt: $days gün önce"
    }
}