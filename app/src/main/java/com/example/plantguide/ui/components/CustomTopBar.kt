package com.example.plantguide.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.plantguide.ui.theme.CellBg
import com.example.plantguide.ui.theme.DarkGreen
import com.example.plantguide.ui.theme.HeaderGreen
import com.example.plantguide.ui.theme.LoraFontFamily
import com.example.plantguide.ui.theme.PoppinsFamily

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomTopBar(
    title: String,
    subtitle: String? = null,
    leftPainter: Painter? = null,
    onLeftIconClick: () -> Unit = {},
    leadingContent: (@Composable () -> Unit)? = null,
    notificationPainter: Painter? = null,
    hasNotificationBadge: Boolean = false,
    onNotificationClick: () -> Unit = {},
    settingsPainter: Painter? = null,
    onSettingsClick: () -> Unit = {},
    showHandDraw: Boolean = false,
    actionContent: (@Composable () -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth().padding(bottom=10.dp)) {
        TopAppBar(
            modifier = modifier,
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color.Transparent
            ),
            navigationIcon = {
                when {
                    leadingContent != null -> leadingContent()
                    leftPainter != null -> {
                        IconButton(onClick = onLeftIconClick) {
                            Icon(
                                painter = leftPainter,
                                contentDescription = "Geri",
                                tint = DarkGreen,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }
                }
            },
            title = {
                Column(
                    modifier = Modifier.padding(start = if (leadingContent != null) 10.dp else 0.dp)
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontFamily = LoraFontFamily,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 28.sp
                        ),
                        color = HeaderGreen,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    if (!subtitle.isNullOrBlank()) {
                        Text(
                            text = subtitle,
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontFamily = PoppinsFamily,
                                fontWeight = FontWeight.Normal,
                                fontSize = 13.5.sp
                            ),
                            color = Color(0xFF5B634F),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            },
            actions = {
                if (notificationPainter != null) {
                    Box(modifier = Modifier.padding(end = if (settingsPainter != null) 4.dp else 0.dp)) {
                        Surface(
                            onClick = onNotificationClick,
                            shape = CircleShape,
                            color = Color.White,
                            shadowElevation = 4.dp,
                            modifier = Modifier.size(48.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    painter = notificationPainter,
                                    contentDescription = "Bildirimler",
                                    tint = DarkGreen,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                        }

                        if (hasNotificationBadge) {
                            Box(
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .padding(top = 9.dp, end = 10.dp)
                                    .size(10.dp)
                                    .border(2.dp, CellBg, CircleShape)
                                    .background(Color(0xFFD8442F), CircleShape)
                            )
                        }
                    }
                }

                if (settingsPainter != null) {
                    IconButton(onClick = onSettingsClick) {
                        Icon(
                            painter = settingsPainter,
                            contentDescription = "Ayarlar",
                            tint = DarkGreen,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
                actionContent?.invoke()
            }
        )

        if (showHandDraw) {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.TopCenter
            ) {
                HandDrawWaveHeart(width = 120.dp, height = 16.dp)
                HandDrawHalfWave(
                    modifier = Modifier.padding(top = 8.dp),
                    width = 120.dp,
                    height = 16.dp,
                    visibleFraction = 0.85f
                )
            }
        }
    }
}