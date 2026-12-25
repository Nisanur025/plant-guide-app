package com.example.plantguide.ui.components

import androidx.compose.animation.core.EaseInOutCubic
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun RotatingDiamondsLoader(
    modifier: Modifier = Modifier,
    diamondSize: Dp = 12.dp,
    spacing: Dp = 10.dp,
    color: Color = MaterialTheme.colorScheme.primary
) {
    val infiniteTransition = rememberInfiniteTransition(label = "diamonds_wave")
    val phase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1100, easing = EaseInOutCubic),
            repeatMode = RepeatMode.Restart
        ),
        label = "phase"
    )

    val totalWidth = diamondSize * 3 + spacing * 2
    val totalHeight = diamondSize * 2.4f

    Canvas(modifier = modifier.size(width = totalWidth, height = totalHeight)) {
        val itemPx = diamondSize.toPx()
        val gapPx = spacing.toPx()
        val bouncePx = itemPx * 0.45f
        val centerY = size.height / 2f

        for (index in 0..2) {
            // Her şekil için gecikmeli faz (0.0, 0.16, 0.32)
            val shifted = ((phase - index * 0.16f) % 1f + 1f) % 1f
            // 0 -> 0.5 arası yukarı çıkar, 0.5 -> 1.0 arası geri iner
            val wave = if (shifted < 0.5f) shifted * 2f else (1f - shifted) * 2f
            val smoothWave = EaseInOutCubic.transform(wave)

            val xCenter = itemPx / 2f + index * (itemPx + gapPx)
            val yCenter = centerY - smoothWave * bouncePx
            val scale = 0.85f + smoothWave * 0.25f
            val alpha = 0.55f + smoothWave * 0.45f
            // Kareyi 45 derece çevirip baklava yap + hareket sırasında hafifçe 90 derece döndür
            val rotationAngle = 45f + smoothWave * 90f

            val drawSide = itemPx * scale * 0.72f

            rotate(
                degrees = rotationAngle,
                pivot = Offset(x = xCenter, y = yCenter)
            ) {
                drawRect(
                    color = color.copy(alpha = alpha),
                    topLeft = Offset(
                        x = xCenter - drawSide / 2f,
                        y = yCenter - drawSide / 2f
                    ),
                    size = Size(drawSide, drawSide)
                )
            }
        }
    }
}