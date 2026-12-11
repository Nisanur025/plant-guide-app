package com.example.plantguide.ui.screens.myplants.components

import com.example.plantguide.model.Plant
import com.example.plantguide.model.PlantNeed

enum class PlantFilter(val label: String, val matches: (Plant) -> Boolean) {
    ALL("Tümü", { true }),
    WATER("Sulama Bekleyenler", { PlantNeed.WATER in it.needs }),
    PRUNING("Budama Bekleyenler", { PlantNeed.PRUNING in it.needs }),
    INDOOR("İç Mekan", { it.isIndoor }),
    OUTDOOR("Dış Mekan", { !it.isIndoor })
}