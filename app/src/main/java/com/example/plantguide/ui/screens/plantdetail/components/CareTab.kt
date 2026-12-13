package com.example.plantguide.ui.screens.plantdetail.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.plantguide.R
import com.example.plantguide.ui.screens.plantdetail.data.CareUiState
import com.example.plantguide.ui.screens.plantdetail.data.CareViewModel
import com.example.plantguide.ui.screens.plantdetail.data.CareViewModelFactory
import com.example.plantguide.ui.screens.plantdetail.data.CareLog
import com.example.plantguide.ui.screens.plantdetail.data.CareRepositoryProvider
import com.example.plantguide.ui.screens.plantdetail.data.CareStatus
import com.example.plantguide.ui.screens.plantdetail.data.CareType
import com.example.plantguide.ui.screens.plantdetail.data.fakeCareLogs
import com.example.plantguide.ui.screens.plantdetail.data.fakeVitality
import com.example.plantguide.ui.theme.CardColor
import com.example.plantguide.ui.theme.DarkGreen
import com.example.plantguide.ui.theme.LoraFontFamily
import com.example.plantguide.ui.theme.MutedText
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.compose.foundation.layout.offset
import androidx.compose.ui.draw.rotate
import com.example.plantguide.ui.components.BotanicalDecoration
import com.example.plantguide.ui.components.DottedWave

private val SidePadding = 20.dp
private fun CareType.accent(): Accent = accentForIcon(iconRes())

@Composable
fun CareTab(plantId: String, modifier: Modifier = Modifier) {
    val vm: CareViewModel = viewModel(
        key = "care_$plantId",
        factory = CareViewModelFactory(plantId, CareRepositoryProvider.instance)
    )
    val state by vm.uiState.collectAsStateWithLifecycle()
    CareTabContent(state, modifier)
}

// İÇERİK
@Composable
fun CareTabContent(state: CareUiState, modifier: Modifier = Modifier) {
    Box(modifier = modifier.fillMaxWidth()) {

        //  ARKA PLAN SÜSLERİ
        DottedWave(
            Modifier
                .align(Alignment.TopCenter)
                .offset(y = 230.dp)
                .fillMaxWidth()
                .height(48.dp)
                .rotate(-9f)          // Rehber sekmesindeki ile aynı eğim
        )

        if (state.logs.size >= 3) {
            DottedWave(
                Modifier
                    .align(Alignment.TopCenter)
                    .offset(y = 520.dp)
                    .fillMaxWidth()
                    .height(48.dp)
                    .rotate(9f)
            )
        }
        BotanicalDecoration(
            imageRes = R.drawable.leaf_1,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .offset(x = 22.dp, y = (-8).dp)
                .height(60.dp)
                .rotate(-25f),
            opacity = 0.5f
        )
        BotanicalDecoration(
            imageRes = R.drawable.leaf_1,
            modifier = Modifier
                .align(Alignment.BottomStart)
                .offset(x = (-20).dp, y = 16.dp)
                .height(64.dp)
                .rotate(160f),
            opacity = 0.5f
        )

        // İÇERİK
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            SectionCard(
                icon = R.drawable.ic_sprout,
                title = "Canlılık & Bakım Ritmi",
                actionText = "%${state.vitalityPercent} · ${vitalityWord(state.vitalityPercent)}"
            ) {
                Spacer(Modifier.height(4.dp))
                Text(
                    vitalityMessage(state.vitalityPercent),
                    fontSize = 12.sp,
                    color = MutedText
                )
                Spacer(Modifier.height(12.dp))

                if (state.vitalityPoints.size >= 2) {
                    VitalityChart(
                        points = state.vitalityPoints,
                        labels = xLabels(state.vitalityDates),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(140.dp)
                    )
                } else {
                    Text(
                        "Grafik için henüz yeterli veri yok.",
                        fontSize = 12.sp,
                        color = MutedText
                    )
                }
            }

            Row(
                modifier = Modifier.padding(horizontal = SidePadding),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatCard(CareType.ANALYSIS.iconRes(), "Analiz", state.analysisCount, CareType.ANALYSIS.accent(), Modifier.weight(1f))
                StatCard(CareType.WATERING.iconRes(), "Sulama", state.wateringCount, CareType.WATERING.accent(), Modifier.weight(1f))
                StatCard(CareType.FERTILIZER.iconRes(), "Bakım", state.careCount, CareType.FERTILIZER.accent(), Modifier.weight(1f))
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = SidePadding, vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Bakım Kayıtları",
                    fontFamily = LoraFontFamily,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 18.sp
                )
                Text("Son 30 gün", fontSize = 12.sp, color = MutedText)
            }

            // DB'de kaç satır varsa o kadar kart
            if (state.logs.isEmpty()) {
                Text(
                    "Henüz kayıt yok.",
                    fontSize = 13.sp,
                    color = MutedText,
                    modifier = Modifier.padding(horizontal = SidePadding)
                )
            } else {
                state.logs.forEach { log ->
                    key(log.id) { CareLogItem(log, Modifier.padding(horizontal = SidePadding)) }
                }
            }
        }
    }

}

@DrawableRes
private fun CareType.iconRes(): Int = when (this) {
    CareType.ANALYSIS -> R.drawable.ic_analysis
    CareType.WATERING -> R.drawable.ic_drop
    CareType.PRUNING -> R.drawable.ic_wind
    CareType.FERTILIZER -> R.drawable.ic_sprout
}

private fun CareStatus.label(): String = when (this) {
    CareStatus.HEALTHY -> "Sağlıklı"
    CareStatus.DONE -> "Tamam"
    CareStatus.APPLIED -> "Uygulandı"
}

private fun formatDay(millis: Long): String =
    SimpleDateFormat("d MMM", Locale.forLanguageTag("tr-TR")).format(Date(millis))

private fun vitalityMessage(p: Int) = when {
    p >= 80 -> "Bitkinin genel durumu oldukça iyi görünüyor."
    p >= 50 -> "Bitkinin durumu orta seviyede, bakımına dikkat et."
    else -> "Bitkinin acil ilgiye ihtiyacı var."
}

private fun vitalityWord(p: Int) = when {
    p >= 80 -> "İyi"
    p >= 50 -> "Orta"
    else -> "Zayıf"
}

/** Grafikte işaretlenecek 5 nokta: ilk, son ve aralarda eşit aralıklı 3 nokta */
private fun markerIndices(n: Int): List<Int> {
    if (n < 2) return emptyList()
    val count = minOf(5, n)
    return List(count) { i -> i * (n - 1) / (count - 1) }
}

private fun xLabels(dates: List<Long>): List<String> {
    val idx = markerIndices(dates.size)
    val fmt = SimpleDateFormat("dd", Locale.forLanguageTag("tr-TR"))
    return idx.mapIndexed { k, i ->
        if (k == idx.lastIndex) "Bugün" else fmt.format(Date(dates[i]))
    }
}

@Composable
private fun CareCard(
    modifier: Modifier = Modifier,
    padding: Dp = 14.dp,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = CardColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(Modifier.padding(padding), content = content)
    }
}

/**Durum Chipi */
@Composable
private fun StatusChip(text: String, accent: Accent) {
    Text(
        text = text,
        fontSize = 11.sp,
        color = accent.color,
        modifier = Modifier
            .background(accent.soft, CircleShape)
            .padding(horizontal = 10.dp, vertical = 4.dp)
    )
}

@Composable
private fun StatCard(
    @DrawableRes iconRes: Int,
    label: String,
    count: Int,
    accent: Accent,
    modifier: Modifier = Modifier
) {
    CareCard(modifier, padding = 12.dp) {
        Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                Modifier.size(36.dp).background(accent.soft, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(painterResource(iconRes), null, tint = accent.color, modifier = Modifier.size(20.dp))
            }
            Spacer(Modifier.height(6.dp))
            Text(label, fontSize = 12.sp, color = MutedText)
            Text(count.toString(), fontWeight = FontWeight.Bold, fontSize = 18.sp)
        }
    }
}

@Composable
private fun CareLogItem(log: CareLog, modifier: Modifier = Modifier) {
    val accent = log.type.accent()          // satırın tüm renkleri türden gelir
    CareCard(modifier) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier.size(44.dp).background(accent.soft, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(painterResource(log.type.iconRes()), null, tint = accent.color, modifier = Modifier.size(24.dp))
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(log.title, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                Text(log.note, fontSize = 12.sp, color = MutedText)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(formatDay(log.dateMillis), fontSize = 12.sp, color = MutedText)
                Spacer(Modifier.height(4.dp))
                StatusChip(log.status.label(), accent)
            }
        }
    }
}

// GRAFİK (Canvas)
@Composable
private fun VitalityChart(
    points: List<Float>,
    labels: List<String>,
    modifier: Modifier = Modifier
) {
    val textMeasurer = rememberTextMeasurer()
    val baseStyle = LocalTextStyle.current.copy(fontSize = 11.sp)
    val labelStyle = baseStyle.copy(color = MutedText)
    val lastLabelStyle = baseStyle.copy(
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onSurface
    )

    Canvas(modifier) {
        if (points.size < 2) return@Canvas

        val padX = 12.dp.toPx()
        val padY = 12.dp.toPx()
        val labelAreaH = 24.dp.toPx()
        val plotH = size.height - labelAreaH

        val minV = points.min()
        val range = (points.max() - minV).coerceAtLeast(1f)
        val stepX = (size.width - 2 * padX) / (points.size - 1)

        val xs = points.indices.map { padX + it * stepX }
        val ys = points.map { v -> padY + (1f - (v - minV) / range) * (plotH - 2 * padY) }

        repeat(3) { i ->
            val y = plotH * (i + 1) / 4f
            drawLine(
                Color.Black.copy(alpha = 0.06f),
                Offset(0f, y),
                Offset(size.width, y),
                1.dp.toPx()
            )
        }

        val line = Path().apply {
            moveTo(xs.first(), ys.first())
            for (i in 1 until points.size) {
                val cx = (xs[i - 1] + xs[i]) / 2f
                cubicTo(cx, ys[i - 1], cx, ys[i], xs[i], ys[i])
            }
        }
        val area = Path().apply {
            addPath(line)
            lineTo(xs.last(), plotH)
            lineTo(xs.first(), plotH)
            close()
        }

        drawPath(
            area,
            Brush.verticalGradient(
                listOf(DarkGreen.copy(alpha = 0.25f), Color.Transparent),
                endY = plotH
            )
        )
        drawPath(line, DarkGreen, style = Stroke(2.5.dp.toPx(), cap = StrokeCap.Round))

        // Halka + etiket sadece işaretli noktalarda
        val markers = markerIndices(points.size)
        markers.forEachIndexed { k, i ->
            val center = Offset(xs[i], ys[i])
            drawCircle(Color.White, 5.dp.toPx(), center)
            drawCircle(DarkGreen, 5.dp.toPx(), center, style = Stroke(2.dp.toPx()))

            val layout = textMeasurer.measure(
                text = labels[k],
                style = if (k == markers.lastIndex) lastLabelStyle else labelStyle
            )
            val x =
                (xs[i] - layout.size.width / 2f).coerceIn(
                    0f,
                    size.width - layout.size.width
                )
            drawText(layout, topLeft = Offset(x, plotH + 6.dp.toPx()))
        }
    }
}

@Preview(showBackground = true, heightDp = 800)
@Composable
private fun CareTabPreview() {
    val vit = fakeVitality("1")
    val logs = fakeCareLogs("1")
    CareTabContent(
        CareUiState(
            vitalityPoints = vit.map { it.score.toFloat() },
            vitalityDates = vit.map { it.dateMillis },
            vitalityPercent = vit.last().score,
            analysisCount = 3, wateringCount = 5, careCount = 2,
            logs = logs
        )
    )
}