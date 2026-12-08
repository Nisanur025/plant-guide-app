package com.example.plantguide.ui.screens.home.components

import com.example.plantguide.R
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.plantguide.ui.components.BotanicalDecoration
import com.example.plantguide.ui.theme.CellBg
import com.example.plantguide.ui.theme.DarkGreen
import com.example.plantguide.ui.theme.LeafGreen
import com.example.plantguide.ui.theme.TextMuted


@Composable
fun HomeHeader(
    hasUnread: Boolean = false,
    onNotificationClick: () -> Unit = {}
){
    Row(
        modifier =Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 24.dp),
        verticalAlignment =Alignment.Top
    ){
        Icon(
            painter = painterResource(id = R.drawable.ic_leaf),
            contentDescription = null,
            tint = LeafGreen,
            modifier = Modifier.size(44.dp)
        )
        Spacer(Modifier.width(8.dp))

        // Başlık
        Column(
            modifier = Modifier.weight(1f)
        ){
            Text("FloraMind", style = MaterialTheme.typography.titleLarge)
            Text("Akıllı Bahçe Asistanı" ,style = MaterialTheme.typography.bodyMedium, color = TextMuted)
            HandDrawUnderline(Modifier.width(150.dp))
        }
        BotanicalDecoration(
            imageRes = R.drawable.leaf_3,
            modifier = Modifier
                .align(Alignment.Top)
                .offset(x = 60.dp, y = (-52).dp)
                .height(70.dp),
            opacity = 0.65f
        )

        // bildirim ikonu
        Box {
            Surface(
                onClick = onNotificationClick,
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
            if (hasUnread) {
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
}