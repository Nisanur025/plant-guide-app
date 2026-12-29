package com.example.plantguide.ui.screens.onboarding

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.plantguide.R
import com.example.plantguide.ui.theme.DarkGreen
import com.example.plantguide.ui.theme.MutedText
import com.example.plantguide.ui.theme.PoppinsFamily
import kotlinx.coroutines.launch
import kotlin.math.absoluteValue

@Composable
fun OnBoardingScreen(
    onSkipClick: () -> Unit = {},
    onNextClick: () -> Unit = {},
    onFinished: () -> Unit = {}
) {
    val pages = listOf(
        OnBoardingModel.FirstPage,
        OnBoardingModel.SecondPage,
        OnBoardingModel.ThirdPage,
        OnBoardingModel.FourthPage,
        OnBoardingModel.FifthPage
    )

    val pagerState = rememberPagerState(initialPage = 0) { pages.size }
    val scope = rememberCoroutineScope()
    val isLastPage = pagerState.currentPage == pages.lastIndex

    Scaffold(
        topBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .height(56.dp)
                    .padding(horizontal = 12.dp)
            ) {
                if (!isLastPage) {
                    Text(
                        text = "Atla",
                        color = MutedText,
                        fontFamily = PoppinsFamily,
                        fontSize = 14.sp,
                        modifier = Modifier
                            .align(Alignment.CenterEnd)
                            .clip(CircleShape)
                            .clickable(onClick = onSkipClick)
                            .padding(horizontal = 16.dp, vertical = 12.dp)
                    )
                }
            }
        },
        bottomBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(horizontal = 40.dp, vertical = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                IndicatorUI(pageSize = pages.size, currentPage = pagerState.currentPage)

                Spacer(Modifier.height(20.dp))

                ButtonUI(
                    text = if (isLastPage) "Başla" else "İlerle",
                    onClick = {
                        if (isLastPage) {
                            onFinished()
                        } else {
                            onNextClick()
                            scope.launch {
                                pagerState.animateScrollToPage(pagerState.currentPage + 1)
                            }
                        }
                        scope.launch {
                            pagerState.animateScrollToPage(
                                page = pagerState.currentPage + 1,
                                animationSpec = tween(
                                    durationMillis = 600,
                                    easing = FastOutSlowInEasing
                                )
                            )
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    textColor = Color.White,
                    backgroundColor = DarkGreen,
                    icon = painterResource(R.drawable.ic_right_arrow)
                )
            }
        }
    ) { innerPadding ->
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize()
        ) { index ->
            Box(Modifier.graphicsLayer {
                val offset = (pagerState.currentPage - index + pagerState.currentPageOffsetFraction)
                    .absoluteValue.coerceIn(0f, 1f)
                alpha = 1f - 0.7f * offset
            }) {
                OnBoardingGraphUI(pages[index], index, innerPadding)
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
fun OnBoardingScreenPreview() {
    OnBoardingScreen()
}