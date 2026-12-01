package com.example.plantguide.ui.screens.assistant.components

import androidx.compose.foundation.Image
import com.example.plantguide.R
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.plantguide.ui.screens.assistant.ChatMessage
import com.example.plantguide.ui.screens.assistant.Sender
import com.example.plantguide.ui.theme.BubbleUser
import com.example.plantguide.ui.theme.TextDark

@Composable
fun MessageBubble(message: ChatMessage, modifier: Modifier = Modifier) {
    if (message.title != null) {
        RecommendationCard(
            title = message.title,
            bullets = message.bullets,
            modifier = modifier
        )
        return   // aşağıdaki balon kodunu çalıştırma
    }
    val isUser = message.sender == Sender.User

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start,
        verticalAlignment = Alignment.Bottom
    ) {
        if (!isUser && message.showAvatar) {
            Image(
                painter = painterResource(id = R.drawable.girl),
                contentDescription = "Asistan karakteri",
                modifier = Modifier.height(130.dp),
                contentScale = ContentScale.Fit
            )
            Spacer(Modifier.width(8.dp))
        }

        Surface(
            color = BubbleUser,
            shape = RoundedCornerShape(20.dp),
            shadowElevation = 2.dp,
            modifier = Modifier.widthIn(max = 240.dp)
        ) {
            Text(
                text = message.text,
                color = TextDark,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}
