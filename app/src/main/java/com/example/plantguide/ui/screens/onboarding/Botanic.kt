package com.example.plantguide.ui.screens.onboarding

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.BiasAlignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.plantguide.R

private val naturalDirections = mapOf(
    R.drawable.leaf_1 to 45f,
    R.drawable.leaf_2 to -45f,
    R.drawable.leaf_3 to -45f,
    R.drawable.leaf_4 to 70f,
    R.drawable.leaf_5 to 60f,
    R.drawable.leaf_6 to 45f,
    R.drawable.leaf_7 to -20f
)

private data class Spot(
    val onLeft: Boolean,
    val verticalBias: Float, // -1 = en üst, 0 = orta, 1 = en alt
    val size: Dp,
    val direction: Float ,
    val rotation: Float? = null,
    val flip: Boolean = false,   // yatay aynalama
    val outside: Float = 0.25f   // ekran dışında kalan oran
)

// Ortak konumlar
private val topLeft = Spot(onLeft = true, verticalBias = -0.94f, size = 150.dp, direction = 135f)
private val topRight = Spot(onLeft = false, verticalBias = -0.72f, size = 150.dp, direction = -120f)
private val midLeft = Spot(onLeft = true, verticalBias = 0.2f, size = 110.dp, direction = 60f)
private val midRight = Spot(onLeft = false, verticalBias = 0.2f, size = 110.dp, direction = -60f)

// Her sayfanın düzeni ayrı: birini değiştirmek diğerlerini bozmaz
private val layouts = listOf(
    // 1. sayfa
    listOf(topLeft, midRight.copy(direction = 120f)),
    // 2. sayfa
    listOf(topRight, midLeft.copy(rotation = 10f, flip = false)),
    // 3. sayfa
    listOf(topLeft, midRight),
    // 4. sayfa
    listOf(
        topLeft.copy(rotation = 0f, outside = 0f),
        Spot(onLeft = false, verticalBias = 0.76f, size = 120.dp, direction = -60f)
    ),
    // 5. sayfa
    listOf(topLeft, midRight)
)

@Composable
fun BoxScope.BotanicalDecorations(page: Int, leftImage: Int, rightImage: Int) {
    val layout = layouts[page % layouts.size]

    layout.forEach { spot ->
        val image = if (spot.onLeft) leftImage else rightImage
        val outward = spot.size * spot.outside

        Image(
            painter = painterResource(image),
            contentDescription = null,
            alpha = 0.60f,
            modifier = Modifier
                .align(BiasAlignment(if (spot.onLeft) -1f else 1f, spot.verticalBias))
                .offset(x = if (spot.onLeft) -outward else outward)
                .size(spot.size)
                .graphicsLayer {
                    rotationZ = spot.rotation
                        ?: (spot.direction - (naturalDirections[image] ?: 0f))
                    scaleX = if (spot.flip) -1f else 1f
                }
        )
    }
}