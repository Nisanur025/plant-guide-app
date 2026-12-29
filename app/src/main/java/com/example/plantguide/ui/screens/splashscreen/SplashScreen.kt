package com.example.plantguide.ui.screens.splashscreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.plantguide.R
import com.example.plantguide.ui.components.BotanicalDecoration
import com.example.plantguide.ui.components.HandDrawHalfWave
import com.example.plantguide.ui.components.HandDrawWaveHeart
import com.example.plantguide.ui.components.RotatingDiamondsLoader
import com.example.plantguide.ui.theme.DarkGreen
import com.example.plantguide.ui.theme.LoraFontFamily
import com.example.plantguide.ui.theme.PoppinsFamily
import com.example.plantguide.ui.theme.ScanGradMid
import kotlinx.coroutines.delay
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp

@Composable
fun SplashScreen(
    modifier: Modifier = Modifier,
    onFinished: () -> Unit = {}
) {
    LaunchedEffect(Unit) {
        delay(2900L)
        onFinished()
    }

    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(vertical = 24.dp, horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_logo),
                    contentDescription = "Bitki Kılavuzu logosu",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .appear(delayMillis = 100, fromY = 0.dp, fromScale = 0.8f)
                        .offset(y = (-20).dp)
                        .size(180.dp)
                        .clip(RoundedCornerShape(30.dp))
                )
                Spacer(Modifier.height(24.dp))

                Column(
                    modifier = Modifier.appear(delayMillis = 400),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    HandDrawWaveHeart(width = 220.dp, height = 26.dp)
                    HandDrawHalfWave(
                        modifier = Modifier.offset(y = (-15).dp),
                        width = 220.dp,
                        height = 26.dp,
                        visibleFraction = 0.85f
                    )
                }

                Spacer(Modifier.height(54.dp))

                Text(
                    "Bitki Kılavuzu",
                    modifier = Modifier.appear(delayMillis = 600),
                    fontFamily = LoraFontFamily,
                    color = DarkGreen,
                    fontSize = 36.sp,
                    lineHeight = 38.sp
                )
                Spacer(Modifier.height(20.dp))
                Text(
                    "Doğanın rehberi,\nhep yanında.",
                    modifier = Modifier.appear(delayMillis = 850),
                    fontFamily = PoppinsFamily,
                    color = ScanGradMid,
                    fontSize = 24.sp,
                    textAlign = TextAlign.Center,
                    lineHeight = 28.sp
                )
                Spacer(Modifier.height(32.dp))

                Box(modifier = Modifier.appear(delayMillis = 1100)) {
                    RotatingDiamondsLoader(
                        diamondSize = 12.dp,
                        spacing = 10.dp,
                        color = DarkGreen
                    )
                }
            }

            BotanicalDecoration(
                imageRes = R.drawable.leaf_5,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(top = 549.dp)
                    .offset(x = (-35).dp)
                    .height(60.dp)
                    .appear(delayMillis = 300),
                opacity = 0.45f
            )
            BotanicalDecoration(
                imageRes = R.drawable.leaf_15,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(top = 49.dp)
                    .offset(x = 0.dp)
                    .height(130.dp)
                    .appear(delayMillis = 300),
                opacity = 0.96f
            )
            BotanicalDecoration(
                imageRes = R.drawable.leaf_2,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(top = 549.dp)
                    .offset(x = (-15).dp)
                    .height(100.dp)
                    .appear(delayMillis = 300),
                opacity = 0.45f
            )
            BotanicalDecoration(
                imageRes = R.drawable.leaf_6,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 10.dp)
                    .offset(x = 10.dp)
                    .height(90.dp)
                    .appear(delayMillis = 300),
                opacity = 0.45f
            )

            BotanicalDecoration(
                imageRes = R.drawable.leaf_12,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(top = 10.dp)
                    .offset(x = 0.dp)
                    .height(100.dp)
                    .appear(delayMillis = 300),
                opacity = 0.95f
            )

        }

    }
}

@Composable
private fun Modifier.appear(
    delayMillis: Int,
    fromY: Dp = 24.dp,
    fromScale: Float = 1f
): Modifier {
    val progress = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        progress.animateTo(
            targetValue = 1f,
            animationSpec = tween(
                durationMillis = 900,
                delayMillis = delayMillis,
                easing = FastOutSlowInEasing
            )
        )
    }

    return graphicsLayer {
        alpha = progress.value
        translationY = (1f - progress.value) * fromY.toPx()
        val scale = fromScale + (1f - fromScale) * progress.value
        scaleX = scale
        scaleY = scale
    }
}

@Composable
@Preview(showBackground = true)
fun SplashScreenPreview() {
    SplashScreen()
}