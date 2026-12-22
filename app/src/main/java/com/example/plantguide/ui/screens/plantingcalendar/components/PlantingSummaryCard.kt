package com.example.plantguide.ui.screens.plantingcalendar.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.plantguide.ui.components.TallWaveBg
import com.example.plantguide.ui.screens.myplants.components.SearchField
import com.example.plantguide.ui.theme.DarkGreen

private val MONTHS_SHORT = listOf(
    "Oca", "Şub", "Mar", "Nis", "May", "Haz",
    "Tem", "Ağu", "Eyl", "Eki", "Kas", "Ara"
)

private val ActiveMonthGold = Color(0xFFF2C14E)

@Composable
fun PlantingSummaryCard(
    count: Int,
    month: String,
    query: String,
    onQueryChange: (String) -> Unit,
    selectedMonthIndex: Int = 11, // 0 = Oca ... 11 = Ara
    onMonthSelect: (Int) -> Unit = {}
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 400.dp)
    ) {
        TallWaveBg(modifier = Modifier.matchParentSize())

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 28.dp, end = 28.dp, top = 70.dp, bottom = 52.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = "Takvim",
                modifier = Modifier
                    .background(Color(0xFFF3EDCF), RoundedCornerShape(50))
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                color = DarkGreen,
                fontSize = 13.sp
            )
            Spacer(Modifier.height(13.dp))
            Text(
                text = "$month ayında $count ürün ekilebilir.",
                color = Color.White,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )
            Spacer(Modifier.height(15.dp))
            SearchField(
                query = query,
                onQueryChange = onQueryChange,
                title= "Ürün ara. Örn: Domates",
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(15.dp))

            // 1. Satır: Oca - Haz
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                MONTHS_SHORT.take(6).forEachIndexed { index, label ->
                    MonthChip(
                        label = label,
                        selected = index == selectedMonthIndex,
                        onClick = { onMonthSelect(index) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            Spacer(Modifier.height(10.dp))

            // 2. Satır: Tem - Ara
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                MONTHS_SHORT.drop(6).forEachIndexed { offset, label ->
                    val index = 6 + offset
                    MonthChip(
                        label = label,
                        selected = index == selectedMonthIndex,
                        onClick = { onMonthSelect(index) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
private fun MonthChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val bgColor = if (selected) ActiveMonthGold else DarkGreen
    val textColor = if (selected) DarkGreen else Color.White

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(bgColor)
            .clickable(onClick = onClick)
            .padding(vertical = 10.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            color = textColor,
            fontSize = 12.sp,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
            maxLines = 1
        )
    }
}

@Composable
@Preview(showBackground = true)
fun PlantingSummaryCardPreview() {
    PlantingSummaryCard(
        count = 3,
        month = "Aralık",
        query = "",
        onQueryChange = {},
        selectedMonthIndex = 11
    )
}