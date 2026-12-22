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
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.graphics.vector.PathParser
import com.example.plantguide.ui.theme.ScanGradEnd
import com.example.plantguide.ui.theme.ScanGradMid
import com.example.plantguide.ui.theme.ScanGradStart

private val WaveGreen = Color(0xFF6F8F5F)
private const val GENISLIK = 1568f

private const val YUKSEKLIK = 760f


// En arkadaki açık dalga

private const val ARKA = """

M45 260 C60 130 150 110 220 90 C310 40 430 25 530 70

C610 110 640 180 750 180 C870 180 930 110 1080 115

C1180 118 1240 75 1330 75 C1440 75 1540 140 1540 220

L1500 540 C1440 650 1340 715 1220 708 C1060 698 990 640 840 640

L200 640 C90 660 45 620 45 540 Z"""


// Ortadaki katman

private const val ORTA = """
M45 240 C50 160 130 115 250 120 C420 110 560 190 700 200
C820 210 880 160 980 158 C1120 155 1150 190 1300 180
C1420 175 1470 230 1465 300 L1450 540 C1440 620 1360 640 1250 640
L160 610 C80 600 45 560 45 480 Z"""


// Öndeki yeşil şekil

private const val ON = """

M95 235 C95 175 160 140 285 141 C460 142 590 212 740 212

C850 212 880 157 975 157 C1090 157 1130 205 1260 215

C1380 225 1450 270 1450 350 L1450 560 C1440 625 1370 655 1250 655

C1070 655 1000 614 840 614 L180 614 C130 614 95 575 95 520 Z"""


@Composable
fun WaveBg(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit = {}
) {
    val arka = remember { PathParser().parsePathString(ARKA).toPath() }
    val orta = remember { PathParser().parsePathString(ORTA).toPath() }
    val on = remember { PathParser().parsePathString(ON).toPath() }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(GENISLIK / YUKSEKLIK)
    ) {
        Canvas(Modifier.matchParentSize()) {
            withTransform({
                scale(size.width / 1495f, size.height / 665f, pivot = Offset.Zero)
                translate(left = -45f, top = -45f)
            }) {
                // En arka dalga: çok hafif zemin izi
                drawPath(
                    path = arka,
                    color = ScanGradStart.copy(alpha = 0.14f)
                )

                // Orta katman: yumuşak geçiş
                drawPath(
                    path = orta,
                    color = ScanGradMid.copy(alpha = 0.24f)
                )

                // Ön katman: yarı saydam gradyan
                drawPath(
                    path = on,
                    brush = Brush.linearGradient(
                        colorStops = arrayOf(
                            0.0f to ScanGradStart.copy(alpha = 0.72f),
                            0.45f to ScanGradMid.copy(alpha = 0.68f),
                            1.0f to ScanGradEnd.copy(alpha = 0.64f)
                        ),
                        start = Offset(95f, 655f),
                        end = Offset(1450f, 141f)
                    )
                )
            }
        }
        content()
    }
}
private const val TALL_GENISLIK = 1568f
private const val TALL_YUKSEKLIK = 1340f

private const val TALL_ARKA = """
    M45 310 C75 160 185 125 320 110 C475 92 595 35 745 85
    C870 127 920 215 1065 205 C1210 195 1295 95 1425 110
    C1505 119 1545 180 1540 275 L1515 1060 C1450 1225 1320 1285 1145 1270
    C965 1255 855 1170 675 1188 L225 1230 C105 1240 45 1180 45 1045 Z"""

private const val TALL_ORTA = """
    M45 290 C85 185 215 145 385 155 C575 166 680 235 845 215
    C980 198 1040 125 1175 132 C1310 139 1385 190 1465 245
    C1510 276 1515 340 1495 435 L1470 1035 C1415 1160 1290 1198 1120 1185
    L260 1150 C115 1145 45 1085 45 955 Z"""

private const val TALL_ON = """
    M95 280 C130 195 255 170 415 178 C605 188 705 255 875 232
    C1005 214 1060 148 1185 155 C1310 162 1385 225 1450 295
    C1480 328 1480 390 1465 480 L1455 1045 C1405 1155 1285 1192 1115 1178
    C940 1164 840 1102 660 1116 L220 1145 C135 1150 95 1085 95 985 Z"""
@Composable
fun TallWaveBg(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit = {}
) {
    val arka = remember { PathParser().parsePathString(TALL_ARKA).toPath() }
    val orta = remember { PathParser().parsePathString(TALL_ORTA).toPath() }
    val on = remember { PathParser().parsePathString(TALL_ON).toPath() }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(TALL_GENISLIK / TALL_YUKSEKLIK)
    ) {
        Canvas(Modifier.matchParentSize()) {
            withTransform({
                scale(size.width / 1495f, size.height / 1245f, pivot = Offset.Zero)
                translate(left = -45f, top = -45f)
            }) {
                // En arka dalga
                drawPath(
                    path = arka,
                    color = ScanGradStart.copy(alpha = 0.14f)
                )

                // Orta katman
                drawPath(
                    path = orta,
                    color = ScanGradMid.copy(alpha = 0.24f)
                )

                // Ön katman: yarı saydam gradyan
                drawPath(
                    path = on,
                    brush = Brush.linearGradient(
                        colorStops = arrayOf(
                            0.0f to ScanGradStart.copy(alpha = 0.72f),
                            0.45f to ScanGradMid.copy(alpha = 0.68f),
                            1.0f to ScanGradEnd.copy(alpha = 0.64f)
                        ),
                        start = Offset(95f, 1185f),
                        end = Offset(1450f, 155f)
                    )
                )
            }
        }
        content()
    }
}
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