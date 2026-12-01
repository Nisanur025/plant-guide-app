package com.example.plantguide.ui.screens.assistant.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.plantguide.ui.theme.GreenPrimary
import com.example.plantguide.ui.theme.TextDark
import com.example.plantguide.R

@Composable
fun ChatInputBar(
    text: String,
    onTextChange: (String) -> Unit,
    onSend: () -> Unit,
    onCameraClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = Color.White.copy(alpha = 0.92f),
        shape = CircleShape,
        shadowElevation = 4.dp
    ) {
        Row(
            modifier = Modifier.padding(
                start = 8.dp,
                end = 6.dp,
                top = 6.dp,
                bottom = 6.dp
            ),
            verticalAlignment = Alignment.CenterVertically
        ) {

            TextField(
                value = text,
                onValueChange = onTextChange,
                modifier = Modifier.weight(1f),
                placeholder = {
                    Text(
                        text = "Bir soru sor veya fotoğraf ekle...",
                        maxLines = 1
                    )
                },
                singleLine = true,
                maxLines = 1,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedTextColor = TextDark,
                    unfocusedTextColor = TextDark
                )
            )

            IconButton(
                onClick = onCameraClick
            ) {
                Icon(
                    painter = painterResource(
                        id = R.drawable.ic_camera
                    ),
                    contentDescription = "Fotoğraf ekle",
                    tint = GreenPrimary
                )
            }

            FilledIconButton(
                onClick = onSend,
                enabled = text.isNotBlank(),
                colors = IconButtonDefaults.filledIconButtonColors(
                    containerColor = GreenPrimary,
                    contentColor = Color.White
                )
            ) {
                Icon(
                    painter = painterResource(
                        id = R.drawable.ic_send
                    ),
                    contentDescription = "Gönder"
                )
            }
        }
    }
}
