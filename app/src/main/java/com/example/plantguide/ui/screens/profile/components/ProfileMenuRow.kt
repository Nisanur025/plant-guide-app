package com.example.plantguide.ui.screens.profile.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.plantguide.ui.theme.LabelColor
import com.example.plantguide.ui.theme.LoraFontFamily
import com.example.plantguide.R
import com.example.plantguide.ui.theme.CardGreen
import com.example.plantguide.ui.theme.IconBgColor
import com.example.plantguide.ui.theme.IconTint

data class ProfileMenuItem(
    @DrawableRes val icon: Int,
    val title: String,
    val subtitle: String,
    val onClick: () -> Unit
)
@Composable
fun ProfileMenuRow(item: ProfileMenuItem, modifier: Modifier = Modifier){
    Card(
        onClick = item.onClick,
        modifier = modifier.fillMaxWidth().padding(top=8.dp),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = CardGreen),
        border = BorderStroke(1.dp, Color.Black.copy(alpha = 0.05f))
    )
    {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ){
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(IconBgColor),
                contentAlignment = Alignment.Center
            ){
                Icon(painterResource(
                    item.icon),
                    null,
                    tint = IconTint,
                    modifier = Modifier.size(24.dp)
                )
            }
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(item.title, fontFamily = LoraFontFamily, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text(item.subtitle, fontSize = 12.sp, color = LabelColor)
            }
            Icon(painterResource(R.drawable.ic_chevron_right), null, tint = LabelColor)
        }
    }
}