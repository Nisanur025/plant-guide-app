package com.example.plantguide.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.plantguide.R
import com.example.plantguide.ui.components.BotanicalDecoration
import com.example.plantguide.ui.components.CustomTopBar
import com.example.plantguide.ui.screens.home.components.CharacterHeight
import com.example.plantguide.ui.screens.home.components.CharacterOverlap
import com.example.plantguide.ui.screens.home.components.GardenStatusCard
import com.example.plantguide.ui.screens.home.components.HomeCharacterSection
import com.example.plantguide.ui.screens.home.components.QuickAccessCard
import com.example.plantguide.ui.screens.home.components.TodaySection
import com.example.plantguide.ui.screens.notification.components.NotificationRepository
import com.example.plantguide.ui.theme.PlantGuideTheme

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onNotificationClick: () -> Unit = {}
) {
    val scrollState = rememberScrollState()
    val hasUnread by NotificationRepository.hasUnread
        .collectAsStateWithLifecycle(initialValue = false)
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            BotanicalDecoration(
                imageRes = R.drawable.leaf_3,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = (-12).dp, y = (-28).dp)
                    .height(70.dp),
                opacity = 0.65f
            )

            CustomTopBar(
                title = "FloraMind",
                subtitle = "Akıllı Bahçe Asistanı",
                notificationPainter = painterResource(R.drawable.ic_notification),
                hasNotificationBadge = hasUnread,
                onNotificationClick = onNotificationClick,
                showHandDraw = true,
                modifier = Modifier.padding(horizontal = 8.dp)
            )
        }

        // Katman kapsayıcı: dekorasyonlar altta, kaydırılan içerik üstte
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            // sabit arka plan
            HomeBackgroundDecorations(modifier = Modifier.matchParentSize())

            // kaydırılan içerik
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scrollState)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp)
                ) {
                    GardenStatusCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                            .padding(top = CharacterHeight - CharacterOverlap)
                    )
                    HomeCharacterSection()
                }

                // Hızlı Erişim
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, end = 16.dp, top = 20.dp, bottom = 16.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            painter = painterResource(R.drawable.ic_shine_star),
                            contentDescription = null,
                            tint = Color(0xFFE0A93B),
                            modifier = Modifier.size(30.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Hızlı Erişim",
                            style = MaterialTheme.typography.bodyLarge,
                            color = Color.DarkGray
                        )
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 10.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        QuickAccessCard(
                            title = "Bitki Analizi",
                            iconRes = R.drawable.ic_camera,
                            backgroundColor = Color(0xFFD9E5D2),
                            modifier = Modifier.weight(1f),
                            onClick = { }
                        )
                        QuickAccessCard(
                            title = "Ekim Takvimi",
                            iconRes = R.drawable.ic_planting_calendar,
                            backgroundColor = Color(0xFFE3D8F0),
                            modifier = Modifier.weight(1f),
                            onClick = { }
                        )
                        QuickAccessCard(
                            title = "Hava Durumu",
                            iconRes = R.drawable.ic_weather,
                            backgroundColor = Color(0xFFF7D9C0),
                            modifier = Modifier.weight(1f),
                            onClick = { }
                        )
                        QuickAccessCard(
                            title = "Bahçe Günlüğüm",
                            iconRes = R.drawable.ic_garden_journal,
                            backgroundColor = Color(0xC9EBC7DC),
                            modifier = Modifier.weight(1f),
                            onClick = { }
                        )
                    }
                }

                val viewModel: TodayViewModel = viewModel()
                val state by viewModel.uiState.collectAsStateWithLifecycle()

                TodaySection(
                    state = state,
                    onToggle = viewModel::toggle,
                    onRetry = viewModel::load,
                    onSeeAll = { }
                )
            }
        }
    }
}

@Composable
private fun HomeBackgroundDecorations(modifier: Modifier = Modifier) {
    Box(modifier = modifier) {
        BotanicalDecoration(
            imageRes = R.drawable.cloud_1,
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(top = 2.dp)
                .offset(x = 20.dp)
                .height(55.dp),
            opacity = 0.25f
        )
        BotanicalDecoration(
            imageRes = R.drawable.shape_1,
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(top = 65.dp)
                .offset(x = (-20).dp)
                .height(105.dp),
            opacity = 0.75f
        )
        BotanicalDecoration(
            imageRes = R.drawable.shape_1,
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(top = 75.dp)
                .offset(x = 90.dp)
                .height(155.dp),
            opacity = 0.75f
        )
        BotanicalDecoration(
            imageRes = R.drawable.leaf_1,
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(top = 65.dp)
                .offset(x = (-20).dp)
                .height(105.dp),
            opacity = 0.65f
        )
        BotanicalDecoration(
            imageRes = R.drawable.leaf_6,
            modifier = Modifier
                .align(Alignment.Center)
                .offset(x = 170.dp, y = (-25).dp)
                .padding(bottom = 100.dp)
                .height(70.dp),
            opacity = 0.45f
        )
        BotanicalDecoration(
            imageRes = R.drawable.leaf_9,
            modifier = Modifier
                .align(Alignment.BottomStart)
                .offset(x = 5.dp, y = (-150).dp)
                .padding(bottom = 100.dp)
                .height(100.dp)
                .rotate(15f),
            opacity = 0.45f
        )
        BotanicalDecoration(
            imageRes = R.drawable.shape_2,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(top = 75.dp)
                .offset(x = 50.dp)
                .height(155.dp),
            opacity = 0.25f
        )
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    PlantGuideTheme {
        HomeScreen()
    }
}