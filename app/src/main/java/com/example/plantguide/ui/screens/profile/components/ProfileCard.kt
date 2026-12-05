package com.example.plantguide.ui.screens.profile.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.plantguide.R
import com.example.plantguide.ui.theme.DarkGreen
@Composable
fun ProfileCard(
    name: String = "Nisanur Türkmen",
    subtitle: String = "Bitkilerle dolu bir yaşam",
    onEditClick: () -> Unit = {}
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 24.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        ProfileAvatar()

        Spacer(Modifier.width(16.dp))

        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = name,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1B4D1B)
                )
                Spacer(Modifier.width(6.dp))
                Icon(
                    painter = painterResource(R.drawable.ic_leaf),
                    contentDescription = "",
                    tint = DarkGreen,
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(Modifier.height(2.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = subtitle,
                    fontSize = 14.sp,
                    color = Color(0xFF6B6B5E)
                )
                Spacer(Modifier.width(4.dp))
            }

            Spacer(Modifier.height(14.dp))

            Surface(
                onClick = onEditClick,
                shape = RoundedCornerShape(50),
                color = Color(0xFFDDE8D0),
                border = BorderStroke(1.dp, Color(0xFFB9CBA5))
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 18.dp, vertical = 9.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_edit),
                        contentDescription = null,
                        tint = Color(0xFF1B4D1B),
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = "Profili Düzenle",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF1B4D1B)
                    )
                }
            }
        }
    }
}

@Composable
private fun ProfileAvatar() {
    val circleSize = 100.dp
    val boxSize = 124.dp

    Box(modifier = Modifier.size(boxSize)) {

        // Sol üstteki üç çizgi
        SparkLines(
            modifier = Modifier.fillMaxSize(),
            circleRadius = circleSize / 2
        )

        // Yeşil daire + halka + kız
        Box(
            modifier = Modifier
                .size(circleSize)
                .align(Alignment.BottomEnd)
                .border(2.dp, Color(0xFFE9EFDF), CircleShape)
                .padding(4.dp)
                .clip(CircleShape)
                .background(Color(0xFFDCE6CF))
        ) {
            Image(
                painter = painterResource(R.drawable.girl),
                contentDescription = "Profil fotoğrafı",
                contentScale = ContentScale.Fit,
                alignment = Alignment.BottomCenter,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}
