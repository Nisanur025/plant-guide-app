package com.example.plantguide.ui.screens.notification

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.plantguide.R
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.plantguide.ui.components.BotanicalDecoration
import com.example.plantguide.ui.components.CustomTopBar
import com.example.plantguide.ui.screens.notification.components.NotificationGroup
import com.example.plantguide.ui.screens.notification.components.NotificationViewModel
import com.example.plantguide.ui.theme.DarkGreen
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.key

@Composable
fun NotificationScreen(
    onBack: () -> Unit = {},
    viewModel: NotificationViewModel = viewModel(),
) {
    val hasUnread by viewModel.hasUnread.collectAsState()
    val groups by viewModel.groups.collectAsState()

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val screenHeight = maxHeight

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .heightIn(min = screenHeight)
        ) {
            BotanicalDecoration(
                imageRes = R.drawable.leaf_3,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .offset(x = (-5).dp, y = 10.dp)
                    .height(130.dp)
                    .rotate(180f),
                opacity = 0.45f
            )
            BotanicalDecoration(
                imageRes = R.drawable.leaf_6,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = 25.dp)
                    .height(150.dp)
                    .rotate(45f),
                opacity = 0.45f
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .navigationBarsPadding()
                    .padding(bottom = 24.dp)
            ) {
                CustomTopBar(
                    title = "Bildirimler",
                    leftPainter = painterResource(R.drawable.ic_chevron_left),
                    onLeftIconClick = onBack,
                    showHandDraw = true,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )
                Spacer(Modifier.height(12.dp))
                TextButton(
                    onClick = { viewModel.markAllAsRead() },
                    enabled = hasUnread,
                    modifier = Modifier
                        .align(Alignment.End)
                        .padding(horizontal = 12.dp)
                ) {
                    Text(
                        text = "Tümünü okundu olarak işaretle",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = DarkGreen.copy(alpha = if (hasUnread) 1f else 0.4f)
                    )
                }
                Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                    groups.forEach { (title, items) ->
                        key(title) {
                            NotificationGroup(
                                title = title,
                                items = items,
                                onItemClick = { viewModel.markAsRead(it.id) }
                            )
                        }
                    }
                }
            }
        }
    }
}