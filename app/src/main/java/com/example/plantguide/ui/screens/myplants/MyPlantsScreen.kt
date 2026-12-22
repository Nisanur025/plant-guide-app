package com.example.plantguide.ui.screens.myplants

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.plantguide.R
import com.example.plantguide.data.FakePlants
import com.example.plantguide.ui.components.BotanicalDecoration
import com.example.plantguide.ui.components.CustomTopBar
import com.example.plantguide.ui.screens.myplants.components.AddPlantSheet
import com.example.plantguide.ui.screens.myplants.components.FilterChipRow
import com.example.plantguide.ui.screens.myplants.components.PlantCard
import com.example.plantguide.ui.screens.myplants.components.PlantFilter
import com.example.plantguide.ui.screens.myplants.components.SearchField
import com.example.plantguide.ui.theme.CreamBg
import com.example.plantguide.ui.theme.PlantGuideTheme

@Composable
fun MyPlantsScreen(onPlantClick : (String) -> Unit = {}) {
    var showAddSheet by remember { mutableStateOf(false) }
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = CreamBg
    ) {
        Box(modifier = Modifier.fillMaxSize()) {

            BotanicalDecoration(
                imageRes = R.drawable.leaf_5,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(top = 86.dp)
                    .offset(x = (-20).dp)
                    .height(105.dp),
                opacity = 0.55f
            )
            BotanicalDecoration(
                imageRes = R.drawable.leaf_6,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 135.dp)
                    .offset(x = 20.dp)
                    .height(105.dp),
                opacity = 0.55f
            )


            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
            ) {
                CustomTopBar(
                    title = "Bitkilerim",
                    subtitle = "Bahçende ${FakePlants.size} bitki bulunuyor",
                    actionContent = {
                        Button(onClick = { showAddSheet = true }) {
                            Icon(
                                painter = painterResource(R.drawable.ic_plus),
                                contentDescription = null,
                                modifier = Modifier.size(ButtonDefaults.IconSize)
                            )
                            Spacer(Modifier.width(ButtonDefaults.IconSpacing))
                            Text("Ekle", style = MaterialTheme.typography.bodyMedium)
                        }
                    },
                    showHandDraw = true,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )
                var query by rememberSaveable { mutableStateOf("") }
                var selectedFilter by rememberSaveable { mutableStateOf(PlantFilter.ALL) }

                val filteredPlants = FakePlants.filter { plant ->
                    plant.name.contains(query.trim(), ignoreCase = true) && selectedFilter.matches(plant)
                }
                SearchField(
                    query = query,
                    onQueryChange = { query = it},
                    "Bitki ara..." ,
                    modifier = Modifier
                        .fillMaxWidth()
                    .padding(start = 24.dp, end = 24.dp)
                )
                Spacer(Modifier.height(10.dp))
                FilterChipRow(selectedFilter = selectedFilter, onFilterChange = { selectedFilter = it })

                Spacer(Modifier.height(10.dp))

                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(filteredPlants, key = { it.id }) { plant ->
                        PlantCard(
                            plant = plant,
                            onWaterClick = { },
                            onClick = { onPlantClick(plant.id.toString()) }
                        )
                    }
                }
            }
        }
    }
    if (showAddSheet) {
        AddPlantSheet(onDismiss = { showAddSheet = false })
    }
}

@Preview(showBackground = true)
@Composable
fun MyPlantsScreenPreview() {
    PlantGuideTheme {
        MyPlantsScreen()
    }
}