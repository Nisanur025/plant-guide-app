package com.example.plantguide.ui.screens.notification.components

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import java.util.Calendar
import java.util.Date

class NotificationViewModel : ViewModel() {

    val groups: StateFlow<List<Pair<String, List<NotificationItem>>>> =
        NotificationRepository.items
            .map { list ->
                list.sortedByDescending { it.date }
                    .groupBy { groupTitle(it.date) }
                    .toList()
            }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val hasUnread: StateFlow<Boolean> =
        NotificationRepository.items
            .map { list -> list.any { !it.isRead } }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), false)

    fun markAsRead(id: Long) = NotificationRepository.markAsRead(id)

    fun markAllAsRead() = NotificationRepository.markAllAsRead()
}


private fun startOfDay(date: Date): Long =
    Calendar.getInstance().apply {
        time = date
        set(Calendar.HOUR_OF_DAY, 0)
        set(Calendar.MINUTE, 0)
        set(Calendar.SECOND, 0)
        set(Calendar.MILLISECOND, 0)
    }.timeInMillis

private fun groupTitle(date: Date): String {
    val todayStart = startOfDay(Date())
    val yesterdayStart = Calendar.getInstance().apply {
        timeInMillis = todayStart
        add(Calendar.DAY_OF_YEAR, -1)
    }.timeInMillis

    return when (startOfDay(date)) {
        todayStart -> "Bugün"
        yesterdayStart -> "Dün"
        else -> "Daha eski"
    }
}