package com.example.plantguide.ui.screens.mynotes.components

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.plantguide.R
import com.example.plantguide.data.NoteType
import com.example.plantguide.data.PlantNote
import com.example.plantguide.ui.components.BotanicalDecoration
import com.example.plantguide.ui.theme.CardColor
import com.example.plantguide.ui.theme.CreamBg
import com.example.plantguide.ui.theme.DarkGreen
import com.example.plantguide.ui.theme.LoraFontFamily
import com.example.plantguide.ui.theme.SageBorder
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

private val DeleteRed = Color(0xFFB33A2D)

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun NoteDetailScreen(
    note: PlantNote,
    onBack: () -> Unit,
    onUpdateNote: (PlantNote) -> Unit,
    onDeleteNote: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var isEditing by rememberSaveable(note.id) { mutableStateOf(false) }
    var showDatePicker by rememberSaveable { mutableStateOf(false) }
    var showDeleteDialog by rememberSaveable { mutableStateOf(false) }

    var draftTitle by remember(note.id, isEditing) { mutableStateOf(note.title) }
    var draftContent by remember(note.id, isEditing) { mutableStateOf(note.content) }
    var draftPlantName by remember(note.id, isEditing) { mutableStateOf(note.plantName) }
    var draftType by remember(note.id, isEditing) { mutableStateOf(note.type) }
    var draftDate by remember(note.id, isEditing) { mutableStateOf(note.date) }
    var draftDateMillis by remember(note.id, isEditing) { mutableStateOf<Long?>(null) }

    BackHandler {
        when {
            showDeleteDialog -> showDeleteDialog = false
            isEditing -> isEditing = false
            else -> onBack()
        }
    }

    Surface(
        modifier = modifier.fillMaxSize(),
        color = CreamBg
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            BotanicalDecoration(
                imageRes = R.drawable.leaf_5,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(top = 86.dp)
                    .offset(x = (-20).dp)
                    .height(105.dp),
                opacity = 0.55f
            )
            BotanicalDecoration(
                imageRes = R.drawable.leaf_3,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 10.dp)
                    .offset(x = 20.dp,y = (-20).dp)
                    .height(105.dp),
                opacity = 0.55f
            )
            BotanicalDecoration(
                imageRes = R.drawable.leaf_4,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(top = 10.dp)
                    .offset(x = (-20).dp,y = 20.dp)
                    .height(105.dp),
                opacity = 0.55f
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .navigationBarsPadding()
                    .imePadding()
                    .padding(horizontal = 20.dp, vertical = 12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = {
                            if (isEditing) isEditing = false else onBack()
                        }
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_chevron_left),
                            contentDescription = "Geri",
                            tint = DarkGreen
                        )
                    }

                    Text(
                        text = if (isEditing) "Notu Düzenle" else "Not Detayı",
                        style = MaterialTheme.typography.titleMedium,
                        fontFamily = LoraFontFamily,
                        color = DarkGreen,
                        modifier = Modifier.weight(1f)
                    )

                    if (!isEditing) {
                        TextButton(onClick = { isEditing = true }) {
                            Icon(
                                painter = painterResource(R.drawable.ic_edit),
                                contentDescription = null,
                                tint = DarkGreen,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.size(4.dp))
                            Text(
                                text = "Düzenle",
                                color = DarkGreen,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        IconButton(onClick = { showDeleteDialog = true }) {
                            Icon(
                                painter = painterResource(R.drawable.ic_delete),
                                contentDescription = "Notu sil",
                                tint = DeleteRed,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }

                Spacer(Modifier.height(12.dp))

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    shape = RoundedCornerShape(24.dp),
                    color = CardColor.copy(alpha = 0.94f),
                    border = BorderStroke(0.5.dp, SageBorder)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        if (!isEditing) {
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = note.type.color
                            ) {
                                Text(
                                    text = note.type.label,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = DarkGreen,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }

                            Text(
                                text = note.title,
                                style = MaterialTheme.typography.headlineSmall,
                                fontFamily = LoraFontFamily,
                                fontWeight = FontWeight.Bold
                            )

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    painter = painterResource(R.drawable.ic_flower),
                                    contentDescription = null,
                                    tint = DarkGreen,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    text = "${note.plantName} · ${note.date}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color(0xFF5A5A55)
                                )
                            }

                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = CreamBg.copy(alpha = 0.85f),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = note.content.ifBlank { "Not içeriği girilmemiş." },
                                    style = MaterialTheme.typography.bodyLarge,
                                    modifier = Modifier.padding(16.dp)
                                )
                            }
                        } else {
                            OutlinedTextField(
                                value = draftTitle,
                                onValueChange = { draftTitle = it },
                                label = { Text("Not Başlığı", style = MaterialTheme.typography.bodyMedium) },
                                singleLine = true,
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier.fillMaxWidth()
                            )

                            OutlinedTextField(
                                value = draftPlantName,
                                onValueChange = { draftPlantName = it },
                                label = { Text("İlgili Bitki", style = MaterialTheme.typography.bodyMedium) },
                                singleLine = true,
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier.fillMaxWidth()
                            )

                            EditCategorySelector(
                                selected = draftType,
                                onSelect = { draftType = it },
                                modifier = Modifier.fillMaxWidth()
                            )

                            EditDateField(
                                dateText = draftDate,
                                onClick = { showDatePicker = true },
                                modifier = Modifier.fillMaxWidth()
                            )

                            OutlinedTextField(
                                value = draftContent,
                                onValueChange = { draftContent = it },
                                label = { Text("Not", style = MaterialTheme.typography.bodyMedium) },
                                minLines = 5,
                                maxLines = 10,
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier.fillMaxWidth()
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                OutlinedButton(
                                    onClick = { isEditing = false },
                                    shape = RoundedCornerShape(50),
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                ) {
                                    Text("İptal", color = DarkGreen)
                                }

                                Button(
                                    onClick = {
                                        val updatedNote = note.copy(
                                            title = draftTitle.trim().ifEmpty { "Başlıksız Not" },
                                            plantName = draftPlantName.trim().ifEmpty { "Genel Bitki" },
                                            content = draftContent.trim(),
                                            type = draftType,
                                            date = draftDate
                                        )
                                        onUpdateNote(updatedNote)
                                        isEditing = false
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = DarkGreen),
                                    shape = RoundedCornerShape(50),
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                ) {
                                    Text("Kaydet", color = Color.White)
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            containerColor = CardColor,
            title = {
                Text(
                    text = "Notu Sil",
                    fontFamily = LoraFontFamily,
                    fontWeight = FontWeight.Bold,
                    color = DarkGreen
                )
            },
            text = {
                Text(
                    text = "\"${note.title}\" notunu kalıcı olarak silmek istiyor musun?",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF4A4A46)
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showDeleteDialog = false
                        onDeleteNote(note.id)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = DeleteRed),
                    shape = RoundedCornerShape(50)
                ) {
                    Text("Sil", color = Color.White)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) {
                    Text("İptal", color = DarkGreen)
                }
            }
        )
    }

    if (showDatePicker) {
        val datePickerState = rememberDatePickerState(
            initialSelectedDateMillis = draftDateMillis
        )

        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        val picked = datePickerState.selectedDateMillis
                        if (picked != null) {
                            draftDateMillis = picked
                            draftDate = formatDetailDateMillis(picked)
                        }
                        showDatePicker = false
                    }
                ) {
                    Text("Tamam", color = DarkGreen)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("İptal", color = DarkGreen)
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun EditCategorySelector(
    selected: NoteType,
    onSelect: (NoteType) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(start = 4.dp)
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_flower),
                contentDescription = null,
                tint = DarkGreen,
                modifier = Modifier.size(18.dp)
            )
            Text(
                text = "Kategori",
                fontSize = 14.sp,
                fontFamily = LoraFontFamily,
                color = Color(0xFF5A5A55)
            )
        }

        Spacer(Modifier.height(8.dp))

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            NoteType.entries.forEach { type ->
                val isSelected = type == selected
                Surface(
                    shape = CircleShape,
                    color = if (isSelected) Color(0xFFE1EAD8) else Color(0xFFFAF6EE),
                    border = BorderStroke(1.dp, if (isSelected) DarkGreen else Color(0xFFE3DDD0)),
                    modifier = Modifier
                        .clip(CircleShape)
                        .clickable { onSelect(type) }
                ) {
                    Text(
                        text = type.label,
                        fontSize = 14.sp,
                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                        color = Color(0xFF3E3E3A),
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun EditDateField(
    dateText: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(start = 4.dp)
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_calendar),
                contentDescription = null,
                tint = DarkGreen,
                modifier = Modifier.size(18.dp)
            )
            Text(
                text = "Tarih",
                fontSize = 14.sp,
                fontFamily = LoraFontFamily,
                color = Color(0xFF5A5A55)
            )
        }

        Spacer(Modifier.height(8.dp))

        Surface(
            shape = CircleShape,
            color = Color(0xFFFAF6EE),
            border = BorderStroke(1.dp, Color(0xFFE3DDD0)),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .clip(CircleShape)
                .clickable(onClick = onClick)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp)
            ) {
                Text(
                    text = dateText,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF4A4A46),
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 12.dp)
                )
                Icon(
                    painter = painterResource(R.drawable.ic_chevron_down),
                    contentDescription = "Tarih seç",
                    tint = Color(0xFF4A4A46),
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

private fun formatDetailDateMillis(millis: Long): String {
    val formatter = SimpleDateFormat("dd.MM.yyyy", Locale("tr", "TR")).apply {
        timeZone = TimeZone.getTimeZone("UTC")
    }
    return formatter.format(Date(millis))
}