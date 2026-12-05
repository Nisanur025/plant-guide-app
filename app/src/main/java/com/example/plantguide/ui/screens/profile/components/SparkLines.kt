package com.example.plantguide.ui.screens.profile.components

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.cos
import kotlin.math.sin

// 3 Çizgi

@Composable
fun SparkLines(
    modifier: Modifier = Modifier,
    circleRadius: Dp,
    color: Color = Color(0xFF4F5F3A)
) {
    Canvas(modifier = modifier) {
        val r = circleRadius.toPx()
        val center = Offset(size.width - r, size.height - r)

        // Yelpazenin ortak çıkış noktası: dairenin sol üst kenarının hemen içi
        val baseAngle = Math.toRadians(228.0)
        val originDist = r - 2.dp.toPx()
        val origin = Offset(
            center.x + cos(baseAngle).toFloat() * originDist,
            center.y + sin(baseAngle).toFloat() * originDist
        )

        // açı, çizginin başladığı uzaklık, bittiği uzaklık
        val rays = listOf(
            Triple(200f, 10.dp.toPx(), 21.dp.toPx()),   // sol: neredeyse yatay
            Triple(228f, 10.dp.toPx(), 25.dp.toPx()),   // orta: biraz daha uzun
            Triple(256f, 10.dp.toPx(), 21.dp.toPx())    // sağ: neredeyse dikey
        )

        rays.forEach { (angle, start, end) ->
            val rad = Math.toRadians(angle.toDouble())
            val dx = cos(rad).toFloat()
            val dy = sin(rad).toFloat()
            drawLine(
                color = color,
                start = Offset(origin.x + dx * start, origin.y + dy * start),
                end = Offset(origin.x + dx * end, origin.y + dy * end),
                strokeWidth = 2.dp.toPx(),
                cap = StrokeCap.Round
            )
        }
    }
}