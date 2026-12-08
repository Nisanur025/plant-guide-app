package com.example.plantguide.ui.screens.notification.components
import com.example.plantguide.R

enum class NotificationType { WATERING, LIGHT, FERTILIZER, GENERAL }

fun NotificationType.iconRes() = when (this) {
    NotificationType.WATERING -> R.drawable.ic_drop
    NotificationType.LIGHT -> R.drawable.ic_sun
    else -> R.drawable.ic_notification
}