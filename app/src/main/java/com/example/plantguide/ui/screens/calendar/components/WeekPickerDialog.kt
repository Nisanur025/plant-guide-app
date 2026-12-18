package com.example.plantguide.ui.screens.calendar.components

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.plantguide.R
import com.example.plantguide.ui.theme.CreamBg
import com.example.plantguide.ui.theme.LoraFontFamily
import com.example.plantguide.ui.theme.PoppinsFamily
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.TextStyle as JavaTextStyle
import java.time.temporal.WeekFields
import java.util.Locale

/**
 * Hafta seçici.
 *
 * @param initial   Şu an seçili gün (içinde bulunduğu hafta işaretli açılır)
 * @param today     "Bu hafta" etiketi için bugün
 * @param onConfirm Seçilen haftanın BAŞLANGIÇ günü (weekStartOf ile aynı gün) döner
 */
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun WeekPickerDialog(
    initial: LocalDate,
    today: LocalDate,
    onDismiss: () -> Unit,
    onConfirm: (LocalDate) -> Unit,
    accent: Color = MaterialTheme.colorScheme.primary,
    onAccent: Color = MaterialTheme.colorScheme.onPrimary
) {
    val trLocale = remember { Locale("tr", "TR") }
    val rowShape = RoundedCornerShape(12.dp)

    var shown by remember { mutableStateOf(YearMonth.from(initial)) }
    var pickedStart by remember { mutableStateOf(weekStartOf(initial)) }

    val currentWeekStart = weekStartOf(today)

    // Gösterilen ayla kesişen tüm haftalar
    val weeks = remember(shown) {
        val first = weekStartOf(shown.atDay(1))
        val last = weekStartOf(shown.atEndOfMonth())
        generateSequence(first) { it.plusWeeks(1) }
            .takeWhile { !it.isAfter(last) }
            .toList()
    }

    fun monthName(date: LocalDate, style: JavaTextStyle) =
        date.month.getDisplayName(style, trLocale)

    fun rangeLabel(start: LocalDate): String {
        val end = start.plusDays(6)
        return if (start.month == end.month) {
            "${start.dayOfMonth} – ${end.dayOfMonth} ${monthName(end, JavaTextStyle.FULL)}"
        } else {
            "${start.dayOfMonth} ${monthName(start, JavaTextStyle.SHORT)} – " +
                    "${end.dayOfMonth} ${monthName(end, JavaTextStyle.SHORT)}"
        }
    }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = CreamBg,
            shadowElevation = 8.dp
        ) {
            Column(modifier = Modifier.padding(20.dp)) {

                // AY SATIRI (sadece listeyi değiştirir)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    IconButton(onClick = { shown = shown.minusMonths(1) }) {
                        Icon(
                            painterResource(R.drawable.ic_chevron_left),
                            contentDescription = "Önceki ay"
                        )
                    }

                    Text(
                        text = "${shown.month.getDisplayName(JavaTextStyle.FULL, trLocale)} ${shown.year}",
                        fontFamily = LoraFontFamily,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 20.sp
                    )

                    IconButton(onClick = { shown = shown.plusMonths(1) }) {
                        Icon(
                            painterResource(R.drawable.ic_chevron_right),
                            contentDescription = "Sonraki ay"
                        )
                    }
                }

                Spacer(Modifier.height(12.dp))

                // HAFTA LİSTESİ
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    weeks.forEach { start ->
                        val isSelected = start == pickedStart
                        val isCurrent = start == currentWeekStart
                        val weekNo = start.get(WeekFields.ISO.weekOfWeekBasedYear())

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(rowShape)
                                .background(if (isSelected) accent else Color.Transparent)
                                .then(
                                    if (isCurrent && !isSelected)
                                        Modifier.border(1.dp, accent, rowShape)
                                    else Modifier
                                )
                                .clickable { pickedStart = start }
                                .padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "$weekNo. hafta",
                                fontFamily = PoppinsFamily,
                                fontSize = 12.sp,
                                color = if (isSelected) onAccent.copy(alpha = 0.8f)
                                else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                                modifier = Modifier.width(76.dp)
                            )

                            Text(
                                text = rangeLabel(start),
                                fontFamily = PoppinsFamily,
                                fontSize = 14.sp,
                                color = if (isSelected) onAccent
                                else MaterialTheme.colorScheme.onSurface,
                                fontWeight = if (isSelected) FontWeight.SemiBold
                                else FontWeight.Normal,
                                modifier = Modifier.weight(1f)
                            )

                            if (isCurrent) {
                                Text(
                                    text = "Bu hafta",
                                    fontFamily = PoppinsFamily,
                                    fontWeight = FontWeight.Medium,
                                    fontSize = 11.sp,
                                    color = if (isSelected) onAccent else accent
                                )
                            }
                        }
                    }
                }

                Spacer(Modifier.height(8.dp))

                // BUTONLAR
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(onClick = onDismiss) {
                        Text("İptal", fontFamily = PoppinsFamily, fontWeight = FontWeight.Medium)
                    }
                    TextButton(onClick = { onConfirm(pickedStart) }) {
                        Text("Tamam", fontFamily = PoppinsFamily, fontWeight = FontWeight.Medium)
                    }
                }
            }
        }
    }
}