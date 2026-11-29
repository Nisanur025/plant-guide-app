package com.example.plantguide.ui.screens.myplants.components

import com.example.plantguide.ui.screens.myplants.data.FakePlantRepository
import com.example.plantguide.ui.screens.myplants.data.PlantRepository

object AppContainer {
    val plantRepository: PlantRepository by lazy { FakePlantRepository() }
}