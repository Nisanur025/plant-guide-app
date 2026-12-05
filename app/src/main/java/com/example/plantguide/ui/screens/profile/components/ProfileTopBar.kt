package com.example.plantguide.ui.screens.profile.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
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
import com.example.plantguide.ui.components.BotanicalDecoration
import com.example.plantguide.ui.screens.home.components.HandDrawUnderline
import com.example.plantguide.ui.theme.DarkGreen

@Composable
fun ProfileTopBar() {

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ){
        Column(modifier = Modifier.weight(1f)){
            Text(
                "Profilim",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = DarkGreen
            )
            Text(
                "Bahçenle daha yakın ol",
                fontSize = 13.5.sp,
                color = Color(0xFF5B634F)
            )
            HandDrawUnderline(
                Modifier
                    .width(150.dp)
                    .offset(x = 30.dp, y = (-2).dp)
            )
        }
        // Ayarlar ikonu
        Box {
            Surface(
                onClick = { /* Ayarlar */ },
                shape = CircleShape,
                color = Color.White,
                shadowElevation = 4.dp,
                modifier = Modifier.size(48.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        painter = painterResource(R.drawable.ic_setting),
                        contentDescription = "Ayarlar",
                        tint = DarkGreen,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }
    }
}