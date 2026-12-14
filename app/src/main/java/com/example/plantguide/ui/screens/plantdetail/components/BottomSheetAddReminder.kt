package com.example.plantguide.ui.screens.plantdetail.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimeInput
import androidx.compose.material3.rememberBottomSheetState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.plantguide.R
import com.example.plantguide.ui.theme.BodyText
import com.example.plantguide.ui.theme.CardColor
import com.example.plantguide.ui.theme.DarkGreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BottomSheetAddReminder(
    plantName: String,
    location: String,
    onDismiss: () -> Unit
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberBottomSheetState(
            initialValue = SheetValue.Hidden,
            enabledValues = setOf(SheetValue.Hidden, SheetValue.Expanded)
        ),
        containerColor = CardColor
    ) {
        ReminderContent(plantName, location, onDismiss)
    }
}

@Composable
private fun ReminderContent(
    plantName: String,
    location: String,
    onDismiss: () -> Unit
) {
    var selected by rememberSaveable { mutableStateOf("Sulama") }
    val options = listOf(
        R.drawable.ic_drop to "Sulama",
        R.drawable.ic_camera to "Fotoğraf Analizi",
        R.drawable.ic_scissors to "Budama",
        R.drawable.ic_fertilizer to "Organik Besin"
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(start = 20.dp, end = 20.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Başlık
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                painterResource(R.drawable.ic_alarm),
                contentDescription = null,
                tint = DarkGreen,
                modifier = Modifier
                    .background(DarkGreen.copy(alpha = 0.15f), CircleShape)
                    .padding(10.dp)
                    .size(24.dp)
            )
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 12.dp)
            ) {
                Text(
                    "Bakım Hatırlatıcısı",
                    color = BodyText,
                    style = MaterialTheme.typography.titleLarge
                )
                Text(
                    "$plantName · $location",
                    color = BodyText,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }

        Text("Ne hatırlatalım?", color = BodyText, style = MaterialTheme.typography.titleSmall)

        options.chunked(2).forEach { rowItems ->
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                rowItems.forEach { (icon, title) ->
                    CardReminder(
                        icon,
                        title,
                        selected == title,
                        { selected = title },
                        Modifier.weight(1f)
                    )
                }
            }
        }

        CardReminder(
            R.drawable.ic_calendar_leaf,
            "Özel Hatırlatıcı",
            selected == "Özel",
            { selected = "Özel" },
            Modifier.fillMaxWidth()
        )

        ReminderDetails(
            onCancel = onDismiss,
            onSave = { _, _, _ -> onDismiss() } // kayıt işlemi sonra eklenecek
        )
    }
}

@Composable
fun CardReminder(
    icon: Int,
    title: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        selected = selected,
        onClick = onClick,
        modifier = modifier.height(52.dp),
        shape = CircleShape,
        color = if (selected) DarkGreen.copy(alpha = 0.18f) else Color.White,
        contentColor = BodyText,
        border = BorderStroke(1.dp, DarkGreen.copy(alpha = 0.15f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(painterResource(icon), contentDescription = null, modifier = Modifier.size(20.dp))
            Spacer(Modifier.width(8.dp))
            Text(title, style = MaterialTheme.typography.labelLarge, maxLines = 2)
        }
    }
}

@Composable
fun ReminderDetails(
    onCancel: () -> Unit,
    onSave: (frequency: String, time: String, note: String) -> Unit
) {
    var frequency by rememberSaveable { mutableStateOf("3 günde bir") }
    var customDays by rememberSaveable { mutableIntStateOf(5) }
    var time by rememberSaveable { mutableStateOf("09:00") }
    var note by rememberSaveable { mutableStateOf("") }
    var showTimePicker by rememberSaveable { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Tekrar Sıklığı", color = BodyText, style = MaterialTheme.typography.titleSmall)

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            listOf("3 günde bir", "Haftada 1", "15 günde 1", "Tek sefer", "Özel").forEach {
                ChoicePill(
                    text = it,
                    selected = frequency == it,
                    onClick = { frequency = it },
                    leadingIcon = if (it == "Özel") R.drawable.ic_tune else null
                )
            }
        }

        // "Özel" seçilince gün sayısı
        if (frequency == "Özel") {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                StepButton(R.drawable.ic_minus, "Azalt", enabled = customDays > 1) { customDays-- }
                Text(
                    "$customDays günde bir",
                    color = BodyText,
                    style = MaterialTheme.typography.titleSmall
                )
                StepButton(R.drawable.ic_plus, "Artır", enabled = customDays < 365) { customDays++ }
            }
        }

        // Saat ve not kartı
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = Color.White,
            border = BorderStroke(1.dp, DarkGreen.copy(alpha = 0.12f))
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "Bildirim Saati",
                        color = BodyText,
                        style = MaterialTheme.typography.titleSmall
                    )
                    ChoicePill(
                        text = "Özel: $time",
                        selected = time !in listOf("09:00", "13:00", "19:00"),
                        onClick = { showTimePicker = true },
                        trailingIcon = R.drawable.ic_alarm
                    )
                }

                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf("09:00", "13:00", "19:00").forEach {
                        ChoicePill(
                            text = it,
                            selected = time == it,
                            onClick = { time = it },
                            fontFamily = FontFamily.Monospace
                        )
                    }
                }

                HorizontalDivider(color = DarkGreen.copy(alpha = 0.12f))

                Text("Kısa Not", color = BodyText, style = MaterialTheme.typography.labelLarge)
                OutlinedTextField(
                    value = note,
                    onValueChange = { note = it },
                    placeholder = { Text("Toprak üstü kuruyunca kökten sula") },
                    textStyle = MaterialTheme.typography.bodyMedium,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        // Butonlar
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            FilledTonalButton(
                onClick = onCancel,
                modifier = Modifier.height(50.dp),
                colors = ButtonDefaults.filledTonalButtonColors(
                    containerColor = DarkGreen.copy(alpha = 0.1f),
                    contentColor = BodyText
                )
            ) {
                Text("Vazgeç")
            }
            Button(
                onClick = {
                    val result = if (frequency == "Özel") "$customDays günde bir" else frequency
                    onSave(result, time, note)
                },
                modifier = Modifier
                    .weight(1f)
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = DarkGreen,
                    contentColor = Color.White
                )
            ) {
                Icon(
                    painterResource(R.drawable.ic_check),
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(Modifier.width(8.dp))
                Text("Hatırlatıcıyı Kaydet")
            }
        }
    }

    if (showTimePicker) {
        val pickerState = rememberTimePickerState(
            initialHour = time.substringBefore(":").toInt(),
            initialMinute = time.substringAfter(":").toInt(),
            is24Hour = true
        )
        AlertDialog(
            onDismissRequest = { showTimePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    time = "%02d:%02d".format(pickerState.hour, pickerState.minute)
                    showTimePicker = false
                }) { Text("Tamam") }
            },
            dismissButton = {
                TextButton(onClick = { showTimePicker = false }) { Text("Vazgeç") }
            },
            text = { TimeInput(state = pickerState) }
        )
    }
}

@Composable
private fun StepButton(
    icon: Int,
    description: String,
    enabled: Boolean,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        enabled = enabled,
        shape = CircleShape,
        color = Color.White,
        contentColor = if (enabled) DarkGreen else DarkGreen.copy(alpha = 0.3f),
        border = BorderStroke(1.dp, DarkGreen.copy(alpha = 0.15f))
    ) {
        Icon(
            painterResource(icon),
            contentDescription = description,
            modifier = Modifier
                .padding(8.dp)
                .size(18.dp)
        )
    }
}

@Composable
private fun ChoicePill(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    fontFamily: FontFamily? = null,
    leadingIcon: Int? = null,
    trailingIcon: Int? = null
) {
    Surface(
        selected = selected,
        onClick = onClick,
        shape = CircleShape,
        color = if (selected) DarkGreen.copy(alpha = 0.18f) else Color.White,
        contentColor = BodyText,
        border = BorderStroke(1.dp, DarkGreen.copy(alpha = 0.15f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            leadingIcon?.let {
                Icon(
                    painterResource(it),
                    contentDescription = null,
                    modifier = Modifier.size(14.dp)
                )
            }
            Text(text, style = MaterialTheme.typography.labelMedium, fontFamily = fontFamily)
            trailingIcon?.let {
                Icon(
                    painterResource(it),
                    contentDescription = null,
                    modifier = Modifier.size(14.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ReminderContentPreview() {
    Surface(color = CardColor) { ReminderContent("Gül", "Güney Balkon", onDismiss = {}) }
}