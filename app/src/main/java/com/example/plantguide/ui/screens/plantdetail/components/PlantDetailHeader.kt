package com.example.plantguide.ui.screens.plantdetail.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.plantguide.R
import com.example.plantguide.ui.components.BotanicalDecoration
import com.example.plantguide.ui.theme.DarkGreen
import com.example.plantguide.ui.theme.LoraFontFamily
import com.example.plantguide.ui.theme.PoppinsFamily

private val Sage = Color(0xFF9DB07C)
private val Orange = Color(0xFFD89A4E)
private val Ink = Color(0xFF1F241B)
private val TabBg = Color(0xFFF2EADB)

@Composable
fun PlantDetailHeader(
    name: String,
    latinName: String,
    status: String,
    location: String,
    @DrawableRes imageRes: Int,
    onPhotoTrackClick: () -> Unit = {}
) {

    Box(Modifier.fillMaxWidth().height(290.dp)) {

        // Arkadaki ince dalgalı dal çizgisi
        Canvas(Modifier.fillMaxWidth().height(60.dp)) {
            val w = size.width
            val h = size.height
            val line = Path().apply {
                moveTo(0f, h * 0.7f)
                cubicTo(w * 0.2f, -h * 0.1f, w * 0.35f, h * 0.9f, w * 0.6f, h * 0.55f)
                cubicTo(w * 0.8f, h * 0.25f, w * 0.9f, h * 0.2f, w, h * 0.4f)
            }
            drawPath(line, Sage.copy(alpha = 0.7f), style = Stroke(1.dp.toPx()))
        }

        Row(
            modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(10.dp).background(Sage, CircleShape))
                    Spacer(Modifier.width(8.dp))
                    Text(status, fontSize = 12.sp, color = DarkGreen, fontFamily = PoppinsFamily)
                }
                Spacer(Modifier.height(12.dp))
                Text(
                    name,
                    fontFamily = LoraFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 40.sp,
                    lineHeight = 44.sp,
                    color = Ink
                )
                Text(
                    latinName,
                    fontFamily = LoraFontFamily,
                    fontStyle = FontStyle.Italic,
                    fontSize = 18.sp,
                    color = Color(0xFF5B634F)
                )
                Spacer(Modifier.height(18.dp))
                InfoRow(R.drawable.ic_place, location)
                Spacer(Modifier.height(10.dp))
                InfoRow(R.drawable.ic_camera, "Fotoğrafla Takip", onPhotoTrackClick)
            }

            // Kemerli fotoğraf ve süslemeleri
            Box(Modifier.width(160.dp).height(245.dp)) {

                BotanicalDecoration(
                    imageRes = R.drawable.shape_5,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .offset(x = 25.dp, y = 14.dp)
                        .height(150.dp),
                    opacity = 0.2f
                )
                BotanicalDecoration(
                    imageRes = R.drawable.leaf_4,
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .offset(x = (-135).dp, y = 35.dp)
                        .height(50.dp)
                        .rotate(45f)
                        .scale(scaleX = -1f, scaleY = 1f),
                    opacity = 0.5f
                )
                val arch = RoundedCornerShape(
                    topStart = 80.dp, topEnd = 80.dp,
                    bottomStart = 20.dp, bottomEnd = 20.dp
                )
                Image(
                    painter = painterResource(imageRes),
                    contentDescription = name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize().border(3.dp, Color.White, arch).clip(arch)
                )
                // Sol üstteki üç turuncu çizgi
                Canvas(Modifier.size(28.dp).offset(x = (-14).dp, y = 34.dp)) {
                    fun ray(x1: Float, y1: Float, x2: Float, y2: Float) = drawLine(
                        Orange,
                        Offset(size.width * x1, size.height * y1),
                        Offset(size.width * x2, size.height * y2),
                        strokeWidth = 2.dp.toPx(),
                        cap = StrokeCap.Round
                    )
                    ray(0.1f, 0.85f, 0.5f, 0.9f)
                    ray(0.25f, 0.45f, 0.6f, 0.65f)
                    ray(0.65f, 0.1f, 0.8f, 0.45f)
                }
                BotanicalDecoration(
                    imageRes = R.drawable.leaf_1,
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .offset(x = 25.dp, y = 20.dp)
                        .height(50.dp)
                        .scale(scaleX = -1f, scaleY = 1f),
                    opacity = 0.5f
                )

            }
        }
    }
}

@Composable
private fun InfoRow(@DrawableRes icon: Int, text: String, onClick: (() -> Unit)? = null) {
    Row(
        modifier = if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(painterResource(icon), null, tint = Ink, modifier = Modifier.size(22.dp))
        Spacer(Modifier.width(10.dp))
        Text(text, fontSize = 14.sp, color = Ink, fontFamily = PoppinsFamily)
    }
}

@Composable
fun PlantDetailTabs(selected: Int, onSelect: (Int) -> Unit) {
    val tabs = listOf(
        "Gözlem" to R.drawable.ic_leaf,
        "Rehber" to R.drawable.ic_document,
        "Geçmiş" to R.drawable.ic_history
    )
    Row(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .background(TabBg, RoundedCornerShape(50))
    ) {
        tabs.forEachIndexed { index, (label, icon) ->
            val active = index == selected
            val content = if (active) Color.White else Ink
            Row(
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .clip(RoundedCornerShape(50))
                    .background(if (active) DarkGreen else Color.Transparent)
                    .clickable { onSelect(index) },
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(painterResource(icon), null, tint = content, modifier = Modifier.size(20.dp))
                Spacer(Modifier.width(8.dp))
                Text(label, color = content, fontSize = 13.sp, fontFamily = PoppinsFamily)
            }
        }
    }
}