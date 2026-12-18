package com.example.plantguide.ui.screens.plantdetail.components

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color
import com.example.plantguide.R

data class Accent(val color: Color, val soft: Color)

private val Sage = Accent(Color(0xFF5F8D4E), Color(0xFFE4EEDC))       // adaçayı yeşili
private val SeaGlass = Accent(Color(0xFF3F8F86), Color(0xFFDCEEEA))   // deniz camı / petrol yeşili
private val Mustard = Accent(Color(0xFFB8922F), Color(0xFFF5ECD0))    // hardal / altın sarısı
private val Lavender = Accent(Color(0xFF7C7FB0), Color(0xFFE8E8F3))   // lavanta
private val Moss = Accent(Color(0xFF7A8450), Color(0xFFEAEDDA))       // yosun / zeytin
private val Slate = Accent(Color(0xFF4A7A8C), Color(0xFFDEEAEF))      // gece mavisi / çelik mavisi (uyku)
private val Rose = Accent(Color(0xFFB5645F), Color(0xFFF5E1DF))       // gül kurusu (böcek / uyarı)
private val Default = Accent(Color(0xFF4F7F52), Color(0xFFE6EFE4))


fun accentForIcon(@DrawableRes iconRes: Int): Accent = when (iconRes) {
    R.drawable.ic_analysis -> Lavender
    R.drawable.ic_drop -> SeaGlass
    R.drawable.ic_wind -> Moss
    R.drawable.ic_sprout -> Sage
    R.drawable.ic_sun -> Mustard
    R.drawable.ic_sleep -> Slate
    R.drawable.ic_bug -> Rose
    else -> Default
}