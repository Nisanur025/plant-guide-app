package com.example.plantguide.ui.screens.plantdetail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.plantguide.data.FakePlants

@Composable

fun PlantDetailScreen(plantId: String?){
    Column(
        modifier = Modifier.fillMaxSize()
            .background(Color.White)
    ) {
        val plant = FakePlants.find { it.id.toString() == plantId }
        Text(plant?.name ?: "Bitki bulunamadı")
        Text("Plants Detail Screen")
    }
}

@Preview
@Composable
fun PlantDetailScreenPreview(){
    PlantDetailScreen(plantId = FakePlants.first().id.toString())
}