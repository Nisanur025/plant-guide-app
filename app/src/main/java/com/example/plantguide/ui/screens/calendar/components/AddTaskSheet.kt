package com.example.plantguide.ui.screens.calendar.components

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.plantguide.R
import com.example.plantguide.ui.theme.CreamBg
import com.example.plantguide.ui.theme.LoraFontFamily
import com.example.plantguide.ui.theme.PoppinsFamily
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter
import java.util.Locale

/**
 * Yeni görev ekleme penceresi (alt sayfa).
 *
 *   types      = TaskType.entries
 *   typeLabel  = { it.label }   // ekranda görünecek ad
 */
@OptIn(ExperimentalMaterial3Api::class)
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun <T> AddTaskSheet(
    initialDate: LocalDate,
    types: List<T>,
    typeLabel: (T) -> String,
    onDismiss: () -> Unit,
    onSave: (title: String, date: LocalDate, type: T) -> Unit,
    accent: Color = MaterialTheme.colorScheme.primary,   // kendi yeşilini ver
    onAccent: Color = MaterialTheme.colorScheme.onPrimary
) {
    val trLocale = remember { Locale("tr", "TR") }
    val dateFormatter = remember {
        DateTimeFormatter.ofPattern("d MMMM yyyy, EEEE", trLocale)
    }

    var title by remember { mutableStateOf("") }
    var date by remember { mutableStateOf(initialDate) }
    var selectedType by remember { mutableStateOf(types.first()) }
    var showDatePicker by remember { mutableStateOf(false) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        containerColor = CreamBg
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .imePadding()
                .padding(horizontal = 20.dp)
                .padding(bottom = 16.dp)
        ) {

            Text(
                text = "Yeni görev",
                fontFamily = LoraFontFamily,
                fontWeight = FontWeight.SemiBold,
                fontSize = 22.sp
            )

            Spacer(Modifier.height(16.dp))

            // GÖREV ADI
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Görev adı", fontFamily = PoppinsFamily) },
                textStyle = LocalTextStyle.current.copy(fontFamily = PoppinsFamily),
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(12.dp))

            // TARİH
            OutlinedButton(
                onClick = { showDatePicker = true },
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
            ) {
                Icon(painterResource(R.drawable.ic_planting_calendar), contentDescription = null)
                Spacer(Modifier.width(10.dp))
                Text(
                    text = date.format(dateFormatter),
                    fontFamily = PoppinsFamily,
                    fontSize = 14.sp,
                    modifier = Modifier.weight(1f),
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            Spacer(Modifier.height(16.dp))

            // TÜR
            Text(
                text = "Görev türü",
                fontFamily = PoppinsFamily,
                fontWeight = FontWeight.Medium,
                fontSize = 14.sp
            )

            Spacer(Modifier.height(8.dp))

            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                types.forEach { type ->
                    FilterChip(
                        selected = type == selectedType,
                        onClick = { selectedType = type },
                        label = { Text(typeLabel(type), fontFamily = PoppinsFamily, fontSize = 13.sp) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = accent,
                            selectedLabelColor = onAccent
                        )
                    )
                }
            }

            Spacer(Modifier.height(20.dp))

            // KAYDET
            Button(
                onClick = { onSave(title.trim(), date, selectedType) },
                enabled = title.isNotBlank(),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = accent,
                    contentColor = onAccent
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Text("Görevi ekle", fontFamily = PoppinsFamily, fontWeight = FontWeight.Medium, fontSize = 14.sp)
            }
        }
    }

    // TARİH SEÇİCİ
    if (showDatePicker) {
        val pickerState = rememberDatePickerState(
            initialSelectedDateMillis = date
                .atStartOfDay(ZoneOffset.UTC)
                .toInstant()
                .toEpochMilli()
        )

        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        pickerState.selectedDateMillis?.let { millis ->
                            date = Instant.ofEpochMilli(millis)
                                .atZone(ZoneOffset.UTC)
                                .toLocalDate()
                        }
                        showDatePicker = false
                    }
                ) { Text("Tamam", fontFamily = PoppinsFamily, fontWeight = FontWeight.Medium) }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) { Text("İptal", fontFamily = PoppinsFamily, fontWeight = FontWeight.Medium) }
            }
        ) {
            DatePicker(state = pickerState)
        }
    }
}