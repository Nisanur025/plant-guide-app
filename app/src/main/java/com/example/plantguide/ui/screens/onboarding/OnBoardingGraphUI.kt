package com.example.plantguide.ui.screens.onboarding

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.plantguide.ui.theme.DarkGreen
import com.example.plantguide.ui.theme.LoraFontFamily
import com.example.plantguide.ui.theme.PoppinsFamily

@Composable
fun OnBoardingGraphUI(
    onboardingModel: OnBoardingModel,
    page: Int = 0,
    contentPadding: PaddingValues = PaddingValues()
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFBF6E9))
    ) {

        OnBoardingDecor(page = page, modifier = Modifier.align(Alignment.BottomCenter))
        BotanicalDecorations(
            page = page,
            leftImage = onboardingModel.leftDecoration,
            rightImage = onboardingModel.rightDecoration
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(contentPadding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(onboardingModel.image),
                contentDescription = null,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 50.dp)
            )

            Spacer(Modifier.height(24.dp))

            Text(
                text = onboardingModel.title,
                modifier = Modifier.padding(horizontal = 26.dp),
                lineHeight = 36.sp,
                fontSize = 26.sp,
                fontFamily = LoraFontFamily,
                textAlign = TextAlign.Center,
                color = DarkGreen
            )

            Spacer(Modifier.height(16.dp))

            Text(
                text = onboardingModel.description,
                modifier = Modifier.padding(horizontal = 26.dp),
                lineHeight = 24.sp,
                fontSize = 16.sp,
                fontFamily = PoppinsFamily,
                textAlign = TextAlign.Center,
                color = DarkGreen
            )

            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
@Preview(showBackground = true)
fun OnBoardingGraphUIPreview() {
    OnBoardingGraphUI(onboardingModel = OnBoardingModel.FirstPage)
}