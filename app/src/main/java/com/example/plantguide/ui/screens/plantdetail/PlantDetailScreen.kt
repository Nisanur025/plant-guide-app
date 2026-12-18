package com.example.plantguide.ui.screens.plantdetail

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.plantguide.R
import com.example.plantguide.data.FakePlants
import com.example.plantguide.ui.components.BotanicalDecoration
import com.example.plantguide.ui.components.CustomTopBar
import com.example.plantguide.ui.components.DottedWave
import com.example.plantguide.ui.components.WaveDecoration
import com.example.plantguide.ui.screens.plantdetail.components.BottomSheetAddReminder
import com.example.plantguide.ui.screens.plantdetail.components.CareTab
import com.example.plantguide.ui.screens.plantdetail.components.GuideTab
import com.example.plantguide.ui.screens.plantdetail.components.PhotoAnalysisCard
import com.example.plantguide.ui.screens.plantdetail.components.PlantDetailHeader
import com.example.plantguide.ui.screens.plantdetail.components.PlantDetailTabs
import com.example.plantguide.ui.screens.plantdetail.components.ProcessingScreen
import com.example.plantguide.ui.screens.plantdetail.components.QuoteBanner
import com.example.plantguide.ui.screens.plantdetail.components.ReminderCard
import com.example.plantguide.ui.screens.plantdetail.data.AnalysisStepItem
import com.example.plantguide.ui.screens.plantdetail.data.AnalysisStepStatus
import com.example.plantguide.ui.screens.plantdetail.data.PlantAnalysisUiState
import com.example.plantguide.ui.screens.plantdetail.data.fakeGuide
import com.example.plantguide.ui.screens.plantdetail.data.fakePlantDetails
import com.example.plantguide.ui.theme.CreamBg
import kotlinx.coroutines.delay

@Composable
fun PlantDetailScreen(
    plantId: String?,
    capturedImagePath: String? = null,
    onCapturedImageConsumed: () -> Unit = {},
    onProcessingChanged: (Boolean) -> Unit = {},
    onBack: () -> Unit = {},
    onOpenCamera: (String) -> Unit = {},
    onOpenGallery: (String) -> Unit = {},
    onSeeAllReminders: (String) -> Unit = {},
    onSeeAllPhotoAnalysis: (String) -> Unit = {}
) {
    val plant = fakePlantDetails.find { it.id == plantId } ?: fakePlantDetails.first()

    var tab by rememberSaveable { mutableIntStateOf(0) }
    var activeRoutineId by rememberSaveable { mutableIntStateOf(1) }
    var showSheet by rememberSaveable { mutableStateOf(false) }

    var showProcessing by rememberSaveable { mutableStateOf(false) }
    var analysisUiState by remember(plant.name) {
        mutableStateOf(createInitialAnalysisState(plant.name))
    }

    LaunchedEffect(showProcessing) {
        onProcessingChanged(showProcessing)
    }

    LaunchedEffect(capturedImagePath) {
        if (capturedImagePath != null) {
            analysisUiState = createInitialAnalysisState(plant.name)
            showProcessing = true
        }
    }

    LaunchedEffect(showProcessing) {
        if (showProcessing) {
            analysisUiState = analysisUiState.copy(
                progress = 0.32f,
                steps = listOf(
                    AnalysisStepItem(
                        1,
                        "Yaprak rengi ve canlılığı taranıyor...",
                        AnalysisStepStatus.ACTIVE
                    ),
                    AnalysisStepItem(
                        2,
                        "Leke ve zararlı izleri kontrol edilecek",
                        AnalysisStepStatus.PENDING
                    ),
                    AnalysisStepItem(
                        3,
                        "Kişisel bakım önerileri hazırlanacak",
                        AnalysisStepStatus.PENDING
                    )
                )
            )
            delay(3200L)
            if (!showProcessing) return@LaunchedEffect

            analysisUiState = analysisUiState.copy(
                progress = 0.68f,
                steps = listOf(
                    AnalysisStepItem(
                        1,
                        "Yaprak rengi ve canlılığı okundu",
                        AnalysisStepStatus.COMPLETED
                    ),
                    AnalysisStepItem(
                        2,
                        "Leke ve zararlı izleri taranıyor...",
                        AnalysisStepStatus.ACTIVE
                    ),
                    AnalysisStepItem(
                        3,
                        "Kişisel bakım önerileri hazırlanıyor",
                        AnalysisStepStatus.PENDING
                    )
                )
            )
            delay(3400L)
            if (!showProcessing) return@LaunchedEffect

            analysisUiState = analysisUiState.copy(
                progress = 0.92f,
                steps = listOf(
                    AnalysisStepItem(
                        1,
                        "Yaprak rengi ve canlılığı okundu",
                        AnalysisStepStatus.COMPLETED
                    ),
                    AnalysisStepItem(
                        2,
                        "Leke ve zararlı izleri kontrol edildi",
                        AnalysisStepStatus.COMPLETED
                    ),
                    AnalysisStepItem(
                        3,
                        "Kişisel bakım önerileri hazırlanıyor...",
                        AnalysisStepStatus.ACTIVE
                    )
                )
            )
            delay(3000L)
            if (!showProcessing) return@LaunchedEffect

            analysisUiState = analysisUiState.copy(
                progress = 1f,
                steps = analysisUiState.steps.map { it.copy(status = AnalysisStepStatus.COMPLETED) }
            )
            delay(400L)
            showProcessing = false
            onCapturedImageConsumed()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamBg)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            CustomTopBar(
                title = "Bitki Detayı",
                subtitle = "Her gün biraz daha yeşil",
                leftPainter = painterResource(R.drawable.ic_chevron_left),
                onLeftIconClick = onBack,
                modifier = Modifier.padding(horizontal = 8.dp)
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(bottom = 48.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Box {
                    WaveDecoration(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .fillMaxWidth()
                            .height(64.dp)
                    )
                    BotanicalDecoration(
                        imageRes = R.drawable.leaf_1,
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .offset(x = (-20).dp, y = 3.dp)
                            .height(60.dp)
                            .rotate(15f),
                        opacity = 0.5f
                    )
                    PlantDetailHeader(
                        name = plant.name,
                        latinName = plant.latinName,
                        status = plant.status,
                        location = plant.location,
                        imageRes = plant.imageRes
                    )
                }

                PlantDetailTabs(selected = tab, onSelect = { tab = it })

                when (tab) {
                    0 -> {
                        Box {
                            DottedWave(
                                modifier = Modifier
                                    .align(Alignment.BottomCenter)
                                    .offset(y = 31.dp)
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .rotate(-9f)
                            )
                            PhotoAnalysisCard(
                                analysis = plant.analysis,
                                onSeeAllClick = { onSeeAllPhotoAnalysis(plant.id) },
                                onGalleryClick = {},
                                onCameraClick = { onOpenCamera(plant.name) }
                            )
                        }
                        ReminderCard(
                            reminder = plant.reminder,
                            onSeeAllClick = { onSeeAllReminders(plant.id) },
                            addReminderClick = { showSheet = true }
                        )
                        QuoteBanner(plant.bannerRes)
                    }

                    1 -> {
                        GuideTab(
                            plantName = plant.name,
                            guide = fakeGuide,
                            activeRoutineId = activeRoutineId,
                            onApplyRoutine = { activeRoutineId = it }
                        )
                    }

                    else -> {
                        CareTab(plantId = plant.id)
                    }
                }
            }
        }

        if (showSheet) {
            BottomSheetAddReminder(
                plantName = plant.name,
                location = plant.location,
                onDismiss = { showSheet = false }
            )
        }

        AnimatedVisibility(
            visible = showProcessing,
            modifier = Modifier.fillMaxSize(),
            enter = fadeIn(
                animationSpec = tween(durationMillis = 700, easing = FastOutSlowInEasing)
            ) + scaleIn(
                animationSpec = tween(durationMillis = 700, easing = FastOutSlowInEasing),
                initialScale = 0.88f
            ),
            exit = fadeOut(
                animationSpec = tween(durationMillis = 500, easing = FastOutSlowInEasing)
            )
        ) {
            ProcessingScreen(
                uiState = analysisUiState,
                onCloseClick = {
                    showProcessing = false
                    onCapturedImageConsumed()
                },
                onCameraCancel = {
                    showProcessing = false
                    onCapturedImageConsumed()
                },
                plantImageRes = plant.imageRes,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

private fun createInitialAnalysisState(plantName: String): PlantAnalysisUiState {
    return PlantAnalysisUiState(
        contextLabel = "$plantName · Fotoğraf Analizi",
        title = "Analiz Ediliyor",
        subtitle = "Asistan $plantName yapraklarını ve dokusunu inceliyor...",
        progress = 0f,
        estimatedDurationText = "Bu işlem genellikle yaklaşık 10 saniye sürer.",
        steps = listOf(
            AnalysisStepItem(
                1,
                "Yaprak rengi ve canlılığı taranıyor...",
                AnalysisStepStatus.PENDING
            ),
            AnalysisStepItem(
                2,
                "Leke ve zararlı izleri kontrol edilecek",
                AnalysisStepStatus.PENDING
            ),
            AnalysisStepItem(
                3,
                "Kişisel bakım önerileri hazırlanacak",
                AnalysisStepStatus.PENDING
            )
        )
    )
}

@Preview
@Composable
fun PlantDetailScreenPreview() {
    PlantDetailScreen(plantId = FakePlants.first().id.toString())
}