package com.example.plantguide.ui.screens.assistant.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.plantguide.R
import com.example.plantguide.ui.theme.GreenPrimary
import com.example.plantguide.ui.theme.TextDark
import java.io.File
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items

@Composable
fun ChatInputBar(
    text: String,
    onTextChange: (String) -> Unit,
    onSend: () -> Unit,
    onCameraClick: () -> Unit,
    modifier: Modifier = Modifier,
    pendingImagePaths: List<String> = emptyList(),
    onRemoveImage: (String) -> Unit = {}
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = Color.White.copy(alpha = 0.92f),
        shape = RoundedCornerShape(28.dp),
        shadowElevation = 4.dp
    ) {
        Column {
            // bekleyen fotoğraflar
            if (pendingImagePaths.isNotEmpty()) {
                LazyRow(
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(pendingImagePaths, key = { it }) { path ->
                        Box {
                            AsyncImage(
                                model = File(path),
                                contentDescription = "Eklenecek fotoğraf",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.size(80.dp).clip(RoundedCornerShape(12.dp))
                            )
                            Box(
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .padding(4.dp)
                                    .size(20.dp)
                                    .clip(CircleShape)
                                    .background(Color.Black.copy(alpha = 0.5f))
                                    .clickable { onRemoveImage(path) },
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    painter = painterResource(R.drawable.ic_close),
                                    contentDescription = "Fotoğrafı kaldır",
                                    tint = Color.White,
                                    modifier = Modifier.size(12.dp)
                                )
                            }
                        }
                    }
                }
            }

            // yazı alanı ve butonlar
            Row(
                modifier = Modifier.padding(start = 8.dp, end = 6.dp, top = 6.dp, bottom = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextField(
                    value = text,
                    onValueChange = onTextChange,
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("Bir soru sor veya fotoğraf ekle...", maxLines = 1) },
                    singleLine = true,
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        focusedTextColor = TextDark,
                        unfocusedTextColor = TextDark
                    )
                )

                IconButton(onClick = onCameraClick) {
                    Icon(
                        painter = painterResource(R.drawable.ic_camera),
                        contentDescription = "Fotoğraf ekle",
                        tint = GreenPrimary
                    )
                }

                FilledIconButton(
                    onClick = onSend,
                    enabled = text.isNotBlank() || pendingImagePaths.isNotEmpty(),
                    colors = IconButtonDefaults.filledIconButtonColors(
                        containerColor = GreenPrimary,
                        contentColor = Color.White
                    )
                ){
                    Icon(
                        painter = painterResource(R.drawable.ic_send),
                        contentDescription = "Gönder"
                    )
                }
            }
        }
    }
}