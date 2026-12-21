package com.example.plantguide.ui.screens.home.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.plantguide.ui.screens.home.TodayUiState
import com.example.plantguide.ui.screens.home.data.TodoTask
import com.example.plantguide.ui.theme.PoppinsFamily

@Composable
fun TodaySection(
    state: TodayUiState,
    onToggle: (TodoTask) -> Unit,
    onRetry: () -> Unit,
    onSeeAll: () -> Unit,
    modifier: Modifier = Modifier
) {
    val visibleTasks = (state as? TodayUiState.Success)?.tasks?.take(3).orEmpty()

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        TodayHeader(count = visibleTasks.size, onSeeAll = onSeeAll)
        Spacer(Modifier.height(12.dp))

        when (state) {
            is TodayUiState.Loading -> {
                Box(
                    Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            is TodayUiState.Error -> {
                Column(
                    Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = state.message,
                        style = MaterialTheme.typography.bodyMedium,
                        fontFamily = PoppinsFamily
                    )
                    TextButton(onClick = onRetry) {
                        Text(
                            text = "Tekrar dene",
                            style = MaterialTheme.typography.labelMedium,
                            fontFamily = PoppinsFamily,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }

            is TodayUiState.Success -> {
                if (visibleTasks.isEmpty()) {
                    Text(
                        text = "Bugün için görev yok.",
                        style = MaterialTheme.typography.bodyMedium,
                        fontFamily = PoppinsFamily,
                        modifier = Modifier.padding(16.dp)
                    )
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        TodoTimeline(
                            tasks = state.tasks.take(3),
                            onToggle = onToggle
                        )
                    }
                }
            }
        }
    }
}