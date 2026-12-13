package com.example.plantguide.ui.screens.plantdetail.data

import com.example.plantguide.R

data class CareTip(
    val iconRes: Int,
    val title: String,
    val description: String
)

data class CareRoutine(
    val id: Int,
    val iconRes: Int,
    val title: String,
    val description: String
)

data class PlantProblem(
    val iconRes: Int,
    val title: String,
    val description: String
)
data class PlantGuide(
    val tips: List<CareTip>,
    val routines: List<CareRoutine>,
    val problems: List<PlantProblem>
)

val fakeGuide = PlantGuide(
    tips = listOf(
        CareTip(R.drawable.ic_sun, "5-6 Saat Sabah Güneşi", "Doğrudan ışık konusunda idealdir."),
        CareTip(R.drawable.ic_drop, "Kökten Derin Sulama", "Topraktan sulanmalı, yapraklara su verilmemelidir."),
        CareTip(R.drawable.ic_wind, "Ferah Hava Akışı", "Etkili hava dolaşımı mantar riskini azaltır.")
    ),
    routines = listOf(
        CareRoutine(1, R.drawable.ic_sleep, "Kış Dinlenme Rutini", "Haftada 1 sulama • 7 günde 1 fotoğraf"),
        CareRoutine(2, R.drawable.ic_sprout, "İlkbahar Tomurcuk Rutini", "3 günde 1 sulama • 15 günde 1 besin")
    ),
    problems = listOf(
        PlantProblem(R.drawable.ic_bug, "Külleme (Beyaz Pudra İzi)", "Yaprakta beyaz toz görünürse fotoğraf çek.")
    )
)