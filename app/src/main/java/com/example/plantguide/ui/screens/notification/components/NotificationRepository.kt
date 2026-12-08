package com.example.plantguide.ui.screens.notification.components

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import java.util.Date

object NotificationRepository {

    private const val DAY = 24L * 60 * 60 * 1000

    private val _items = MutableStateFlow(
        listOf(
            NotificationItem(1, "Sulama zamanı", "Monstera'nı sulamayı unutma.", Date(),
                NotificationType.WATERING.iconRes(), false),
            NotificationItem(2, "Işık uyarısı", "Sukulentin daha fazla ışık istiyor.",
                Date(System.currentTimeMillis() - DAY),
                NotificationType.LIGHT.iconRes(), true),
            NotificationItem(3, "Gübre zamanı", "Ficus'a bu ay gübre vermeyi unutma.",
                Date(System.currentTimeMillis() - 5 * DAY),
                NotificationType.GENERAL.iconRes(), false)
        )
    )
    val items: StateFlow<List<NotificationItem>> = _items.asStateFlow()
    val hasUnread: Flow<Boolean> =
        _items.map { list -> list.any { !it.isRead } }
            .distinctUntilChanged()

    fun markAsRead(id: Long) {
        _items.update { list -> list.map { if (it.id == id) it.copy(isRead = true) else it } }
    }

    fun markAllAsRead() {
        _items.update { list -> list.map { it.copy(isRead = true) } }
    }
}