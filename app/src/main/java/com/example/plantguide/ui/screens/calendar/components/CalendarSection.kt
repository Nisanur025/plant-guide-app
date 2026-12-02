package com.example.plantguide.ui.screens.calendar.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.annotation.DrawableRes
import androidx.compose.material3.Icon
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.plantguide.ui.theme.CellBg
import com.example.plantguide.ui.theme.DarkGreen
import com.example.plantguide.ui.theme.EventType

@Composable
fun RoundNavButton(@DrawableRes iconRes: Int, description: String, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        shape = CircleShape,
        color = CellBg,
        shadowElevation = 4.dp,
        modifier = Modifier.size(44.dp)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                painter = painterResource(iconRes),
                contentDescription = description,
                tint = DarkGreen,
                modifier = Modifier.size(22.dp)
            )
        }
    }
}
// alttaki açıklama
@Composable
fun Legend(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(18.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically
    ) {
        EventType.entries.forEach {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(10.dp).background(it.color, CircleShape))
                Spacer(Modifier.width(6.dp))
                Text(
                    text = it.shortLabel,
                    fontSize = 12.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkGreen,
                    maxLines = 1
                )
            }
        }
    }
}

//  Etiket renkleri
val EventType.tagBg: Color
    get() = when (this) {
        EventType.EKIM -> Color(0xFFD5E0C3)
        EventType.BAKIM -> Color(0xFFFBE3A8)
        EventType.HASAT -> Color(0xFFEBD3F2)
    }

val EventType.tagFg: Color
    get() = when (this) {
        EventType.EKIM -> Color(0xFF26401F)
        EventType.BAKIM -> Color(0xFF5A3F05)
        EventType.HASAT -> Color(0xFF4F1F61)
    }

val SubText = Color(0xFF5B634F)

