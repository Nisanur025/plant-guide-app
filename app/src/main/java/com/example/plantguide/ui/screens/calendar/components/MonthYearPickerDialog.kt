package com.example.plantguide.ui.screens.calendar.components

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.plantguide.R
import com.example.plantguide.ui.theme.CreamBg
import com.example.plantguide.ui.theme.LoraFontFamily
import com.example.plantguide.ui.theme.PoppinsFamily
import java.time.Month
import java.time.YearMonth
import java.time.format.TextStyle as JavaTextStyle
import java.util.Locale

/**
 * Ay / yıl seçici.
 *
 * @param initial  Açıldığında seçili görünen ay
 * @param current  "Bu ay" işareti için bugünün ayı (çerçeveyle gösterilir)
 * @param onConfirm "Tamam"a basılınca seçilen ay döner
 */
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun MonthYearPickerDialog(
    initial: YearMonth,
    current: YearMonth,
    onDismiss: () -> Unit,
    onConfirm: (YearMonth) -> Unit,
    minYear: Int = 2020,
    maxYear: Int = 2035,
    accent: Color = MaterialTheme.colorScheme.primary,
    onAccent: Color = MaterialTheme.colorScheme.onPrimary
) {
    var year by remember { mutableIntStateOf(initial.year) }
    var monthValue by remember { mutableIntStateOf(initial.monthValue) }
    val trLocale = remember { Locale("tr", "TR") }
    val cellShape = RoundedCornerShape(12.dp)

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = CreamBg,
            shadowElevation = 8.dp
        ) {
            Column(modifier = Modifier.padding(20.dp)) {

                // YIL SATIRI
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    IconButton(
                        onClick = { year-- },
                        enabled = year > minYear
                    ) {
                        Icon(
                            painterResource(R.drawable.ic_chevron_left),
                            contentDescription = "Önceki yıl"
                        )
                    }

                    Text(
                        text = year.toString(),
                        fontFamily = LoraFontFamily,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 20.sp
                    )

                    IconButton(
                        onClick = { year++ },
                        enabled = year < maxYear
                    ) {
                        Icon(
                            painterResource(R.drawable.ic_chevron_right),
                            contentDescription = "Sonraki yıl"
                        )
                    }
                }

                Spacer(Modifier.height(12.dp))

                // AY IZGARASI (3 x 4)
                (1..12).chunked(3).forEach { row ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        row.forEach { m ->
                            val isSelected = m == monthValue
                            val isCurrent =
                                year == current.year && m == current.monthValue

                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(44.dp)
                                    .clip(cellShape)
                                    .background(
                                        if (isSelected) accent else Color.Transparent
                                    )
                                    .then(
                                        if (isCurrent && !isSelected)
                                            Modifier.border(1.dp, accent, cellShape)
                                        else Modifier
                                    )
                                    .clickable { monthValue = m },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = Month.of(m)
                                        .getDisplayName(JavaTextStyle.FULL, trLocale),
                                    color = if (isSelected) onAccent
                                    else MaterialTheme.colorScheme.onSurface,
                                    fontWeight = if (isSelected) FontWeight.SemiBold
                                    else FontWeight.Normal,
                                    fontFamily = PoppinsFamily,
                                    fontSize = 14.sp,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }

                Spacer(Modifier.height(8.dp))

                // BUTONLAR
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(onClick = onDismiss) {
                        Text("İptal", fontFamily = PoppinsFamily, fontWeight = FontWeight.Medium)
                    }
                    TextButton(
                        onClick = { onConfirm(YearMonth.of(year, monthValue)) }
                    ) {
                        Text("Tamam", fontFamily = PoppinsFamily, fontWeight = FontWeight.Medium)
                    }
                }
            }
        }
    }
}