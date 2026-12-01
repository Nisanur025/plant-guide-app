package com.example.plantguide.ui.screens.assistant.components

import androidx.compose.foundation.Image
import com.example.plantguide.R
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource

@Composable
fun BotanicalBackground(
    modifier: Modifier = Modifier
) {
    Image(
        painter = painterResource(
            id = R.drawable.assistant_bg
        ),
        contentDescription = null,
        modifier = modifier.fillMaxSize(),
        contentScale = ContentScale.FillBounds
    )
}