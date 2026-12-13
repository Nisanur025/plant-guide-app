package com.example.plantguide.ui.screens.plantdetail.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.plantguide.ui.screens.plantdetail.data.PlantGuide
import com.example.plantguide.ui.theme.ActiveColor
import com.example.plantguide.ui.theme.CardColor
import com.example.plantguide.ui.theme.DarkGreen
import com.example.plantguide.ui.theme.MutedText
import com.example.plantguide.R
import com.example.plantguide.ui.components.DottedWave

@Composable
fun GuideTab(
    plantName: String,
    guide: PlantGuide,
    activeRoutineId: Int,
    onApplyRoutine: (Int) -> Unit
) {
    Box(Modifier.fillMaxWidth()) {
        DottedWave(
            Modifier
                .align(Alignment.TopCenter)
                .offset(y = 160.dp)
                .fillMaxWidth()
                .height(48.dp)
                .rotate(-9f)
        )

        Column(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (guide.tips.isNotEmpty()) {
                SectionTitle("$plantName Neyi Sever?")
                guide.tips.forEach { tip ->
                    InfoCard(tip.iconRes, tip.title, tip.description)
                }
            }


            if (guide.routines.isNotEmpty()) {
                SectionTitle("Bakım Şablonu")
                guide.routines.forEach { routine ->
                    val isActive = routine.id == activeRoutineId
                    InfoCard(
                        iconRes = routine.iconRes,
                        title = routine.title,
                        description = routine.description,
                        color = if (isActive) ActiveColor else CardColor,
                        trailing = {
                            Text(
                                text = if (isActive) "Aktif" else "Uygula",
                                color = DarkGreen,
                                fontSize = 12.sp,
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .background(if (isActive) Color.White else ActiveColor)
                                    .clickable(enabled = !isActive) { onApplyRoutine(routine.id) }
                                    .padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                    )
                }
            }
            if (guide.problems.isNotEmpty()) {
                SectionTitle("Dikkat Edilecek Sorunlar")
                guide.problems.forEach { problem ->
                    InfoCard(problem.iconRes, problem.title, problem.description)
                }
            }
            GuideBanner(imageRes = R.drawable.banner_guide)

        }
    }
}

@Composable
fun SectionTitle(text: String) {
    Text(
        text = text,
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 18.sp,
        modifier = Modifier.padding(top = 8.dp)
    )
}

@Composable
private fun InfoCard(
    iconRes: Int,
    title: String,
    description: String,
    color: Color = CardColor,
    accent: Accent = accentForIcon(iconRes),   //renk ikondan otomatik gelir
    trailing: @Composable () -> Unit = {}
) {
    val shape = RoundedCornerShape(18.dp)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(elevation = 3.dp, shape = shape)
            .background(color, shape)
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Box(
            Modifier.size(40.dp).background(accent.soft, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(iconRes),
                contentDescription = null,
                tint = accent.color,
                modifier = Modifier.size(22.dp)
            )
        }
        Column(Modifier.weight(1f)) {
            Text(title, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
            Text(description, color = MutedText, fontSize = 12.sp, lineHeight = 16.sp)
        }
        trailing()
    }
}
@Composable
fun GuideBanner(@DrawableRes imageRes: Int) {
    Image(
        painter = painterResource(imageRes),
        contentDescription = "Bitkilerini tanı, ihtiyacını öğren, bakımı kolaylaştır.",
        contentScale = ContentScale.FillWidth,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 0.dp, vertical = 10.dp)
            .clip(RoundedCornerShape(20.dp))
    )
}
