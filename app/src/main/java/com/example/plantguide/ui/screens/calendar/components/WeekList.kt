package com.example.plantguide.ui.screens.calendar.components

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.plantguide.data.TaskRepository
import com.example.plantguide.ui.theme.BodyText
import com.example.plantguide.ui.theme.DarkGreen
import java.time.LocalDate
import java.time.format.TextStyle

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun WeekDayRow(
    date: LocalDate,
    dayTasks: List<GardenTask>,
    isSelected: Boolean,
    today: LocalDate,
    onDayClick: (LocalDate) -> Unit,
    onToggle: (Long) -> Unit
) {
    var taskToDelete by remember { mutableStateOf<GardenTask?>(null) }

    Row(
        modifier = Modifier.fillMaxWidth().padding(bottom = 14.dp),
        verticalAlignment = Alignment.Top
    ) {
        Column(
            modifier = Modifier
                .width(48.dp)
                .clip(RoundedCornerShape(12.dp))
                .clickable { onDayClick(date) }
                .padding(vertical = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = date.dayOfWeek.getDisplayName(TextStyle.SHORT, TrLocale),
                fontSize = 12.5.sp,
                fontWeight = FontWeight.ExtraBold,
                color = DarkGreen
            )
            Spacer(Modifier.height(4.dp))
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .background(if (isSelected) DarkGreen else Color.Transparent, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = date.dayOfMonth.toString(),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isSelected) Color.White else BodyText
                )
            }
        }
        Spacer(Modifier.width(8.dp))
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            if (dayTasks.isEmpty()) {
                Text(
                    text = "Görev yok",
                    fontSize = 13.sp,
                    color = SubText,
                    modifier = Modifier.padding(top = 22.dp)
                )
            } else {
                dayTasks.forEach { task ->
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(16.dp))
                            .combinedClickable(
                                onClick = {},
                                onLongClickLabel = "Görevi sil",
                                onLongClick = { taskToDelete = task }
                            )
                    ) {
                        TaskCard(task = task, today = today, onToggle = { onToggle(task.id) })
                    }
                }
            }
        }
    }

    taskToDelete?.let { task ->
        DeleteTaskDialog(
            title = task.title,
            onConfirm = { TaskRepository.delete(task.id) },
            onDismiss = { taskToDelete = null }
        )
    }
}

@RequiresApi(Build.VERSION_CODES.O)
fun LazyListScope.weekList(
    weekStart: LocalDate,
    tasks: List<GardenTask>,
    selected: LocalDate,
    today: LocalDate,
    onDayClick: (LocalDate) -> Unit,
    onToggle: (Long) -> Unit
) {
    for (i in 0..6) {
        val date = weekStart.plusDays(i.toLong())
        item(key = "week-$date") {
            WeekDayRow(
                date = date,
                dayTasks = tasks.filter { it.date == date },
                today = today,
                isSelected = date == selected,
                onDayClick = onDayClick,
                onToggle = onToggle
            )
        }
    }
}