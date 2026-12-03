
package com.example.plantguide.ui.components

import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource

@Composable
fun BotanicalDecoration(
    imageRes: Int,
    modifier: Modifier = Modifier,
    opacity: Float = 0.7f
) {
    Image(
        painter = painterResource(id = imageRes),
        contentDescription = null,
        modifier = modifier.alpha(opacity),
        contentScale = ContentScale.Fit
    )
}
