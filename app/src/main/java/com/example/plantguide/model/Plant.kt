package com.example.plantguide.model

data class Plant(
    val id: String,
    val name: String,
    val location: String,
    val waterLevel: Float,
    val imageRes: Int,
    val isIndoor: Boolean = true,
    val needs: Set<PlantNeed> = emptySet()
)

enum class PlantNeed(val label: String) {
    WATER("Bugün Sula"),
    PRUNING("Budama Yakın"),
    FERTILIZER("Gübreleme Yakın")
}