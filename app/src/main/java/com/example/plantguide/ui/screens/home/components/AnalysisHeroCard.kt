package com.example.plantguide.ui.screens.home.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.plantguide.R
import com.example.plantguide.ui.theme.DarkGreen
import com.example.plantguide.ui.theme.ScanGold
import com.example.plantguide.ui.theme.ScanGoldButton
import com.example.plantguide.ui.theme.ScanGradEnd
import com.example.plantguide.ui.theme.ScanGradMid
import com.example.plantguide.ui.theme.ScanGradStart


private val ScanCream = Color(0xFFF7F1E5)
private val ScanTitle = Color(0xFFFBF6EA)
private val ScanSubtitle = Color(0xFFE3EBD8)
private val ScanLeaf = Color(0xFFE3EBD8)

private val CameraButtonSize = 64.dp
private val CameraButtonOverhang = 32.dp // butonun karttan taşan kısmı

@Composable
fun AnalysisHeroCard(
    modifier: Modifier = Modifier,
    onScanClick: () -> Unit = {}
) {
    val cardShape = RoundedCornerShape(24.dp)

    Box(modifier = modifier.padding(bottom = CameraButtonOverhang)) {

        // Kart
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp)
                .shadow(
                    elevation = 6.dp,
                    shape = cardShape,
                    ambientColor = ScanGradEnd,
                    spotColor = ScanGradEnd
                )
                .clip(cardShape)
                .background(
                    Brush.linearGradient(
                        colorStops = arrayOf(
                            0.0f to ScanGradStart,
                            0.45f to ScanGradMid,
                            1.0f to ScanGradEnd
                        ),
                        start = Offset.Zero,
                        end = Offset.Infinite
                    )
                )
                .clickable(onClick = onScanClick)
        ) {
            // Işık lekeleri + köşe çerçeveleri + çizimi
            Canvas(modifier = Modifier.fillMaxSize()) {
                val inset = 14.dp.toPx()
                val arm = 22.dp.toPx()
                val stroke = 2.5.dp.toPx()
                val w = size.width
                val h = size.height

                // Sağ üstte krem ışık lekesi
                val glowR1 = 110.dp.toPx()
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(ScanCream.copy(alpha = 0.28f), Color.Transparent),
                        center = Offset(w * 0.92f, -h * 0.1f),
                        radius = glowR1
                    ),
                    radius = glowR1,
                    center = Offset(w * 0.92f, -h * 0.1f)
                )

                // Sol altta çok hafif bal sarısı leke
                val glowR2 = 100.dp.toPx()
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(ScanGoldButton.copy(alpha = 0.18f), Color.Transparent),
                        center = Offset(w * 0.05f, h * 1.05f),
                        radius = glowR2
                    ),
                    radius = glowR2,
                    center = Offset(w * 0.05f, h * 1.05f)
                )

                fun corner(x: Float, y: Float, dx: Float, dy: Float) {
                    drawLine(ScanGold, Offset(x, y), Offset(x + dx * arm, y), stroke, StrokeCap.Square)
                    drawLine(ScanGold, Offset(x, y), Offset(x, y + dy * arm), stroke, StrokeCap.Square)
                }
                corner(inset, inset, 1f, 1f)             // sol üst
                corner(w - inset, inset, -1f, 1f)        // sağ üst
                corner(inset, h - inset, 1f, -1f)        // sol alt
                corner(w - inset, h - inset, -1f, -1f)   // sağ alt

                // yonca
                drawClover(
                    center = Offset(w * 0.83f, h * 0.52f),
                    leafLength = 30.dp.toPx(),
                    stemLength = 34.dp.toPx(),
                    color = ScanLeaf,
                    strokeWidth = 1.4.dp.toPx()
                )
            }

            // "TARAMA MODU"
            Text(
                text = "TARAMA MODU",
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.5.sp,
                color = ScanGold,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(start = 28.dp, top = 26.dp)
            )

            // Başlık + açıklama
            Column(
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .padding(start = 28.dp, top = 8.dp)
            ) {
                Text(
                    text = "Bitkiyi Tara",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Serif,
                    color = ScanTitle
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "Bitkinin doktoru cebinde",
                    fontSize = 12.sp,
                    color = ScanSubtitle
                )
            }
        }

        // kamera butonu
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .offset(y = CameraButtonOverhang)
                .size(CameraButtonSize)
                .background(MaterialTheme.colorScheme.background, CircleShape)
                .padding(5.dp)
                .clip(CircleShape)
                .background(ScanGoldButton)
                .clickable(onClick = onScanClick),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_camera),
                contentDescription = "Bitkiyi Tara",
                tint = DarkGreen,
                modifier = Modifier.size(26.dp),

            )
        }
    }
}

// yonca
private fun DrawScope.drawClover(
    center: Offset,
    leafLength: Float,
    stemLength: Float,
    color: Color,
    strokeWidth: Float
) {
    val stem = Path().apply {
        moveTo(center.x, center.y)
        quadraticTo(
            center.x - stemLength * 0.05f, center.y + stemLength * 0.55f,
            center.x + stemLength * 0.18f, center.y + stemLength
        )
    }
    drawPath(
        stem, color.copy(alpha = 0.6f),
        style = Stroke(width = strokeWidth * 1.3f, cap = StrokeCap.Round)
    )

    for (angle in listOf(-45f, 45f, 135f, 225f)) {
        drawHeartLeaf(
            base = center,
            length = leafLength,
            rotation = angle,
            color = color,
            strokeWidth = strokeWidth
        )
    }
}

private fun DrawScope.drawHeartLeaf(
    base: Offset,
    length: Float,
    rotation: Float,
    color: Color,
    strokeWidth: Float
) {
    val bx = base.x
    val by = base.y
    val w = length * 0.5f          // lob genişliği
    val notchY = by - length * 0.80f

    rotate(degrees = rotation, pivot = base) {
        val body = Path().apply {
            moveTo(bx, by)
            // sol lob
            cubicTo(
                bx - w * 1.25f, by - length * 0.20f,
                bx - w * 1.15f, by - length * 1.10f,
                bx, notchY
            )
            // sağ lob
            cubicTo(
                bx + w * 1.15f, by - length * 1.10f,
                bx + w * 1.25f, by - length * 0.20f,
                bx, by
            )
            close()
        }
        drawPath(body, color.copy(alpha = 0.16f), style = Fill)
        drawPath(
            body, color.copy(alpha = 0.75f),
            style = Stroke(width = strokeWidth, cap = StrokeCap.Round, join = StrokeJoin.Round)
        )

        // Orta damar
        drawLine(
            color.copy(alpha = 0.5f),
            Offset(bx, by), Offset(bx, by - length * 0.62f),
            strokeWidth * 0.8f, StrokeCap.Round
        )
    }
}