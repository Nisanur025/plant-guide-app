package com.example.plantguide.ui.screens.myplants.data

import android.net.Uri
import kotlinx.coroutines.delay

class FakePlantRepository : PlantRepository {
    override suspend fun identify(uri: Uri): IdentifyResult {
        delay(1500)
        return IdentifyResult("Monstera", "Monstera deliciosa", 0.92f)
    }

    override suspend fun save(plant: NewPlant): Result<Unit> {
        delay(800)
        return Result.success(Unit)
    }
}