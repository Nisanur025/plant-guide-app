package com.example.plantguide.ui.screens.assistant.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.plantguide.ui.theme.BubbleInfo
import com.example.plantguide.ui.theme.TextDark

@Composable
fun RecommendationCard(title :String , bullets : List<String>, modifier : Modifier = Modifier){
    Surface(
        color = BubbleInfo,
        shape= RoundedCornerShape(24.dp),
        modifier =Modifier.fillMaxWidth(0.9f)
    )
    {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp))
        {
            Text(
                title,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = TextDark
            )
            bullets.forEach{ item ->
                Text("• $item", color = TextDark, fontSize = 16.sp)
            }
        }
    }
}