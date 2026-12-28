package com.example.plantguide.ui.screens.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.plantguide.R
import com.example.plantguide.ui.components.HandDrawHalfWave
import com.example.plantguide.ui.components.HandDrawWaveHeart
import com.example.plantguide.ui.theme.DarkGreen
import com.example.plantguide.ui.theme.LeafGreen
import com.example.plantguide.ui.theme.LoraFontFamily
import com.example.plantguide.ui.theme.PoppinsFamily

@Composable

fun HeroSection(
    title: String,
    subtitle: String
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Spacer(Modifier.height(35.dp))
        Image(
            painter = painterResource(R.drawable.ic_logo),
            contentDescription = null,
            modifier = Modifier
                .size(150.dp)
                .clip(RoundedCornerShape(30.dp)),
            contentScale = ContentScale.Crop,
        )
        Spacer(Modifier.height(15.dp))

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            HandDrawWaveHeart(width = 220.dp, height = 26.dp)
            HandDrawHalfWave(
                modifier = Modifier.offset(y = (-15).dp),
                width = 220.dp,
                height = 26.dp,
                visibleFraction = 0.85f
            )
        }

        Spacer(Modifier.height(18.dp))

        Text(
            text = title,
            fontFamily = LoraFontFamily,
            fontSize = 24.sp,
            color = DarkGreen,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Text(
            text = subtitle,
            fontFamily = PoppinsFamily,
            fontSize = 15.sp,
            color = LeafGreen,
            textAlign = TextAlign.Center
        )

    }
}

