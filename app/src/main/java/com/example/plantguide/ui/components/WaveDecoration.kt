package com.example.plantguide.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.PathMeasure
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlin.math.PI
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin

private val WaveGreen = Color(0xFF6F8F5F)

@Composable
fun WaveDecoration(modifier: Modifier = Modifier, color: Color = WaveGreen) {
    Canvas(modifier) {
        val w = size.width
        val h = size.height

        val main = Path().apply {
            moveTo(0f, h * 0.55f)
            cubicTo(w * 0.18f, h * 0.15f, w * 0.32f, h * 1.00f, w * 0.55f, h * 0.72f)
            cubicTo(w * 0.75f, h * 0.48f, w * 0.85f, h * 0.05f, w, h * 0.18f)
        }
        val second = Path().apply {
            moveTo(0f, h * 0.80f)
            cubicTo(w * 0.22f, h * 0.60f, w * 0.38f, h * 0.65f, w * 0.58f, h * 0.85f)
            cubicTo(w * 0.78f, h * 1.02f, w * 0.88f, h * 0.45f, w, h * 0.42f)
        }

        drawPath(
            path = main,
            color = color.copy(alpha = 0.40f),
            style = Stroke(width = 1.2.dp.toPx(), cap = StrokeCap.Round)
        )
        drawPath(
            path = second,
            color = color.copy(alpha = 0.22f),
            style = Stroke(width = 1.dp.toPx(), cap = StrokeCap.Round)
        )
    }
}
private fun DrawScope.sinePath(base: Float, amplitude: Float, cycles: Float, phase: Float): Path {
    val path = Path()
    for (i in 0..120) {
        val t = i / 120f
        val x = size.width * t
        val y = size.height * base +
                size.height * amplitude * sin(t * cycles * 2f * PI.toFloat() + phase)
        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
    }
    return path
}


@Composable
fun ThreadWave(modifier: Modifier = Modifier, color: Color = WaveGreen) {
    Canvas(modifier) {
        repeat(5) { i ->
            drawPath(
                path = sinePath(0.35f + i * 0.07f, 0.22f - i * 0.02f, 1.3f, i * 0.35f),
                color = color.copy(alpha = 0.42f - i * 0.06f),
                style = Stroke(width = 1.dp.toPx(), cap = StrokeCap.Round)
            )
        }
    }
}

@Composable
fun DottedWave(modifier: Modifier = Modifier, color: Color = WaveGreen) {
    Canvas(modifier) {
        drawPath(
            path = sinePath(0.5f, 0.28f, 1.5f, 0f),
            color = color.copy(alpha = 0.55f),
            style = Stroke(
                width = 2.5.dp.toPx(),
                cap = StrokeCap.Round,
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(1f, 8.dp.toPx()))
            )
        )
        drawPath(
            path = sinePath(0.6f, 0.20f, 1.5f, 1.2f),
            color = color.copy(alpha = 0.25f),
            style = Stroke(width = 1.dp.toPx(), cap = StrokeCap.Round)
        )
    }
}


@Preview
@Composable
fun WavesPreview() {
    Column(
        modifier = Modifier
            .background(Color(0xFFF8F1E3))
            .padding(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        val wave = Modifier
            .fillMaxWidth()
            .height(64.dp)
        WaveDecoration(wave)
        ThreadWave(wave)
        DottedWave(wave)
    }
}