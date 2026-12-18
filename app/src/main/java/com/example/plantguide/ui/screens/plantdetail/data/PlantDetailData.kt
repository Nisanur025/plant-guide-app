package com.example.plantguide.ui.screens.plantdetail.data
import androidx.annotation.DrawableRes
import com.example.plantguide.R

data class PlantDetail(
    val id: String,
    val name: String,
    val latinName: String,
    val status: String,
    val location: String,
    @DrawableRes val imageRes: Int,
    val analysis: PhotoAnalysis,
    val reminder: Reminder,
    @DrawableRes val bannerRes: Int
)

data class PhotoAnalysis(
    val timeAgo: String,
    val title: String,
    val description: String,
    @DrawableRes val photoRes: Int
)

data class Reminder(
    val title: String,
    val time: String,
    val badge: String
)

// Şimdilik sahte veri. İleride veritabanından gelecek.

val fakePlantDetails = listOf(
    PlantDetail(
        id = "1",
        name = "Gül",
        latinName = "Rosa hybrida",
        status = "Sağlıklı • Canlı",
        location = "İç Mekan",
        imageRes = R.drawable.plant_rose,
        analysis = PhotoAnalysis(
            timeAgo = "2 gün önce",
            title = "Yaprakta canlı, tomurcuk güçlü",
            description = "Leke veya zararlı görünmedi. Bir sonraki fotoğraf kontrolünü 5 gün sonra yapabilirsin.",
            photoRes = R.drawable.plant_rose
        ),
        reminder = Reminder("Sulama Kontrolü", "Yarın, 09:00", "Yakında"),
        bannerRes = R.drawable.banner_plant_detail
    )
)