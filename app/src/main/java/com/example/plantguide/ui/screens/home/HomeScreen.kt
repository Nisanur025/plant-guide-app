    package com.example.plantguide.ui.screens.home

    import android.os.Build
    import androidx.annotation.RequiresApi
    import androidx.compose.foundation.background
    import androidx.compose.foundation.layout.Box
    import androidx.compose.foundation.layout.Column
    import androidx.compose.foundation.layout.Spacer
    import androidx.compose.foundation.layout.fillMaxSize
    import androidx.compose.foundation.layout.fillMaxWidth
    import androidx.compose.foundation.layout.height
    import androidx.compose.foundation.layout.offset
    import androidx.compose.foundation.layout.padding
    import androidx.compose.foundation.layout.statusBarsPadding
    import androidx.compose.foundation.rememberScrollState
    import androidx.compose.foundation.verticalScroll
    import androidx.compose.material3.MaterialTheme
    import androidx.compose.runtime.Composable
    import androidx.compose.runtime.getValue
    import androidx.compose.ui.Alignment
    import androidx.compose.ui.Modifier
    import androidx.compose.ui.res.painterResource
    import androidx.compose.ui.tooling.preview.Preview
    import androidx.compose.ui.unit.dp
    import androidx.lifecycle.compose.collectAsStateWithLifecycle
    import androidx.lifecycle.viewmodel.compose.viewModel
    import com.example.plantguide.R
    import com.example.plantguide.ui.components.BotanicalDecoration
    import com.example.plantguide.ui.components.CustomTopBar
    import com.example.plantguide.ui.screens.home.components.AnalysisHeroCard
    import com.example.plantguide.ui.screens.home.components.CharacterHeight
    import com.example.plantguide.ui.screens.home.components.CharacterOverlap
    import com.example.plantguide.ui.screens.home.components.GardenOverviewSection
    import com.example.plantguide.ui.screens.home.components.HomeCharacterSection
    import com.example.plantguide.ui.screens.home.components.TodaySection
    import com.example.plantguide.ui.screens.home.components.WeatherChip
    import com.example.plantguide.ui.screens.notification.components.NotificationRepository
    import com.example.plantguide.ui.theme.PlantGuideTheme

    @RequiresApi(Build.VERSION_CODES.O)
    @Composable
    fun HomeScreen(
        modifier: Modifier = Modifier,
        onNotificationClick: () -> Unit = {},
        onOpenCamera: () -> Unit = {},
        onWeatherClick: () -> Unit = {},
        onPlantingCalendarClick: () -> Unit = {},
        onJournalClick: () -> Unit = {},
        onGardenDetailClick: () -> Unit = {},
        onCalendarClick: () -> Unit = {},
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

                WeatherChip(
                    temperature = "18°C",
                    onClick = onWeatherClick,
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .padding(start = 150.dp, top = 20.dp)
                )
            }

            // Kaydırılan alan
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(scrollState)
            ) {

                Box(modifier = Modifier.fillMaxWidth()) {
                    HomeBackgroundDecorations(modifier = Modifier.matchParentSize())

                    Column(modifier = Modifier.fillMaxWidth()) {
                        // Karakter + Bitki Analizi hero kartı
                        Box(modifier = Modifier.fillMaxWidth()) {
                            AnalysisHeroCard(
                                onScanClick = onOpenCamera,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp)
                                    .padding(top = (CharacterHeight - CharacterOverlap).coerceAtLeast(0.dp))
                            )
                            HomeCharacterSection()
                        }

                        // Bahçenin durumu: sağlık kartı + Ekim Takvimi + notlarım
                        GardenOverviewSection(
                            totalPlants = 12,
                            healthPercent = 92,
                            healthLabel = "Çok İyi",
                            balancedPlants = 9,
                            needCareCount = 3,
                            plantingSubtitle = "Aralık · 2 öneri",
                            journalSubtitle = "Son kayıt: Dün",
                            onHealthClick = onGardenDetailClick,
                            onPlantingCalendarClick = onPlantingCalendarClick,
                            onJournalClick = onJournalClick,
                            modifier = Modifier.padding(
                                start = 16.dp, end = 16.dp, top = 20.dp, bottom = 16.dp
                            )
                        )

                        val viewModel: TodayViewModel = viewModel()
                        val state by viewModel.uiState.collectAsStateWithLifecycle()

                        Spacer(Modifier.height(10.dp))
                        TodaySection(
                            state = state,
                            onToggle = viewModel::toggle,
                            onRetry = viewModel::load,
                            onSeeAll = onCalendarClick
                        )
                    }
                }
            }
        }
    }

    @Composable
    private fun HomeBackgroundDecorations(modifier: Modifier = Modifier) {
        Box(modifier = modifier) {

            BotanicalDecoration(
                imageRes = R.drawable.shape_1,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(top = 49.dp)
                    .offset(x = (-20).dp)
                    .height(105.dp),
                opacity = 0.75f
            )
            BotanicalDecoration(
                imageRes = R.drawable.shape_1,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(top = 59.dp)
                    .offset(x = 90.dp)
                    .height(155.dp),
                opacity = 0.75f
            )
            BotanicalDecoration(
                imageRes = R.drawable.leaf_1,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(top = 49.dp)
                    .offset(x = (-20).dp)
                    .height(105.dp),
                opacity = 0.65f
            )
            BotanicalDecoration(
                imageRes = R.drawable.leaf_6,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 244.dp)
                    .offset(x = 40.dp)
                    .height(70.dp),
                opacity = 0.45f
            )
            BotanicalDecoration(
                imageRes = R.drawable.shape_2,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 59.dp)
                    .offset(x = 50.dp)
                    .height(155.dp),
                opacity = 0.25f
            )
            BotanicalDecoration(
                imageRes = R.drawable.leaf_5,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(top = 549.dp)
                    .offset(x = (-35).dp)
                    .height(60.dp),
                opacity = 0.45f
            )
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    @Preview(showBackground = true)
    @Composable
    fun HomeScreenPreview() {
        PlantGuideTheme {
            HomeScreen()
        }
    }