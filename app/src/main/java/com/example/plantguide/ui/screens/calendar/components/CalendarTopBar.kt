package com.example.plantguide.ui.screens.calendar.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.plantguide.R
import com.example.plantguide.ui.theme.CellBg
import com.example.plantguide.ui.theme.DarkGreen


@Composable
fun CalendarTopBar() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(R.drawable.ic_calendar_leaf),
            contentDescription = null,
            modifier = Modifier.size(44.dp)
        )
        Spacer(Modifier.width(10.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                "Takvim",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = DarkGreen
            )
            Text(
                "Bahçenin zaman planı, bitkilerine göre",
                fontSize = 13.5.sp,
                color = Color(0xFF5B634F)
            )
        }
        Box {
            Surface(
                onClick = { /* bildirimler */ },
                shape = CircleShape,
                color = Color.White,
                shadowElevation = 4.dp,
                modifier = Modifier.size(48.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        painter = painterResource(R.drawable.ic_notification),
                        contentDescription = "Bildirimler",
                        tint = DarkGreen,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
            // Kırmızı nokta
            Box(
                Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 9.dp, end = 10.dp)
                    .size(10.dp)
                    .border(2.dp, CellBg, CircleShape)
                    .background(Color(0xFFD8442F), CircleShape)
            )
        }
    }
}