package com.example.plantguide.ui.screens.profile.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.plantguide.R
import com.example.plantguide.ui.theme.ArrowButtonColor
import com.example.plantguide.ui.theme.LabelColor
import com.example.plantguide.ui.theme.LoraFontFamily
import com.example.plantguide.ui.theme.NumberColor
import com.example.plantguide.ui.theme.SageBorder
import com.example.plantguide.ui.theme.SageEnd
import com.example.plantguide.ui.theme.SageStart

@Composable
fun PlantAssistantCard(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
){

    Card(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 24.dp),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        border = BorderStroke(1.dp, SageBorder)
    ){
        Row(
            modifier = Modifier
                .background(
                    Brush.linearGradient(
                        colors = listOf(SageStart, SageEnd)
                    )
                )
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ){
            Image(
                painter = painterResource(R.drawable.ic_robot),
                contentDescription = null,
                modifier = Modifier.size(72.dp)
            )
            Spacer(Modifier.width(14.dp))

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ){
                Text(
                    text = "Bitki Asistanı",
                    fontFamily = LoraFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = NumberColor
                )
                Text(
                    text = "Bitkilerinle ilgili sorularını sor!",
                    fontSize = 13.sp,
                    color = LabelColor
                )
            }
            Spacer(Modifier.width(10.dp))
            // yuvarlak ok butonu
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(ArrowButtonColor),
                contentAlignment = Alignment.Center
            ){
                Icon(
                    painter = painterResource(R.drawable.ic_chevron_right),
                    contentDescription = "Asistanı aç",
                    tint = Color.White,
                    modifier = Modifier.size(20.dp)
                )
            }
        }


    }
}
@Preview(showBackground = true)
@Composable
private fun PlantAssistantCardPreview() {
    PlantAssistantCard(onClick = {}, modifier = Modifier.padding(16.dp))
}