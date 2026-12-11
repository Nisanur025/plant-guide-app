package com.example.plantguide.data

import com.example.plantguide.R
import com.example.plantguide.model.Plant
import com.example.plantguide.model.PlantNeed

val FakePlants = listOf(
    Plant("1", "Gül", "İç Mekan", 0.5f, R.drawable.plant_rose,
        needs = setOf(PlantNeed.PRUNING)),
    Plant("2", "Limon Ağacı", "Dış Mekan", 0.5f, R.drawable.plant_lemon,
        isIndoor = false, needs = setOf(PlantNeed.WATER)),
    Plant("3", "Aloe Vera", "İç Mekan", 0.5f, R.drawable.plant_aloe),
    Plant("4", "Devetabanı", "İç Mekan", 0.5f, R.drawable.plant_monstera),
)