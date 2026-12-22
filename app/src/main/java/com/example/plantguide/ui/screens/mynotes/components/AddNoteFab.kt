package com.example.plantguide.ui.screens.mynotes.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberBottomSheetState
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusEvent
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.plantguide.R
import com.example.plantguide.data.NoteType
import com.example.plantguide.data.PlantNote
import com.example.plantguide.ui.theme.CardColor
import com.example.plantguide.ui.theme.DarkGreen
import com.example.plantguide.ui.theme.LoraFontFamily
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun AddNoteFab(
    onSaveNote: (PlantNote) -> Unit,
    nextNoteId: Int,
    onFabClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val sheetState = rememberBottomSheetState(
        initialValue = SheetValue.Hidden,
        enabledValues = setOf(
            SheetValue.Hidden,
            SheetValue.Expanded
        )
    )

    var showBottomSheet by rememberSaveable { mutableStateOf(false) }
    var showDatePicker by rememberSaveable { mutableStateOf(false) }

    var title by rememberSaveable { mutableStateOf("") }
    var noteText by rememberSaveable { mutableStateOf("") }
    var relatedPlant by rememberSaveable { mutableStateOf("") }
    var selectedType by rememberSaveable { mutableStateOf(NoteType.WATERING) }
    var selectedDateMillis by rememberSaveable { mutableStateOf<Long?>(null) }

    val formattedDate = remember(selectedDateMillis) {
        selectedDateMillis?.let { formatDateMillis(it) } ?: "Tarih seç"
    }

    val titleRequester = remember { BringIntoViewRequester() }
    val noteRequester = remember { BringIntoViewRequester() }
    val plantRequester = remember { BringIntoViewRequester() }
    val scope = rememberCoroutineScope()

    val focusFieldModifier: (BringIntoViewRequester) -> Modifier = { requester ->
        Modifier
            .fillMaxWidth()
            .bringIntoViewRequester(requester)
            .onFocusEvent { state ->
                if (state.isFocused) {
                    scope.launch {
                        sheetState.expand()
                        requester.bringIntoView()
                    }
                }
            }
    }

    Box(modifier = modifier) {
        FloatingActionButton(
            onClick = {
                showBottomSheet = true
                onFabClick()
            },
            containerColor = DarkGreen,
            shape = CircleShape,
            modifier = Modifier.size(48.dp)
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_edit_note),
                tint = Color.White,
                contentDescription = "Not ekle"
            )
        }
    }

    if (showBottomSheet) {
        ModalBottomSheet(
            onDismissRequest = { showBottomSheet = false },
            sheetState = sheetState,
            containerColor = CardColor,
            contentWindowInsets = { BottomSheetDefaults.modalWindowInsets }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_flower),
                        contentDescription = null,
                        tint = DarkGreen,
                        modifier = Modifier
                            .padding(end = 10.dp)
                            .size(32.dp)
                    )
                    Column(verticalArrangement = Arrangement.Center) {
                        Text(
                            text = "Yeni Not Ekle",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = "Bitkileriniz için önemli notlarınızı yazın.",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }

                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Not Başlığı", style = MaterialTheme.typography.bodyMedium) },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    modifier = focusFieldModifier(titleRequester)
                )

                OutlinedTextField(
                    value = noteText,
                    onValueChange = { noteText = it },
                    label = { Text("Not", style = MaterialTheme.typography.bodyMedium) },
                    minLines = 3,
                    maxLines = 6,
                    shape = RoundedCornerShape(16.dp),
                    modifier = focusFieldModifier(noteRequester)
                )

                OutlinedTextField(
                    value = relatedPlant,
                    onValueChange = { relatedPlant = it },
                    label = { Text("İlgili Bitki", style = MaterialTheme.typography.bodyMedium) },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    modifier = focusFieldModifier(plantRequester)
                )

                CategorySelector(
                    selected = selectedType,
                    onSelect = { selectedType = it },
                    modifier = Modifier.fillMaxWidth()
                )

                OptionalDateField(
                    dateText = formattedDate,
                    onClick = { showDatePicker = true },
                    modifier = Modifier.fillMaxWidth()
                )

                Button(
                    onClick = {
                        val cleanTitle = title.trim().ifEmpty { "Başlıksız Not" }
                        val cleanContent = noteText.trim()
                        val cleanPlant = relatedPlant.trim().ifEmpty { "Genel Bitki" }
                        val dateLabel = selectedDateMillis?.let { formatDateMillis(it) } ?: "Bugün"

                        val newNote = PlantNote(
                            id = nextNoteId,
                            title = cleanTitle,
                            content = cleanContent,
                            plantName = cleanPlant,
                            date = dateLabel,
                            type = selectedType
                        )

                        onSaveNote(newNote)

                        title = ""
                        noteText = ""
                        relatedPlant = ""
                        selectedType = NoteType.WATERING
                        selectedDateMillis = null
                        showBottomSheet = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = DarkGreen),
                    shape = RoundedCornerShape(50),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                ) {
                    Text(text = "Kaydet", color = Color.White)
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }

    if (showDatePicker) {
        val datePickerState = rememberDatePickerState(
            initialSelectedDateMillis = selectedDateMillis
        )

        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        selectedDateMillis = datePickerState.selectedDateMillis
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
private fun CategorySelector(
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

        Spacer(modifier = Modifier.height(8.dp))

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            NoteType.entries.forEach { type ->
                val isSelected = type == selected
                val containerColor = if (isSelected) Color(0xFFE1EAD8) else Color(0xFFFAF6EE)
                val borderColor = if (isSelected) DarkGreen else Color(0xFFE3DDD0)

                Surface(
                    shape = CircleShape,
                    color = containerColor,
                    border = BorderStroke(1.dp, borderColor),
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
private fun OptionalDateField(
    dateText: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    label: String = "Tarih (İsteğe Bağlı)"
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
                text = label,
                fontSize = 14.sp,
                fontFamily = LoraFontFamily,
                color = Color(0xFF5A5A55)
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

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

private fun formatDateMillis(millis: Long): String {
    val formatter = SimpleDateFormat("dd.MM.yyyy", Locale("tr", "TR")).apply {
        timeZone = TimeZone.getTimeZone("UTC")
    }
    return formatter.format(Date(millis))
}