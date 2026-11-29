package com.example.plantguide.ui.screens.myplants.data

import android.net.Uri
import com.example.plantguide.model.LastWatered
import com.example.plantguide.model.LightLevel
import com.example.plantguide.model.PlantLocation
import com.example.plantguide.model.PotType

data class IdentifyResult(val name: String, val latinName: String, val confidence: Float)

data class NewPlant(
    val name: String,
    val photo: Uri,
    val location: PlantLocation,
    val light: LightLevel,
    val pot: PotType,
    val lastWatered: LastWatered,
    val note: String,
)

interface PlantRepository {
    suspend fun identify(uri: Uri): IdentifyResult
    suspend fun save(plant: NewPlant): Result<Unit>
}