package com.example.plantguide.ui.screens.calendar.components

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.plantguide.R
import com.example.plantguide.ui.theme.HoneyBorder
import com.example.plantguide.ui.theme.HoneyEnd
import com.example.plantguide.ui.theme.HoneyIcon
import com.example.plantguide.ui.theme.HoneyIconBg
import com.example.plantguide.ui.theme.HoneyStart
import com.example.plantguide.ui.theme.LoraFontFamily
import com.example.plantguide.ui.theme.MutedText
import com.example.plantguide.ui.theme.PoppinsFamily
import com.example.plantguide.ui.theme.TextDark
import java.time.LocalDate


private val CalendarNotesCardGradient = Brush.linearGradient(
    listOf(
        HoneyStart,
        HoneyEnd
    )
)

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun PlantNotesCard(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    illustrationRes: Int = R.drawable.ic_plant_note
) {
    val shape = RoundedCornerShape(22.dp)
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(CalendarNotesCardGradient)
            .border(1.dp, HoneyBorder, shape)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(illustrationRes),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier.size(60.dp)
            )

            Spacer(Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Bakım Notların",
                    fontSize = 17.sp,
                    color = TextDark,
                    fontWeight = FontWeight.Bold,
                    fontFamily = LoraFontFamily
                )
                Text(
                    text = "Yeşilin günlüğünü sen tut.",
                    fontSize = 13.sp,
                    color = MutedText,
                    fontFamily = PoppinsFamily
                )
            }

            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(HoneyIconBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_chevron_right),
                    contentDescription = "Notları aç",
                    tint = HoneyIcon
                )
            }
        }
    }
}