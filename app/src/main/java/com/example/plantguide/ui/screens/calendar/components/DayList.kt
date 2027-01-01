package com.example.plantguide.ui.screens.calendar.components

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.plantguide.R
import com.example.plantguide.data.TaskRepository
import com.example.plantguide.ui.screens.home.components.CheckCircle
import com.example.plantguide.ui.theme.DarkGreen
import com.example.plantguide.ui.theme.EventType
import com.example.plantguide.ui.theme.LoraFontFamily
import com.example.plantguide.ui.theme.MutedText
import com.example.plantguide.ui.theme.PoppinsFamily
import com.example.plantguide.ui.theme.ScanGold
import com.example.plantguide.ui.theme.ScanGoldButton
import com.example.plantguide.ui.theme.TextDark
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle

@RequiresApi(Build.VERSION_CODES.O)
fun LazyListScope.dayList(
    date: LocalDate,
    today: LocalDate,
    dayTasks: List<GardenTask>,
    onToggle: (Long) -> Unit,
    onAddClick: () -> Unit
) {
    item(key = "day-header") { DayHeader(date, dayTasks, onAddClick) }
    itemsIndexed(dayTasks, key = { _, task -> task.id }) { index, task ->
        DayTimelineItem(
            task = task,
            today = today,
            isFirst = index == 0,
            isLast = index == dayTasks.lastIndex,
            onToggle = { onToggle(task.id) }
        )
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
private fun DayTimelineItem(
    task: GardenTask,
    today: LocalDate,
    isFirst: Boolean,
    isLast: Boolean,
    onToggle: () -> Unit
) {
    val label = when (task.type) {
        EventType.EKIM -> "EKİM"
        EventType.BAKIM -> "BAKIM"
        EventType.HASAT -> "HASAT"
        EventType.SULAMA -> "SULAMA"
        EventType.GENEL -> "GENEL"
    }
    val subtitle = if (task.date.isAfter(today)) task.upcomingSubtitle(today)
    else task.todaySubtitle(today)
    val time = task.time?.format(DateTimeFormatter.ofPattern("HH:mm")) ?: "--:--"
    var showDeleteDialog by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min),
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = time,
            fontSize = 12.sp,
            color = MutedText,
            modifier = Modifier
                .width(38.dp)
                .padding(top = 6.dp)
        )

        // Çizgi + nokta
        Box(
            modifier = Modifier
                .width(20.dp)
                .fillMaxHeight()
                .drawBehind {
                    val cx = size.width / 2f
                    val dotY = 16.dp.toPx()
                    val startY = if (isFirst) dotY else 0f
                    val endY = if (isLast) dotY else size.height
                    if (endY > startY) {
                        drawLine(
                            color = ScanGold,
                            start = Offset(cx, startY),
                            end = Offset(cx, endY),
                            strokeWidth = 1.5.dp.toPx()
                        )
                    }
                    drawCircle(color = ScanGoldButton, radius = 5.dp.toPx(), center = Offset(cx, dotY))
                }
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .clip(RoundedCornerShape(16.dp))
                .combinedClickable(
                    onClick = {},
                    onLongClickLabel = "Görevi sil",
                    onLongClick = { showDeleteDialog = true }
                )
                .padding(start = 12.dp, end = 8.dp, top = 2.dp, bottom = 28.dp)
        ) {
            Text(
                text = task.title,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = TextDark,
                fontFamily = LoraFontFamily
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = subtitle,
                fontSize = 13.sp,
                color = MutedText,
                fontFamily = PoppinsFamily
            )
        }

        Row(
            modifier = Modifier.padding(start = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = label,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 0.8.sp,
                color = task.type.color
            )
            CheckCircle(done = task.isDone, onClick = onToggle)
        }
    }
    if (showDeleteDialog) {
        DeleteTaskDialog(
            title = task.title,
            onConfirm = { TaskRepository.delete(task.id) },
            onDismiss = { showDeleteDialog = false }
        )
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun DayHeader(date: LocalDate, dayTasks: List<GardenTask>, onAddClick: () -> Unit) {
    val done = dayTasks.count { it.isDone }
    val total = dayTasks.size
    val monthName = date.month.getDisplayName(TextStyle.FULL_STANDALONE, TrLocale)
    val dayName = date.dayOfWeek.getDisplayName(TextStyle.FULL, TrLocale)
    val prefix = if (date == LocalDate.now()) "Bugün · " else ""

    Column(modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)) {
        // Solda tarih, sağda artı butonu
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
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
                    Text(
                        text = "Silmek için göreve basılı tut",
                        fontFamily = PoppinsFamily,
                        fontSize = 11.sp,
                        color = MutedText
                    )
                }
            }

            FloatingActionButton(
                onClick = onAddClick,
                containerColor = Color(0xFF2F5D3A),
                contentColor = Color.White,
                modifier = Modifier.size(44.dp)
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_plus),
                    contentDescription = "Görev ekle",
                    modifier = Modifier.size(22.dp)
                )
            }
        }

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