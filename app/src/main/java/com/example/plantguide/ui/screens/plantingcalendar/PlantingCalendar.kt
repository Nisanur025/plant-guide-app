package com.example.plantguide.ui.screens.plantingcalendar

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.plantguide.R
import com.example.plantguide.ui.components.BotanicalDecoration
import com.example.plantguide.ui.components.CustomTopBar
import com.example.plantguide.ui.screens.plantingcalendar.components.PlantingCalendarItem
import com.example.plantguide.ui.screens.plantingcalendar.components.PlantingCalendarUiState
import com.example.plantguide.ui.screens.plantingcalendar.components.PlantingMonthsCard
import com.example.plantguide.ui.screens.plantingcalendar.components.PlantingSummaryCard
import com.example.plantguide.ui.theme.CreamBg
import com.example.plantguide.ui.theme.DarkGreen
import java.util.Calendar

private val MONTHS_FULL = listOf(
    "Ocak", "Şubat", "Mart", "Nisan", "Mayıs", "Haziran",
    "Temmuz", "Ağustos", "Eylül", "Ekim", "Kasım", "Aralık"
)

private val samplePlants = listOf(
    PlantingCalendarItem(
        id = 1,
        name = "Ispanak",
        activeMonths = listOf(1, 2, 3, 10, 11, 12)
    ),
    PlantingCalendarItem(
        id = 2,
        name = "Sarımsak",
        activeMonths = listOf(1, 2, 10, 11, 12)
    ),
    PlantingCalendarItem(
        id = 3,
        name = "Bakla",
        activeMonths = listOf(10, 11, 12)
    )
)

@Composable
fun PlantingCalendar(
    uiState: PlantingCalendarUiState = PlantingCalendarUiState(plants = samplePlants),
    initialMonthIndex: Int = Calendar.getInstance().get(Calendar.MONTH),
    onRetry: () -> Unit = {},
    onBack: () -> Unit = {}
) {
    var selectedMonthIndex by remember { mutableIntStateOf(initialMonthIndex) }
    var query by rememberSaveable { mutableStateOf("") }

    val selectedMonthNumber = selectedMonthIndex + 1
    val selectedMonthName = MONTHS_FULL.getOrElse(selectedMonthIndex) { "Aralık" }

    val filteredPlants = remember(uiState.plants, selectedMonthNumber, query) {
        val trimmed = query.trim()
        uiState.plants.filter { plant ->
            val matchesMonth = selectedMonthNumber in plant.activeMonths
            val matchesQuery = trimmed.isEmpty() ||
                    plant.name.contains(trimmed, ignoreCase = true)
            matchesMonth && matchesQuery
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = CreamBg
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            Box(modifier = Modifier.fillMaxWidth()) {
                BotanicalDecoration(
                    imageRes = R.drawable.leaf_6,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .offset(x = 40.dp, y = 0.dp)
                        .height(100.dp)
                        .rotate(45f),
                    opacity = 0.45f
                )
                CustomTopBar(
                    title = "Ekim Takvimi",
                    subtitle = "Ekim zamanlarını keşfedin.",
                    leftPainter = painterResource(R.drawable.ic_chevron_left),
                    onLeftIconClick = onBack,
                    showHandDraw = true,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )
            }

            // Kaydırılabilir özet kartı + bitki listesi
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                item {
                    Box {
                        PlantingSummaryCard(
                            count = filteredPlants.size,
                            month = selectedMonthName,
                            query = query,
                            onQueryChange = { query = it },
                            selectedMonthIndex = selectedMonthIndex,
                            onMonthSelect = { selectedMonthIndex = it }
                        )
                        BotanicalDecoration(
                            imageRes = R.drawable.leaf_2,
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .offset(x = (-40).dp, y = 3.dp)
                                .height(80.dp)
                                .rotate(10f),
                            opacity = 0.45f
                        )
                    }
                }

                when {
                    uiState.isLoading -> {
                        item {
                            CircularProgressIndicator(
                                color = DarkGreen,
                                modifier = Modifier.padding(32.dp)
                            )
                        }
                    }

                    uiState.errorMessage != null -> {
                        item {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.padding(24.dp)
                            ) {
                                Text(
                                    text = uiState.errorMessage,
                                    color = DarkGreen
                                )
                                Spacer(Modifier.height(12.dp))
                                Button(
                                    onClick = onRetry,
                                    colors = ButtonDefaults.buttonColors(containerColor = DarkGreen)
                                ) {
                                    Text("Tekrar Dene", color = Color.White)
                                }
                            }
                        }
                    }

                    filteredPlants.isEmpty() -> {
                        item {
                            val emptyMessage = if (uiState.plants.isEmpty()) {
                                "Supabase'de kayıtlı ekim takvimi verisi bulunamadı."
                            } else {
                                "$selectedMonthName ayında uygun ürün bulunamadı."
                            }
                            Text(
                                text = emptyMessage,
                                color = DarkGreen,
                                modifier = Modifier.padding(24.dp)
                            )
                        }
                    }

                    else -> {
                        items(items = filteredPlants, key = { it.id }) { plant ->
                            PlantingMonthsCard(
                                plantName = plant.name,
                                plantingMethod = plant.plantingMethod,
                                dotColor = plant.dotColor,
                                activeMonths = plant.activeMonths,
                                seedLeadWeeks = plant.seedLeadWeeks
                            )
                            Spacer(Modifier.height(10.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
fun PlantingCalendarPreview() {
    PlantingCalendar()
}