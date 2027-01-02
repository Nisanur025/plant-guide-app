package com.example.plantguide.ui.screens.home

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import com.example.plantguide.ui.theme.CardColor
import com.example.plantguide.ui.theme.DarkGreen
import com.example.plantguide.ui.theme.PlantGuideTheme
import kotlin.collections.listOf
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.LaunchedEffect
import com.example.plantguide.NotesViewModel
import com.example.plantguide.ui.screens.home.components.formatLastRecord
import com.example.plantguide.ui.screens.plantingcalendar.PlantingCalendarViewModel
import com.example.plantguide.ui.theme.MutedText
import java.util.Locale
import java.util.Calendar
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onNotificationClick: () -> Unit = {},
    onOpenCamera: () -> Unit = {},
    onWeatherClick: () -> Unit = {},
    onPlantingCalendarClick: () -> Unit = {},
    onJournalClick: () -> Unit = {},
    onCalendarClick: () -> Unit = {},
) {
    val scrollState = rememberScrollState()
    val hasUnread by NotificationRepository.hasUnread
        .collectAsStateWithLifecycle(initialValue = false)

    var isSheetOpen by remember {mutableStateOf(false)}

    val plantingCalendarViewModel : PlantingCalendarViewModel = viewModel()
    val plantingState by plantingCalendarViewModel.uiState.collectAsStateWithLifecycle()
    val currentMonthName = Calendar.getInstance()
        .getDisplayName(Calendar.MONTH, Calendar.LONG, Locale("tr", "TR"))
        .orEmpty()

    val currentMonthNumber = Calendar.getInstance().get(Calendar.MONTH) + 1

    val plantingSubtitle =
        if (plantingState.isLoading || plantingState.errorMessage != null) {
            currentMonthName
        } else {
            val count = plantingState.plants.count { currentMonthNumber in it.activeMonths }
            "$currentMonthName · $count öneri"
        }

    val notesViewModel : NotesViewModel = viewModel()
    LaunchedEffect(Unit) {notesViewModel.load() }
    val journalSubtitle = formatLastRecord(notesViewModel.notes.map { it.date })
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
                title = "Bitki Kılavuzu",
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
                        plantingSubtitle =plantingSubtitle,
                        journalSubtitle = journalSubtitle,
                        onHealthClick = {isSheetOpen = true},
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
                    Spacer(Modifier.height(20.dp))
                }
            }
        }
        PlantStatusBottomSheet(
            isSheetOpen = isSheetOpen,
            onDismiss = { isSheetOpen = false }
        )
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
private data class PlantCareItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val btnText: String
)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PlantStatusBottomSheet(
    isSheetOpen: Boolean,
    onDismiss: () -> Unit,
    onCareActionClick: (PlantCareItem) -> Unit = {}
) {
    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = false
    )

    val careItems = remember {
        listOf(
            PlantCareItem(
                id = "monstera_1",
                title = "Monstera Deliciosa",
                subtitle = "Toprak yüzeyi kurudu · Sulama zamanı",
                btnText = "Suladım"
            ),
            PlantCareItem(
                id = "ficus_2",
                title = "Ficus Elastica",
                subtitle = "Yapraklarda hafif tozlanma var",
                btnText = "Analiz Et"
            ),
            PlantCareItem(
                id = "spathiphyllum_3",
                title = "Yelken Çiçeği",
                subtitle = "Dolaylı ışık alan köşeye taşınmalı",
                btnText = "Yerini Değiştirdim"
            )
        )
    }

    if (isSheetOpen) {
        ModalBottomSheet(
            onDismissRequest = onDismiss,
            sheetState = sheetState,
            modifier = Modifier.fillMaxHeight(),
            containerColor = MaterialTheme.colorScheme.background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp, vertical = 12.dp)
            ) {
                Text(
                    text = "Bakım Bekleyen Bitkiler",
                    style = MaterialTheme.typography.titleMedium,
                    color = DarkGreen
                )
                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider(
                    modifier = Modifier.fillMaxWidth(),
                    color = MutedText,
                    thickness = 1.dp
                )
                Spacer(modifier = Modifier.height(8.dp))

                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    items(
                        items = careItems,
                        key = { item -> item.id },
                        contentType = { "HealthCard" }
                    ) { note ->
                        HealthCard(
                            title = note.title,
                            subtitle = note.subtitle,
                            onBtnText = note.btnText,
                            onBtnClick = { onCareActionClick(note) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp)
                        )
                    }
                }
            }
        }
    }
}
@Composable
private fun HealthCard(
    onBtnClick: () -> Unit = {},
    title: String,
    subtitle: String,
    onBtnText: String,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onBtnClick,
        modifier = modifier,
        shape = RoundedCornerShape(24.dp),
        color = CardColor,
        shadowElevation = 1.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = 5.dp)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MutedText
                )
            }
            Button(
                onClick = onBtnClick,
                colors = ButtonDefaults.buttonColors(containerColor = DarkGreen),
                modifier = Modifier.padding(start = 10.dp)
            ) {
                Text(text = onBtnText)
            }
        }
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