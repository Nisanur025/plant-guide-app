package com.example.plantguide.ui.screens.assistant.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.transformable
import com.example.plantguide.R
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil3.compose.AsyncImage
import com.example.plantguide.ui.screens.assistant.ChatMessage
import com.example.plantguide.ui.screens.assistant.Sender
import com.example.plantguide.ui.theme.BubbleUser
import com.example.plantguide.ui.theme.TextDark
import java.io.File
import androidx.compose.foundation.gestures.rememberTransformableState
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.IntSize

@Composable
fun MessageBubble(message: ChatMessage, modifier: Modifier = Modifier) {
    if (message.title != null) {
        RecommendationCard(
            title = message.title,
            bullets = message.bullets,
            modifier = modifier
        )
        return   // aşağıdaki balon kodunu çalıştırma
    }
    val isUser = message.sender == Sender.User
    var showFullImage by remember { mutableStateOf(false) }
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start,
        verticalAlignment = Alignment.Bottom
    ) {
        if (!isUser && message.showAvatar) {
            Image(
                painter = painterResource(id = R.drawable.girl),
                contentDescription = "Asistan karakteri",
                modifier = Modifier.height(100.dp),
                contentScale = ContentScale.Fit
            )
            Spacer(Modifier.width(6.dp))
        }

        Surface(
            color = BubbleUser,
            shape = RoundedCornerShape(20.dp),
            shadowElevation = 2.dp,
            modifier = Modifier.widthIn(max = 240.dp)
        ) {
            Column {
                if (message.imagePath != null) {
                    AsyncImage(
                        model = File(message.imagePath),
                        contentDescription = "Gönderilen fotoğraf",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(width = 220.dp, height = 280.dp)
                            .clickable { showFullImage = true }
                    )
                }
                if (message.text.isNotBlank()) {   // else YOK
                    Text(
                        text = message.text,
                        color = TextDark,
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }
    }
    if (showFullImage && message.imagePath != null) {
        Dialog(
            onDismissRequest = { showFullImage = false },
            properties = DialogProperties(usePlatformDefaultWidth = false)
        ) {
            // Dialog her açıldığında sıfırdan başlar
            var scale by remember { mutableFloatStateOf(1f) }
            var offset by remember { mutableStateOf(Offset.Zero) }
            var boxSize by remember { mutableStateOf(IntSize.Zero) }

            val transformState = rememberTransformableState { _, zoomChange, panChange, _ ->
                scale = (scale * zoomChange).coerceIn(1f, 5f) // en fazla 5 kat
                // fotoğraf ekrandan tamamen kaçmasın
                val maxX = boxSize.width * (scale - 1f) / 2f
                val maxY = boxSize.height * (scale - 1f) / 2f
                val newOffset = offset + panChange
                offset = Offset(
                    newOffset.x.coerceIn(-maxX, maxX),
                    newOffset.y.coerceIn(-maxY, maxY)
                )
            }

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black)
                    .onSizeChanged { boxSize = it }
                    .transformable(transformState)
            ) {
                AsyncImage(
                    model = File(message.imagePath),
                    contentDescription = "Büyütülmüş fotoğraf",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer {
                            scaleX = scale
                            scaleY = scale
                            translationX = offset.x
                            translationY = offset.y
                        }
                )

                IconButton(                      // çarpı, en üstte
                    onClick = { showFullImage = false },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(16.dp)
                        .size(44.dp)
                        .background(Color.White.copy(alpha = 0.3f), CircleShape)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_close),
                        contentDescription = "Kapat",
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }
    }
}
