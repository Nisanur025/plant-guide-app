package com.example.plantguide.ui.screens.home.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.plantguide.R
import com.example.plantguide.ui.theme.CardBorder
import com.example.plantguide.ui.theme.CardColor
import com.example.plantguide.ui.theme.CareChipBg
import com.example.plantguide.ui.theme.DarkGreen
import com.example.plantguide.ui.theme.HoneyBorder
import com.example.plantguide.ui.theme.HoneyEnd
import com.example.plantguide.ui.theme.HoneyIcon
import com.example.plantguide.ui.theme.HoneyIconBg
import com.example.plantguide.ui.theme.HoneyStart
import com.example.plantguide.ui.theme.LoraFontFamily
import com.example.plantguide.ui.theme.PoppinsFamily
import com.example.plantguide.ui.theme.SageBorder
import com.example.plantguide.ui.theme.SageEnd
import com.example.plantguide.ui.theme.SageIconBg
import com.example.plantguide.ui.theme.SageStart
import com.example.plantguide.ui.theme.TextDark
import com.example.plantguide.ui.theme.TextMuted
import com.example.plantguide.ui.theme.red

@Composable
fun GardenOverviewSection(
    totalPlants: Int,
    healthPercent: Int,
    healthLabel: String,
    balancedPlants: Int,
    needCareCount: Int,
    plantingSubtitle: String,
    journalSubtitle: String,
    onHealthClick: () -> Unit,
    onPlantingCalendarClick: () -> Unit,
    onJournalClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        // Başlık satırı
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_leaf),
                contentDescription = null,
                tint = DarkGreen,
                modifier = Modifier.size(24.dp)
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = "Bahçenin Durumu",
                fontFamily = LoraFontFamily,
                fontSize = 19.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextDark,
                modifier = Modifier.weight(1f)
            )
            Text(
                text = "$totalPlants Toplam Bitki",
                fontFamily = PoppinsFamily,
                fontSize = 12.sp,
                fontWeight = FontWeight.Normal,
                color = TextMuted
            )
        }

        Spacer(Modifier.height(10.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(IntrinsicSize.Min),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            HealthCard(
                percent = healthPercent,
                label = healthLabel,
                balancedPlants = balancedPlants,
                needCareCount = needCareCount,
                onClick = onHealthClick,
                modifier = Modifier
                    .weight(1.15f)
                    .fillMaxHeight()
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                LinkCard(
                    title = "Ekim Takvimi",
                    subtitle = plantingSubtitle,
                    iconRes = R.drawable.ic_planting_calendar,
                    gradientStart = SageStart,
                    gradientEnd = SageEnd,
                    borderColor = SageBorder,
                    iconBackground = SageIconBg,
                    iconTint = DarkGreen,
                    onClick = onPlantingCalendarClick,
                    modifier = Modifier.weight(1f)
                )
                LinkCard(
                    title = "Bakım Notlarım",
                    subtitle = journalSubtitle,
                    iconRes = R.drawable.ic_garden_journal,
                    gradientStart = HoneyStart,
                    gradientEnd = HoneyEnd,
                    borderColor = HoneyBorder,
                    iconBackground = HoneyIconBg,
                    iconTint = HoneyIcon,
                    onClick = onJournalClick,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun HealthCard(
    percent: Int,
    label: String,
    balancedPlants: Int,
    needCareCount: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.clip(RoundedCornerShape(28.dp)).clickable(onClick = onClick),
        shape = RoundedCornerShape(28.dp),
        color = CardColor,
        border = BorderStroke(1.dp, CardBorder),
        shadowElevation = 4.dp
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                text = "Genel Sağlık",
                fontFamily = LoraFontFamily,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextMuted
            )

            Spacer(Modifier.height(18.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.size(64.dp), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(
                        progress = { percent / 100f },
                        modifier = Modifier.fillMaxHeight().fillMaxWidth(),
                        color = DarkGreen,
                        trackColor = Color(0xFFE3E8D3),
                        strokeWidth = 7.dp
                    )
                    Text(
                        text = "%$percent",
                        fontFamily = PoppinsFamily,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextDark
                    )
                }
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(
                        text = label,
                        fontFamily = LoraFontFamily,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = TextDark
                    )
                    Text(
                        text = "$balancedPlants bitki dengede",
                        fontFamily = PoppinsFamily,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Normal,
                        color = TextMuted
                    )
                }
            }

            Spacer(Modifier.height(20.dp))

            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(14.dp))
                    .background(CareChipBg)
                    .padding(horizontal = 10.dp, vertical = 5.dp)
            ) {
                Text(
                    text = "$needCareCount Bakım Gerekiyor",
                    fontFamily = PoppinsFamily,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium,
                    color = red
                )
            }
        }
    }
}

@Composable
private fun LinkCard(
    title: String,
    subtitle: String,
    iconRes: Int,
    gradientStart: Color,
    gradientEnd: Color,
    borderColor: Color,
    iconBackground: Color,
    iconTint: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(24.dp),
        color = Color.Transparent,
        border = BorderStroke(1.dp, borderColor),
        shadowElevation = 2.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.linearGradient(listOf(gradientStart, gradientEnd)))
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                // Yuvarlak ikon zemini: karta renk kimliği verir
                Box(
                    modifier = Modifier
                        .size(30.dp)
                        .clip(CircleShape)
                        .background(iconBackground),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(iconRes),
                        contentDescription = null,
                        tint = iconTint,
                        modifier = Modifier.size(18.dp)
                    )
                }
                Spacer(Modifier.weight(1f))
                Icon(
                    painter = painterResource(R.drawable.ic_arrow_right),
                    contentDescription = null,
                    tint = iconTint,
                    modifier = Modifier.size(18.dp)
                )
            }
            Spacer(Modifier.height(6.dp))
            Text(
                text = title,
                fontFamily = LoraFontFamily,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextDark
            )
            Text(
                text = subtitle,
                fontFamily = PoppinsFamily,
                fontSize = 11.sp,
                fontWeight = FontWeight.Normal,
                color = TextMuted
            )
        }
    }
}