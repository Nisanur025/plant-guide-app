package com.example.plantguide.ui.screens.onboarding

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.unit.dp

private val HillBack = Color(0xFFEAEBD5)
private val HillMid = Color(0xFFDCE2C6)
private val HillFront = Color(0xFFCDD6B1)

// Her satır bir tepe: başlangıç, 1. kontrol, 2. kontrol, bitiş yüksekliği (0 = üst, 1 = alt)
private val waves = listOf(
    listOf(listOf(.35f, .05f, .55f, .25f), listOf(.45f, .60f, .20f, .50f), listOf(.75f, .55f, .95f, .65f)),
    listOf(listOf(.15f, .40f, .30f, .40f), listOf(.60f, .25f, .60f, .35f), listOf(.70f, .90f, .50f, .72f)),
    listOf(listOf(.40f, .15f, .15f, .35f), listOf(.35f, .45f, .80f, .45f), listOf(.80f, .60f, .65f, .80f)),
    listOf(listOf(.45f, .50f, .00f, .15f), listOf(.65f, .30f, .55f, .55f), listOf(.65f, .80f, .85f, .60f)),
    listOf(listOf(.20f, .20f, .60f, .30f), listOf(.55f, .70f, .25f, .40f), listOf(.85f, .55f, .70f, .75f))
)

@Composable
fun OnBoardingDecor(page: Int, modifier: Modifier = Modifier) {
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(230.dp)
    ) {
        val w = size.width
        val h = size.height

        waves[page % waves.size].zip(listOf(HillBack, HillMid, HillFront)).forEach { (y, color) ->
            val path = Path().apply {
                moveTo(0f, h * y[0])
                cubicTo(w * .33f, h * y[1], w * .66f, h * y[2], w, h * y[3])
                lineTo(w, h)
                lineTo(0f, h)
                close()
            }
            drawPath(path, color.copy(alpha = .85f))
        }
    }
}