package com.example.plantguide.ui.screens.calendar.components

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.plantguide.ui.theme.DarkGreen
import com.example.plantguide.ui.theme.EventType
import com.example.plantguide.ui.theme.LoraFontFamily
import com.example.plantguide.ui.theme.PoppinsFamily
import java.time.LocalDate
import java.time.format.TextStyle

@RequiresApi(Build.VERSION_CODES.O)
fun LazyListScope.dayList(
    date: LocalDate,
    today: LocalDate,
    dayTasks: List<GardenTask>,
    onToggle: (Long) -> Unit
) {
    item(key = "day-header") { DayHeader(date, dayTasks) }
    items(dayTasks, key = { it.id }) { task ->
        TaskCard(
            task = task,
            today = today,
            onToggle = { onToggle(task.id) },
            modifier = Modifier.padding(bottom = 10.dp)
        )
    }
}
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun DayHeader(date: LocalDate, dayTasks: List<GardenTask>) {
    val done = dayTasks.count { it.isDone }
    val total = dayTasks.size
    val monthName = date.month.getDisplayName(TextStyle.FULL_STANDALONE, TrLocale)
    val dayName = date.dayOfWeek.getDisplayName(TextStyle.FULL, TrLocale)
    val prefix = if (date == LocalDate.now()) "Bugün · " else ""

    Column(modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)) {
        Text(
            text = "${date.dayOfMonth} $monthName $dayName",
            fontFamily = LoraFontFamily,
            fontSize = 19.sp,
            fontWeight = FontWeight.SemiBold,
            color = DarkGreen
        )
        Text(
            text = if (total == 0) "${prefix}Görev yok" else "$prefix$done / $total tamamlandı",
            fontFamily = PoppinsFamily,
            fontSize = 12.5.sp,
            fontWeight = FontWeight.Normal,
            color = SubText
        )
        if (total > 0) {
            Spacer(Modifier.height(8.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFE1DAC4))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(done / total.toFloat())
                        .fillMaxHeight()
                        .background(EventType.EKIM.color, CircleShape)
                )
            }
        }
    }
}