package com.example.plantguide.ui.screens.plantdetail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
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
import com.example.plantguide.ui.screens.plantdetail.components.QuoteBanner
import com.example.plantguide.ui.screens.plantdetail.components.ReminderCard
import com.example.plantguide.ui.screens.plantdetail.data.fakeGuide
import com.example.plantguide.ui.screens.plantdetail.data.fakePlantDetails
import com.example.plantguide.ui.theme.CreamBg

@Composable
fun PlantDetailScreen(
    plantId: String?,
    onBack: () -> Unit = {}
) {
    // Kimliği eşleşen bitkiyi bul, yoksa ilkini göster
    val plant = fakePlantDetails.find { it.id == plantId } ?: fakePlantDetails.first()
    // Seçili sekme: 0 Gözlem, 1 Rehber, 2 Geçmiş
    var tab by rememberSaveable { mutableIntStateOf(0) }
    var activeRoutineId by rememberSaveable { mutableIntStateOf(1) }
    var showSheet by rememberSaveable { mutableStateOf(false) }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamBg)
    ) {
        Column(Modifier.fillMaxSize()) {
            CustomTopBar(
                title = "Bitki Detayı",
                subtitle = "Her gün biraz daha yeşil",
                leftPainter = painterResource(R.drawable.ic_chevron_left),
                onLeftIconClick = onBack,
                modifier = Modifier.padding(horizontal = 8.dp)
            )

            // Başlığın altındaki her şey kayar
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
                                plant.analysis,
                                onGalleryClick = {},
                                onCameraClick = {}
                            )
                        }
                        ReminderCard(plant.reminder, onSeeAllClick = {}, addReminderClick = {showSheet = true})
                        QuoteBanner(plant.bannerRes)
                    }
                    1-> {
                        GuideTab(plant.name, fakeGuide, activeRoutineId, onApplyRoutine = { activeRoutineId = it })
                    }
                    else ->{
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
    }
}


@Preview
@Composable
fun PlantDetailScreenPreview() {
    PlantDetailScreen(plantId = FakePlants.first().id.toString())
}