package com.example.plantguide.ui.screens.plantdetail.components

import androidx.annotation.DrawableRes
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.plantguide.R
import com.example.plantguide.ui.screens.plantdetail.data.AnalysisStepItem
import com.example.plantguide.ui.screens.plantdetail.data.AnalysisStepStatus
import com.example.plantguide.ui.screens.plantdetail.data.PlantAnalysisUiState
import com.example.plantguide.ui.screens.plantdetail.data.StepVisualStyle
import com.example.plantguide.ui.theme.LeafGreen
import com.example.plantguide.ui.theme.ScreenBackground
import com.example.plantguide.ui.theme.TextDark

@Composable
fun ProcessingScreen(
    uiState: PlantAnalysisUiState,
    onCloseClick: () -> Unit,
    onCameraCancel: () -> Unit,
    @DrawableRes plantImageRes: Int = R.drawable.plant_rose,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxSize(),
        color = ScreenBackground
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AnalysisTopBar(
                label = uiState.contextLabel,
                onCloseClick = onCloseClick
            )

            Spacer(modifier = Modifier.height(20.dp))

            ScanningPlantAvatar(imageRes = plantImageRes)

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = uiState.title,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF1F2421),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = uiState.subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF5D635E),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(20.dp))

            AnalysisProgressCard(
                progress = uiState.progress,
                steps = uiState.steps
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = uiState.estimatedDurationText,
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFF6A6F6B),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = onCameraCancel,
                shape = RoundedCornerShape(50),
                border = BorderStroke(1.dp, Color(0xFFDAD7CE)),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = Color.White,
                    contentColor = Color(0xFF2D312E)
                )
            ) {
                Text(
                    text = "İptal Et",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF2D312E),
                    maxLines = 1,
                    softWrap = false,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                )
            }
        }
    }
}
@Composable
fun AnalysisTopBar(
    label: String,
    onCloseClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        IconButton(
            onClick = onCloseClick,
            modifier = Modifier
                .align(Alignment.CenterStart)
                .size(40.dp)
                .clip(CircleShape)
                .background(Color.White.copy(alpha = 0.7f))
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_close),
                contentDescription = "Kapat",
                tint = Color(0xFF4A4E4B)
            )
        }

        Surface(
            shape = RoundedCornerShape(50),
            color = Color.White,
            border = BorderStroke(1.dp, Color(0xFFE6E2D8))
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = Color(0xFF3E423F),
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )
        }
    }
}
@Composable
fun ScanningPlantAvatar(
    @DrawableRes imageRes: Int,
    badgeText: String = "İnceleniyor",
    modifier: Modifier = Modifier
) {
    val ringColor = Color(0xFFD5DDD2)
    val badgeGreen = Color(0xFF3E5243)

    val infiniteTransition = rememberInfiniteTransition(label = "scan_line_transition")
    val scanFraction by infiniteTransition.animateFloat(
        initialValue = 0.12f,
        targetValue = 0.88f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scan_line_fraction"
    )

    Box(
        modifier = modifier.size(184.dp),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .size(168.dp)
                .clip(CircleShape)
                .background(ringColor)
                .padding(6.dp)
                .clip(CircleShape)
        ) {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = "Analiz edilen bitki",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )

            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val lineOffsetY = maxHeight * scanFraction
                Box(
                    modifier = Modifier
                        .offset(y = lineOffsetY)
                        .fillMaxWidth()
                        .height(2.dp)
                        .background(Color.White.copy(alpha = 0.9f))
                )
            }
        }

        Surface(
            modifier = Modifier.align(Alignment.BottomCenter),
            shape = RoundedCornerShape(50),
            color = badgeGreen
        ) {
            Text(
                text = badgeText,
                style = MaterialTheme.typography.labelMedium,
                color = Color.White,
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
            )
        }
    }
}
@Composable
fun AnalysisProgressCard(
    progress: Float,
    steps: List<AnalysisStepItem>,
    modifier: Modifier = Modifier
) {
    val trackColor = Color(0xFFE7E5DC)

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = ScreenBackground,
        border = BorderStroke(1.dp, Color(0xFFECE9E0))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Genel İlerleme",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium,
                    color = TextDark
                )

                Text(
                    text = "%${(progress * 100).toInt()}",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = TextDark
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            LinearProgressIndicator(
                progress = { progress.coerceIn(0f, 1f) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(CircleShape),
                color = LeafGreen,
                trackColor = trackColor,
                strokeCap = StrokeCap.Round
            )

            Spacer(modifier = Modifier.height(18.dp))

            Column(
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                steps.forEach { step ->
                    AnalysisStepRow(step = step)
                }
            }
        }
    }
}

@Composable
private fun AnalysisStepRow(
    step: AnalysisStepItem,
    modifier: Modifier = Modifier
) {
    val visualStyle = when (step.status) {
        AnalysisStepStatus.COMPLETED -> StepVisualStyle(
            iconRes = R.drawable.ic_check,
            badgeBgColor = LeafGreen.copy(alpha = 0.14f),
            iconTintColor = LeafGreen,
            textFontWeight = FontWeight.Normal,
            textColor = TextDark.copy(alpha = 0.85f)
        )

        AnalysisStepStatus.ACTIVE -> StepVisualStyle(
            iconRes = R.drawable.ic_focus,
            badgeBgColor = LeafGreen.copy(alpha = 0.18f),
            iconTintColor = LeafGreen,
            textFontWeight = FontWeight.SemiBold,
            textColor = TextDark
        )

        AnalysisStepStatus.PENDING -> StepVisualStyle(
            iconRes = R.drawable.ic_alarm,
            badgeBgColor = Color(0xFFF3F1EA),
            iconTintColor = TextDark.copy(alpha = 0.45f),
            textFontWeight = FontWeight.Normal,
            textColor = TextDark.copy(alpha = 0.65f)
        )
    }

    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            modifier = Modifier.size(32.dp),
            shape = CircleShape,
            color = visualStyle.badgeBgColor
        ) {
            Icon(
                painter = painterResource(id = visualStyle.iconRes),
                contentDescription = null,
                tint = visualStyle.iconTintColor,
                modifier = Modifier
                    .padding(7.dp)
                    .size(18.dp)
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Text(
            text = step.title,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = visualStyle.textFontWeight,
            color = visualStyle.textColor
        )
    }
}
