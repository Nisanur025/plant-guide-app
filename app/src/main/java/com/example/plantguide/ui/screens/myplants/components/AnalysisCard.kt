package com.example.plantguide.ui.screens.myplants.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import com.example.plantguide.model.AnalysisState

@Composable
fun AnalysisCard(
    analysis: AnalysisState,
    confirmedName: String?,
    manualName: String,
    onConfirm: () -> Unit,
    onChange: () -> Unit,
    onManualNameChange: (String) -> Unit,
    onRetry: () -> Unit,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFAF6EA)),
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            when (analysis) {
                AnalysisState.Idle -> {
                    Text("Bitkiyi tanımak için bir fotoğraf çek.", style = MaterialTheme.typography.bodyMedium)
                }

                AnalysisState.Analyzing -> {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        CircularProgressIndicator(Modifier.size(20.dp), strokeWidth = 2.dp)
                        Spacer(Modifier.width(12.dp))
                        Text("Bitki analiz ediliyor...", style = MaterialTheme.typography.bodyMedium)
                    }
                }

                is AnalysisState.Identified -> {
                    Text(analysis.name, style = MaterialTheme.typography.titleMedium)
                    Text(
                        analysis.latinName,
                        style = MaterialTheme.typography.bodySmall,
                        fontStyle = FontStyle.Italic,
                    )
                    if (confirmedName == null) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(onClick = onConfirm) { Text("Evet, doğru") }
                            OutlinedButton(onClick = onChange) { Text("Değiştir") }
                        }
                    } else {
                        Text("✓ Onaylandı", style = MaterialTheme.typography.labelLarge)
                    }
                }

                AnalysisState.Unsure -> {
                    Text("Emin olamadık. Bitkinin adını yazar mısın?", style = MaterialTheme.typography.bodyMedium)
                    ManualNameField(manualName, onManualNameChange)
                }

                AnalysisState.Error -> {
                    Text(
                        "Analiz başarısız oldu.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.error,
                    )
                    OutlinedButton(onClick = onRetry) { Text("Tekrar dene") }
                    ManualNameField(manualName, onManualNameChange)
                }
            }
        }
    }
}

@Composable
private fun ManualNameField(value: String, onChange: (String) -> Unit) {
    OutlinedTextField(
        value = value,
        onValueChange = onChange,
        label = { Text("Bitki adı") },
        singleLine = true,
        modifier = Modifier.fillMaxWidth(),
    )
}