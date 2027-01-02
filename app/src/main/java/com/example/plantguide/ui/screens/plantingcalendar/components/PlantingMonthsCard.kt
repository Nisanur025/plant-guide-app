package com.example.plantguide.ui.screens.plantingcalendar.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.plantguide.ui.theme.CardBorder
import com.example.plantguide.ui.theme.CardColor
import com.example.plantguide.ui.theme.DarkGreen
import com.example.plantguide.ui.theme.HoneyBorder
import com.example.plantguide.ui.theme.LoraFontFamily
import com.example.plantguide.ui.theme.PoppinsFamily
import com.example.plantguide.ui.theme.ScanGold
import com.example.plantguide.ui.theme.SoftGreen

@Composable
fun PlantingMonthsCard(
    modifier: Modifier = Modifier,
    plantName: String = "Ispanak",
    plantingMethod: String = "Tohum",
    dotColor: Color = ScanGold,
    activeMonths: List<Int> = listOf(1, 2, 3, 10, 11, 12),
    seedLeadWeeks: Int? = null,
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 5.dp),
        color = CardColor,
        shape = RoundedCornerShape(24.dp),
        border = BorderStroke(1.dp, CardBorder)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 15.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(14.dp)
                        .clip(CircleShape)
                        .background(dotColor)
                )
                Text(
                    text = plantName,
                    modifier = Modifier.weight(1f),
                    fontFamily = LoraFontFamily,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp,
                    color = DarkGreen,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                if (plantingMethod.isNotBlank()) {
                    PlantingMethodChip(method = plantingMethod)
                }
            }

            MonthCardSmall(
                activeMonths = activeMonths
            )
            if (seedLeadWeeks != null) {
                Text(
                    text = "Tohumdan yetiştirecekseniz fide dikiminden yaklaşık $seedLeadWeeks hafta önce tohum ekin.",
                    fontFamily = PoppinsFamily,
                    fontSize = 11.sp,
                    color = DarkGreen,
                    modifier = Modifier.padding(horizontal = 14.dp)
                )
            }
        }
    }
}


// Küçük aylar
@Composable
fun MonthCardSmall(
    activeMonths: List<Int>,
    modifier: Modifier = Modifier
) {
    val months = listOf(
        "O", "Ş", "M", "N", "M", "H",
        "T", "A", "E", "E", "K", "A"
    )

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(3.dp)
    ) {
        months.forEachIndexed { index, label ->
            val monthNumber = index + 1 // 1 = Ocak, 12 = Aralık
            val isActive = monthNumber in activeMonths

            val bgColor = if (isActive) DarkGreen else SoftGreen
            val textColor = if (isActive) Color.White else DarkGreen
            val borderColor = if (isActive) HoneyBorder else CardBorder

            Surface(
                modifier = Modifier.weight(1f),
                color = bgColor,
                shape = RoundedCornerShape(8.dp),
                border = BorderStroke(0.8.dp, borderColor)
            ) {
                Text(
                    text = label,
                    fontFamily = PoppinsFamily,
                    modifier = Modifier.padding(vertical = 7.dp),
                    textAlign = TextAlign.Center,
                    color = textColor,
                    fontSize = 11.sp,
                    maxLines = 1,
                    softWrap = false
                )
            }
        }
    }
}
@Composable
fun PlantingMethodChip(
    method: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.wrapContentWidth(),
        shape = RoundedCornerShape(50),
        color = SoftGreen
    ) {
        Text(
            text = method,
            fontFamily = PoppinsFamily,
            fontSize = 11.sp,
            fontWeight = FontWeight.Medium,
            maxLines = 1,
            softWrap = false,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            color = DarkGreen
        )
    }
}
@Composable
@Preview(showBackground = true)
fun PlantingMonthsPreview() {
    PlantingMonthsCard()
}