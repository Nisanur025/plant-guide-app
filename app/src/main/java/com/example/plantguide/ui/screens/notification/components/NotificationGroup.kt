package com.example.plantguide.ui.screens.notification.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.plantguide.ui.theme.LabelColor

@Composable
fun NotificationGroup(
    title: String,
    items: List<NotificationItem>,
    modifier: Modifier = Modifier,
    onItemClick: (NotificationItem) -> Unit = {}
){
    Column(modifier = modifier.padding(top = 20.dp)) {
        Text(
            text = title,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            color = LabelColor,
            modifier = Modifier.padding(start = 8.dp)
        )
        items.forEach { NotificationRow(item = it, onClick = { onItemClick(it) }) }
    }
}