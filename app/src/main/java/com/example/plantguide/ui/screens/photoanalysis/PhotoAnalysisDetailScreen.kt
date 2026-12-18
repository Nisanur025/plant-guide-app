package com.example.plantguide.ui.screens.photoanalysis

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.layout.layout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.plantguide.R
import com.example.plantguide.ui.components.BotanicalDecoration
import com.example.plantguide.ui.components.CustomTopBar
import com.example.plantguide.ui.components.DottedWave
import com.example.plantguide.ui.components.WaveDecoration
import com.example.plantguide.ui.screens.photoanalysis.components.AssistantNoteSection
import com.example.plantguide.ui.screens.photoanalysis.components.PhotoSection
import com.example.plantguide.ui.screens.photoanalysis.components.PreviousShoots
import com.example.plantguide.ui.screens.photoanalysis.components.RecommendedSteps
import com.example.plantguide.ui.theme.CreamBg
import com.example.plantguide.ui.theme.appTypography

@Composable
fun PhotoAnalysisDetailScreen(onBack: () -> Unit = {}) {
    var selectedIndex by rememberSaveable { mutableIntStateOf(0) }

    val subtitleText = when (selectedIndex) {
        0 -> "Gül | 09 Ara, 09:42"
        1 -> "Gül | 28 Kas, 11:15"
        else -> "Gül | 15 Kas, 16:20"
    }

    val accuracyText = when (selectedIndex) {
        0 -> "%94"
        1 -> "%89"
        else -> "%84"
    }

    val assistantNoteText = when (selectedIndex) {
        0 -> "Gülün üst sürgünleri güçlü ışık alıyor ve tomurcuklar dengeli açılıyor. Mevcut sulama ve konum düzenini koruyun."
        1 -> "Yaprak dokusu dengeli görünüyor; sabah güneşinden düzenli yararlanmak sürgün gelişimini destekliyor."
        else -> "Önceki döneme göre yaprak canlılığı belirgin şekilde toparlandı; toprak nemini kontrol ederek ilerleyin."
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamBg)
    ) {
        // Sabit Top Bar + sağ üst köşe dekorasyonu
        Box(modifier = Modifier.fillMaxWidth()) {
            BotanicalDecoration(
                imageRes = R.drawable.leaf_1,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = 18.dp, y = (-6).dp)
                    .height(58.dp)
                    .rotate(145f),
                opacity = 0.8f
            )
            CustomTopBar(
                title = "Fotoğraf Analizi",
                subtitle = subtitleText,
                leftPainter = painterResource(R.drawable.ic_chevron_left),
                onLeftIconClick = onBack,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp)
            )
        }

        // Kaydırılabilir içerik alanı
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Fotoğraf + altından geçen noktalı dalga
            Box(modifier = Modifier.fillMaxWidth()) {
                DottedWave(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .offset(y = 26.dp)
                        .fillMaxWidth()
                        .height(48.dp)
                        .rotate(-6f)
                )
                PhotoSection(modifier = Modifier.fillMaxWidth())
            }

            // Asistan kartı + Dekorasyon
            Box(modifier = Modifier.fillMaxWidth()) {
                BotanicalDecoration(
                    imageRes = R.drawable.leaf_1,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .offset(x = 16.dp, y = (-30).dp)
                        .height(48.dp)
                        .rotate(10f),
                    opacity = 0.6f
                )
                AssistantNoteSection(
                    modifier = Modifier.fillMaxWidth(),
                    accuracy = accuracyText,
                    assistantNote = assistantNoteText
                )
            }

            // Önerilen adımlar + Dekorasyon
            Box(modifier = Modifier.fillMaxWidth()) {
                BotanicalDecoration(
                    imageRes = R.drawable.leaf_1,
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .offset(x = (-30).dp, y = 14.dp)
                        .height(60.dp)
                        .rotate(15f),
                    opacity = 0.6f
                )
                RecommendedSteps(modifier = Modifier.fillMaxWidth())
            }

            // Önceki Çekimler + Dekorasyon
            Box(modifier = Modifier.fillMaxWidth()) {
                WaveDecoration(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .offset(y = 18.dp)
                        // İçeriğin 24.dp yan boşluğunu aşıp ekran kenarlarına uzanır
                        .layout { measurable, constraints ->
                            val side = 24.dp.roundToPx()
                            val width = constraints.maxWidth + side * 2
                            val placeable = measurable.measure(
                                constraints.copy(minWidth = width, maxWidth = width)
                            )
                            layout(constraints.maxWidth, placeable.height) {
                                placeable.place(-side, 0)
                            }
                        }
                        .height(54.dp)
                )
                PreviousShoots(
                    selectedIndex = selectedIndex,
                    onSelectIndex = { selectedIndex = it },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PhotoAnalysisDetailPreview() {
    MaterialTheme(typography = appTypography) {
        PhotoAnalysisDetailScreen()
    }
}