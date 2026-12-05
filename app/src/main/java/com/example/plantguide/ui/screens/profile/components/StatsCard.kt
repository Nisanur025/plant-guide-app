package com.example.plantguide.ui.screens.profile.components


import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import com.example.plantguide.R
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.plantguide.ui.theme.CardColor
import com.example.plantguide.ui.theme.DividerColor
import com.example.plantguide.ui.theme.LabelColor
import com.example.plantguide.ui.theme.LoraFontFamily
import com.example.plantguide.ui.theme.NumberColor

data class StatItem(
    @DrawableRes val icon: Int,
    val value: Int,
    val label: String
)

@Composable
fun StatsCard(
    stats: List<StatItem>,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 24.dp),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = CardColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .height(IntrinsicSize.Min)
                .padding(vertical = 16.dp)
        ) {
            stats.forEachIndexed { index, item ->
                if (index > 0) {
                    VerticalDivider(
                        modifier = Modifier
                            .fillMaxHeight(0.8f) // tam boy değil % 80
                            .align(Alignment.CenterVertically),
                        color = DividerColor
                    )
                }
                StatColumn(item, Modifier.weight(1f))

            }
        }
    }
}

// İkon + sayı + Etiket Dikeyde çizilir
@Composable
private fun StatColumn(stat: StatItem, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Image(
            painter = painterResource(stat.icon),
            contentDescription = null,
            modifier = modifier.size(56.dp)
        )
        Text(
            text = stat.value.toString(),
            fontFamily = LoraFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 26.sp,
            color = NumberColor
        )
        Text(
            text = stat.label,
            fontSize = 12.sp,
            color = LabelColor,
            textAlign = TextAlign.Center
        )
    }

}

@Preview(showBackground = true)
@Composable
private fun StatsCardPreview() {
    StatsCard(
        stats = listOf(
            StatItem(R.drawable.ic_plant, 24, "Toplam Bitki"),
            StatItem(R.drawable.ic_strain, 9, "Bitki Türü"),
            StatItem(R.drawable.ic_sprout, 5, "Yeni Ekilen")
        ),
        modifier = Modifier.padding(16.dp)
    )
}