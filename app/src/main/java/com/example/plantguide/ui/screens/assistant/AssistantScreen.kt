package com.example.plantguide.ui.screens.assistant

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.plantguide.ui.screens.assistant.components.ChatInputBar
import com.example.plantguide.ui.screens.assistant.components.MessageBubble
import com.example.plantguide.ui.theme.ScreenBackground

@Composable
fun AssistantScreen() {
    // yazılan metin
    var inputText by remember{mutableStateOf("")}
    val messages =remember{
        mutableStateListOf<ChatMessage>().apply { addAll(sampleMessages) }
    }
    // Listenin kaydırma durumunun kontrolü
    val listState = rememberLazyListState()
    // Yeni mesaj gelince en alta indir
    LaunchedEffect(messages.size) {
        if(messages.isNotEmpty()){
            listState.animateScrollToItem(messages.lastIndex)
        }
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ScreenBackground)
            .imePadding()
    ) {
        LazyColumn(
            state = listState,
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(
                items = messages,
                key = { message -> message.id }
            ) { message ->
                MessageBubble(message)
            }
        }

        ChatInputBar(
            text = inputText,
            onTextChange = { inputText = it },
            onSend = {
                messages.add(
                    ChatMessage(
                        id = System.currentTimeMillis(),
                        sender = Sender.User,
                        text = inputText.trim()
                    )
                )
                inputText = ""
            },
            onCameraClick = { /* sonra: kamera/galeri */ },
            modifier = Modifier.padding(16.dp)
        )
    }
}
@Preview
@Composable
fun SimpleComposablePreview() {
    AssistantScreen()
}