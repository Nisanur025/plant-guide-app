package com.example.plantguide.ui.screens.onboarding

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.plantguide.R
import com.example.plantguide.ui.theme.DarkGreen
import com.example.plantguide.ui.theme.PoppinsFamily
import com.example.plantguide.ui.theme.TextDark

@Composable
fun ButtonUI(
    text: String,
    onClick: () -> Unit = {},
    modifier: Modifier = Modifier,
    textColor: Color = Color.White,
    backgroundColor: Color = DarkGreen,
    textStyle: TextStyle = MaterialTheme.typography.bodyMedium,
    fontSize: Int = 18,
    icon: Painter? = null,
    iconContentDescription: String? = null
) {
    Button(
        onClick = onClick,
        modifier = modifier,
        colors = ButtonDefaults.buttonColors(
            containerColor = backgroundColor,
            contentColor = textColor
        ),
        shape = RoundedCornerShape(20.dp)
    ) {
        Text(
            text = text,
            style = textStyle,
            fontFamily = PoppinsFamily,
            fontSize = fontSize.sp
        )

        if (icon != null) {
            Spacer(modifier = Modifier.width(13.dp))
            Icon(
                painter = icon,
                contentDescription = iconContentDescription,
                tint = textColor,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Composable
@Preview(showBackground = true)
fun NextButton() {
    ButtonUI(
        text = "Hadi Başlayalım",
        fontSize = 16,
        textColor = Color.White,
        backgroundColor = DarkGreen,
        textStyle = MaterialTheme.typography.bodyMedium,
        icon = painterResource(R.drawable.ic_right_arrow),
        iconContentDescription = "Hadi başlayalım"
    )
}

@Composable
@Preview(showBackground = true)
fun SkipButton() {
    ButtonUI(
        text = "Atla",
        fontSize = 16,
        textColor = TextDark,
        backgroundColor = Color.Transparent,
        textStyle = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(horizontal = 4.dp)
    )
}