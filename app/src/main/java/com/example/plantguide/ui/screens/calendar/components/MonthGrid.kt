package com.example.plantguide.ui.screens.calendar.components

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.plantguide.ui.theme.BodyText
import com.example.plantguide.ui.theme.CellBg
import com.example.plantguide.ui.theme.CreamBg
import com.example.plantguide.ui.theme.DarkGreen
import com.example.plantguide.ui.theme.EventType
import com.example.plantguide.ui.theme.LightGreen
import com.example.plantguide.ui.theme.MutedText
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.TextStyle
import java.util.Locale
import kotlin.collections.chunked
import kotlin.collections.forEach


@RequiresApi(Build.VERSION_CODES.O)
fun buildMonthGrid(month: YearMonth): List<LocalDate>{
    val first =month.atDay(1)
    val offset = first.dayOfWeek.value -1 // pzt = 0, Pzr = 6
    val start = first.minusDays(offset.toLong())
    return List(42) {start.plusDays(it.toLong())}
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun DayCell(
    date: LocalDate,
    inCurrentMonth: Boolean,
    isSelected: Boolean,
    isHighlighted: Boolean,
    events: List<EventType>,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val bg = when {
        isSelected -> DarkGreen
        isHighlighted && inCurrentMonth -> LightGreen
        !inCurrentMonth -> Color.Transparent
        else -> CellBg
    }
    val textColor = when {
        isSelected -> Color.White
        !inCurrentMonth -> MutedText
        else -> BodyText
    }
    val shape = RoundedCornerShape(if (isSelected) 14.dp else 12.dp)

    Box(
        modifier = modifier
            .padding(2.dp)
            .height(44.dp)
            .then(
                if (isSelected) Modifier.shadow(
                    elevation = 6.dp,
                    shape = shape,
                    spotColor = DarkGreen
                ) else Modifier
            )
            .clip(shape)
            .background(bg)
            .clickable(enabled = inCurrentMonth, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = date.dayOfMonth.toString(),
                color = textColor,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )
            // nokta alanı
            Row(
                modifier = Modifier.height(5.dp),
                horizontalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                events.take(3).forEach {
                    Box(
                        Modifier
                            .size(5.dp)
                            .then(
                                if (isSelected) Modifier.border(1.dp, CreamBg, CircleShape)
                                else Modifier
                            )
                            .background(it.color, CircleShape)
                    )
                }
            }
        }
    }
}


@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun MonthGrid(
    month: YearMonth,
    selected: LocalDate?,
    highlighted: Set<LocalDate>,
    events: Map<LocalDate, List<EventType>>,
    onDayClick: (LocalDate) -> Unit
) {
    val days = remember(month) { buildMonthGrid(month) }

    Column {
        // Gün isimleri: Pzt Sal Çar ...
        Row(Modifier.fillMaxWidth()) {
            for (i in 0..6) {
                Text(
                    text = DayOfWeek.MONDAY.plus(i.toLong())
                        .getDisplayName(TextStyle.SHORT, Locale.forLanguageTag("tr")),
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center,
                    color = DarkGreen,
                    fontSize = 12.5.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }
        Spacer(Modifier.height(8.dp))

        days.chunked(7).forEach { week ->
            Row(Modifier.fillMaxWidth()) {
                week.forEach { date ->
                    DayCell(
                        date = date,
                        inCurrentMonth = YearMonth.from(date) == month,
                        isSelected = date == selected,
                        isHighlighted = date in highlighted,
                        events = events[date].orEmpty(),
                        onClick = { onDayClick(date) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}