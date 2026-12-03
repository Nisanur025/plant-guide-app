package com.example.plantguide.ui.theme

import androidx.compose.ui.graphics.Color

val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

val Cream = Color(0xFFF7F1E5)
val DarkGreen = Color(0xFF105812)
val UnselectedGray = Color(0xFF8A8F7F)
val CardPeach = Color(0xFFFBEDE0)
val LeafGreen = Color(0xFF4F6B53)
val SoftGreen = Color(0xFFD5E2D0)
val Green = Color(0xFF5F755F)
val UrgentText = Color(0xFFC0392B)
val TextDark = Color(0xFF3B3A36)
val TextMuted = Color(0xFF7A766E)
val GoldLine = Color(0xFFD9B77A)
val ScreenBackground = Color(0xFFE9EFE3)  // açık yeşilimsi zemin
val BubbleUser       = Color(0xFFF7F3E8)  // kullanıcı / bot balonu (krem)
val BubbleInfo       = Color(0xFFA9BBA0)  // öneri kartı (adaçayı yeşili)
val GreenPrimary     = Color(0xFF3E6B4F)  // gönder butonu, ikonlar

val CreamBg = Color(0xFFF6F1E3)
val CellBg = Color(0xFFF0E9E7)
val LightGreen = Color(0xFFD5E0C3)
val MutedText = Color(0xFF8A917D)
val BodyText = Color(0xFF1F2A20)

enum class EventType(val color: Color, val label: String, val shortLabel: String) {
    EKIM(Color(0xFF5E8F4E), "Ekim Zamanı", "Ekim"),
    BAKIM(Color(0xFFE0A526), "Bakım Günü", "Bakım"),
    HASAT(Color(0xFFA25DB5), "Hasat Zamanı", "Hasat")
}