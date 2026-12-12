package com.example.plantguide.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathMeasure
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.plantguide.ui.theme.GoldLine

@Composable
fun HandDrawWaveHeart(
    modifier: Modifier = Modifier,
    color: Color = GoldLine,
    width: Dp = 165.dp,
    height: Dp = 34.dp,
    strokeWidth: Dp = 2.dp
) {
    Canvas(modifier = modifier.size(width, height)) {
        val stroke = strokeWidth.toPx()
        val bottom = size.height - stroke

        val heartH = bottom - stroke
        val heartW = heartH * 1.15f
        val cx = size.width - stroke - heartW / 2f   // kalbin orta ekseni

        fun x(f: Float) = cx + heartW * f
        fun y(f: Float) = stroke + heartH * f

        val path = Path().apply {
            // İki dalga
            val crest = size.height * 0.42f
            val step = (cx - stroke) / 4f
            var px = stroke
            var py = bottom
            moveTo(px, py)
            repeat(4) { i ->
                val nextY = if (i % 2 == 0) crest else bottom
                cubicTo(
                    px + step / 2f, py,
                    px + step / 2f, nextY,
                    px + step, nextY
                )
                px += step
                py = nextY
            }

            //Kalp
            cubicTo(x(0.2f), bottom, x(0.5f), y(0.62f), x(0.5f), y(0.29f))
            cubicTo(x(0.5f), y(-0.08f), x(0.1f), y(-0.08f), cx, y(0.27f))
            cubicTo(x(-0.1f), y(-0.08f), x(-0.5f), y(-0.08f), x(-0.5f), y(0.29f))
            cubicTo(x(-0.5f), y(0.62f), x(-0.2f), y(0.8f), cx, bottom)
        }

        drawPath(
            path = path,
            color = color,
            style = Stroke(
                width = stroke,
                cap = StrokeCap.Round,
                join = StrokeJoin.Round
            )
        )
    }
}

@Composable
fun HandDrawHalfWave(
    modifier: Modifier = Modifier,
    color: Color = GoldLine,
    width: Dp = 165.dp,
    height: Dp = 34.dp,
    strokeWidth: Dp = 1.dp,
    visibleFraction: Float = 0.5f // Dalganın ne kadarı görünsün (0f..1f)
) {
    Canvas(modifier = modifier.size(width, height)) {
        val guide = 2.dp.toPx()
        val bottom = size.height - guide
        val crest = size.height * 0.42f
        val heartW = (size.height - 2 * guide) * 1.15f
        val cx = size.width - guide - heartW / 2f
        val step = (cx - guide) / 4f

        val fullWave = Path().apply {
            var px = guide
            var py = bottom
            moveTo(px, py)
            repeat(4) { i ->
                val nextY = if (i % 2 == 0) crest else bottom
                cubicTo(
                    px + step / 2f, py,
                    px + step / 2f, nextY,
                    px + step, nextY
                )
                px += step
                py = nextY
            }
        }

        // Dalganın yalnızca baştaki kısmını al
        val cutWave = Path()
        PathMeasure().apply {
            setPath(fullWave, false)
            getSegment(0f, length * visibleFraction.coerceIn(0f, 1f), cutWave, true)
        }

        drawPath(
            path = cutWave,
            color = color,
            style = Stroke(
                width = strokeWidth.toPx(),
                cap = StrokeCap.Round,
                join = StrokeJoin.Round
            )
        )
    }
}