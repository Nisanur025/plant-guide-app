package com.example.plantguide.ui.screens.plantdetail.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import com.example.plantguide.ui.theme.CardColor
import com.example.plantguide.R
import com.example.plantguide.ui.screens.plantdetail.data.PhotoAnalysis
import com.example.plantguide.ui.screens.plantdetail.data.Reminder
import com.example.plantguide.ui.theme.DarkGreen
import com.example.plantguide.ui.theme.DividerColor
import com.example.plantguide.ui.theme.LoraFontFamily
import com.example.plantguide.ui.theme.MutedText

// Ortak kart kalıbı
@Composable
fun SectionCard(
    @DrawableRes icon: Int,
    title: String,
    actionText: String,
    onActionClick: () -> Unit = {},
    content: @Composable ColumnScope.() -> Unit // Kartın içine konacak arayüz
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = CardColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    painter = painterResource(icon),
                    contentDescription = null,
                    tint = DarkGreen,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(Modifier.width(10.dp))
                Text(
                    title,
                    fontFamily = LoraFontFamily,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp,
                    modifier = Modifier.weight(1f)
                )
                TextButton(onClick = onActionClick) {
                    Text(
                        actionText,
                        fontSize = 12.sp,
                        color = MutedText
                    )
                }
            }
            content()
        }
    }
}

@Composable
fun PhotoAnalysisCard(
    analysis: PhotoAnalysis,
    onSeeAllClick: () -> Unit,
    onGalleryClick: () -> Unit,
    onCameraClick: () -> Unit
) {
    SectionCard(
        R.drawable.ic_camera,
        "Son Fotoğraf Analizi",
        "Tümünü Gör >",
        onActionClick = onSeeAllClick
    ) {
        Row {
            Image(
                painter = painterResource(analysis.photoRes),
                contentDescription = analysis.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(96.dp)
                    .clip(RoundedCornerShape(16.dp))
            )
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    analysis.description,
                    fontSize = 12.sp,
                    lineHeight = 17.sp,
                    color = MutedText
                )
            }
        }
        Spacer(Modifier.height(12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            OutlinedButton(
                onClick = onGalleryClick,
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(horizontal = 8.dp)
            ) { Text("Galeriden Yükle", color = DarkGreen, fontSize = 12.sp) }
            Button(
                onClick = onCameraClick,
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(containerColor = DarkGreen),
                contentPadding = PaddingValues(horizontal = 8.dp)
            ) { Text("Yeni Fotoğraf", fontSize = 12.sp) }


        }
    }

}

@Composable
fun ReminderCard(reminder: Reminder, onSeeAllClick: () -> Unit, addReminderClick: () -> Unit) {
    val accent = accentForIcon(R.drawable.ic_drop)

    SectionCard(
        R.drawable.ic_notification,
        "Bildirimler",
        "Tümünü Gör >",
        onActionClick = onSeeAllClick
    ) {
        Column(modifier = Modifier.fillMaxWidth()){
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier
                        .size(40.dp)
                        .background(accent.soft, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_drop),
                        contentDescription = null,
                        tint = accent.color,
                        modifier = Modifier.size(22.dp)
                    )
                }
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(reminder.title, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                    Text(reminder.time, fontSize = 12.sp, color = MutedText)
                }
                Text(
                    reminder.badge,
                    fontSize = 11.sp,
                    color = Color(0xFF9A6420),
                    modifier = Modifier
                        .background(Color(0xFFF8E3C4), CircleShape)
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }
            HorizontalDivider(
                modifier= Modifier.padding(vertical = 12.dp),
                thickness = 1.dp,
                color = DividerColor
            )
            Button(
                onClick = addReminderClick,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .height(42.dp),
                contentPadding = PaddingValues(horizontal = 24.dp, vertical = 5.dp),
                colors = ButtonDefaults.buttonColors(containerColor = DarkGreen)
            ) {
                Icon(
                    painter= painterResource(R.drawable.ic_plus),
                    contentDescription = "Yeni hatırlatıcı ekle",
                    tint = Color.White,
                    modifier = Modifier
                        .size(20.dp)
                        .padding(end = 5.dp)
                )
                Text("Hatırlarıcı Ekle", fontSize = 12.sp)
            }
        }

    }
}

@Composable
fun QuoteBanner(@DrawableRes imageRes: Int) {
    Image(
        painter = painterResource(imageRes),
        contentDescription = "Bitkilerinle ilgilenmek hayatına iyi gelir",
        contentScale = ContentScale.FillWidth,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .clip(RoundedCornerShape(20.dp))
    )
}