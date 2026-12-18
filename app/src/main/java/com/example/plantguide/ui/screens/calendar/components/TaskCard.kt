package com.example.plantguide.ui.screens.calendar.components

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.plantguide.R
import com.example.plantguide.ui.theme.BodyText
import com.example.plantguide.ui.theme.CellBg
import com.example.plantguide.ui.theme.DarkGreen
import com.example.plantguide.ui.theme.EventType
import com.example.plantguide.ui.theme.PoppinsFamily
import java.time.LocalDate


//Görev kartı
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun TaskCard(
    task: GardenTask,
    onToggle: () -> Unit,
    today: LocalDate,
    modifier: Modifier = Modifier
) {
    val isOverdue = !task.isDone && task.date.isBefore(today)
    val shape = RoundedCornerShape(18.dp)
    val overdueColor = Color(0xFFD64545)

    Row(
        modifier = modifier
            .fillMaxWidth()
            .then(
                if (isOverdue) Modifier
                    .drawBehind {
                        // Çok hafif dış glow
                        val radius = 18.dp.toPx()
                        for (i in 1..2) {
                            val spread = i * 1.dp.toPx()
                            drawRoundRect(
                                color = overdueColor.copy(alpha = 0.05f),
                                topLeft = Offset(-spread, -spread),
                                size = Size(size.width + spread * 3, size.height + spread * 3),
                                cornerRadius = CornerRadius(radius + spread)
                            )
                        }
                    }
                else Modifier.shadow(2.dp, shape)
            )
            .background(CellBg, shape)
            .then(
                if (isOverdue) Modifier.border(1.dp, overdueColor.copy(alpha = 0.25f), shape)
                else Modifier
            )
            .padding(start = 2.dp, end = 12.dp, top = 8.dp, bottom = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(44.dp)
                .clickable(role = Role.Checkbox, onClick = onToggle),
            contentAlignment = Alignment.Center
        ) {
            if (task.isDone) {
                Box(
                    modifier = Modifier.size(26.dp).background(DarkGreen, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_check),
                        contentDescription = "Tamamlandı",
                        tint = Color.White,
                        modifier = Modifier.size(14.dp)
                    )
                }
            } else {
                Box(
                    modifier = Modifier
                        .size(26.dp)
                        .background(Color.White, CircleShape)
                        .border(2.dp, Color(0xFF7C8A6E), CircleShape)
                )
            }
        }
        Spacer(Modifier.width(8.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = task.title,
                fontFamily = PoppinsFamily,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color = BodyText,
                textDecoration = if (task.isDone) TextDecoration.LineThrough else null
            )
            Text(
                text = task.todaySubtitle(today),
                fontFamily = PoppinsFamily,
                fontSize = 12.5.sp,
                fontWeight = FontWeight.Normal,
                color = SubText
            )
        }
        Spacer(Modifier.width(8.dp))
        TypeTag(task.type)
    }
}

@Composable
fun TypeTag(type: EventType) {
    Text(
        text = type.shortLabel,
        fontFamily = PoppinsFamily,
        fontSize = 11.5.sp,
        fontWeight = FontWeight.SemiBold,
        color = type.tagFg,
        modifier = Modifier
            .background(type.tagBg, CircleShape)
            .padding(horizontal = 10.dp, vertical = 5.dp)
    )
}