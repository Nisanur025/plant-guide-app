package com.example.plantguide.ui.screens.settings.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.plantguide.ui.components.SettingsMenuItem
import com.example.plantguide.ui.components.SettingsMenuRow
import com.example.plantguide.ui.theme.LabelColor

@Composable
fun SettingsGroup(
    title: String,
    items: List<SettingsMenuItem>,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.padding(top = 20.dp)) {
        Text(
            text = title,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            color = LabelColor,
            modifier = Modifier.padding(start = 8.dp)
        )
        items.forEach { SettingsMenuRow(it) }
    }
}