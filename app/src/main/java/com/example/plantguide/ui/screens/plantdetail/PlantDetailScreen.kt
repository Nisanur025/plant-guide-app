package com.example.plantguide.ui.screens.plantdetail

import com.example.plantguide.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.plantguide.data.FakePlants
import com.example.plantguide.ui.components.CustomTopBar
import com.example.plantguide.ui.theme.CreamBg

@Composable

fun PlantDetailScreen(
    plantId: String?,
    onBack: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamBg)
    ) {
        CustomTopBar(
            title = "Bitki Detayı",
            subtitle = "Her gün biraz daha yeşil",
            leftPainter = painterResource(R.drawable.ic_chevron_left),
            onLeftIconClick = onBack,
            modifier = Modifier.padding(horizontal = 8.dp)
        )
    }
}

@Preview
@Composable
fun PlantDetailScreenPreview() {
    PlantDetailScreen(plantId = FakePlants.first().id.toString())
}