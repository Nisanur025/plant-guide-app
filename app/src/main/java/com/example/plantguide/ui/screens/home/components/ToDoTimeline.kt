package com.example.plantguide.ui.screens.home.components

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
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.plantguide.ui.screens.home.data.TodoTask
import com.example.plantguide.ui.screens.home.data.TodoType
import com.example.plantguide.ui.theme.LoraFontFamily
import com.example.plantguide.ui.theme.MutedText
import com.example.plantguide.ui.theme.PoppinsFamily
import com.example.plantguide.ui.theme.ScanGold
import com.example.plantguide.ui.theme.ScanGoldButton
import com.example.plantguide.ui.theme.TextDark


private fun TodoType.timelineStyle(): Pair<String, Color> = when (this) {
    TodoType.ACIL -> "ACİL" to Color(0xFFEF8A3C)
    TodoType.HATIRLATMA -> "HATIRLATMA" to Color(0xFF3E9B5F)
    TodoType.YAKLASAN -> "YAKLAŞAN" to Color(0xFFC9A93B)
    TodoType.SULAMA -> "SULAMA" to Color(0xFF1976D2)
    TodoType.GUBRE -> "GÜBRE" to Color(0xFFF57C00)
    TodoType.BUDAMA -> "BUDAMA" to Color(0xFFC2185B)
    else -> "BAKIM" to Color(0xFF388E3C)
}

@Composable
fun TodoTimeline(
    tasks: List<TodoTask>,
    onToggle: (TodoTask) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        tasks.forEachIndexed { index, task ->
            TodoTimelineItem(
                task = task,
                isFirst = index == 0,
                isLast = index == tasks.lastIndex,
                onToggle = { onToggle(task) }
            )
        }
    }
}

@Composable
private fun TodoTimelineItem(
    task: TodoTask,
    isFirst: Boolean,
    isLast: Boolean,
    onToggle: () -> Unit
) {
    val (label, color) = task.type.timelineStyle()

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min),
        verticalAlignment = Alignment.Top
    ) {
        // Saat
        Text(
            text = task.time.ifBlank { "--:--" },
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

        // Başlık + açıklama
        Column(
            modifier = Modifier
                .weight(1f)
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
                text = task.subtitle,
                fontSize = 13.sp,
                color = MutedText,
                fontFamily = PoppinsFamily
            )
        }

        // Etiket + onay dairesi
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
                color = color
            )
            CheckCircle(done = task.isDone, onClick = onToggle)
        }
    }
}