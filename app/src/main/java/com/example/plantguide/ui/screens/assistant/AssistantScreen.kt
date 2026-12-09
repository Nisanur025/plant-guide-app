package com.example.plantguide.ui.screens.assistant


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.offset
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.plantguide.R
import com.example.plantguide.ui.components.BotanicalDecoration
import com.example.plantguide.ui.screens.assistant.components.AssistantHeader
import com.example.plantguide.ui.screens.assistant.components.ChatInputBar
import com.example.plantguide.ui.screens.assistant.components.MessageBubble
import com.example.plantguide.ui.theme.ScreenBackground

@Composable
fun AssistantScreen(
    contentPadding: PaddingValues = PaddingValues(0.dp),
    onBack: () -> Unit = {}
) {
    var inputText by remember { mutableStateOf("") }

    val messages = remember {
        mutableStateListOf<ChatMessage>().apply { addAll(sampleMessages) }
    }

    val listState = rememberLazyListState()

    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.lastIndex)
        }
    }
    Box(modifier = Modifier.fillMaxSize()
        .background(ScreenBackground)) {
        // Sağ Alt
        BotanicalDecoration(
            imageRes = R.drawable.leaf_11,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .offset(x = 9.dp, y = (-230).dp)
                .height(150.dp)
                .rotate(-20f)
        )
        // Sol alt
        BotanicalDecoration(
            imageRes = R.drawable.leaf_14,
            modifier = Modifier
                .align(Alignment.BottomStart)
                .offset(x = (-9).dp, y = (-90).dp)
                .height(150.dp)
        )
        // Sağ orta
        BotanicalDecoration(
            imageRes = R.drawable.leaf_13,
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .offset(x = 2.dp, y = (-50).dp)
                .height(130.dp)
        )
        BotanicalDecoration(
            imageRes = R.drawable.leaf_12,
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .offset(x = 2.dp, y = 50.dp)
                .height(150.dp)
                .rotate(-30f)
        )
        // Sol orta
        BotanicalDecoration(
            imageRes = R.drawable.leaf_15,
            modifier = Modifier
                .align(Alignment.CenterStart)
                .offset(x = (-1).dp, y = (-80).dp)
                .height(150.dp)
        )
        BotanicalDecoration(
            imageRes = R.drawable.leaf_12,
            modifier = Modifier
                .align(Alignment.CenterStart)
                .offset(x = (-5).dp, y = 50.dp)
                .height(150.dp)
                .rotate(-190f)
        )
        // yuvarlak şekil Sağ
        BotanicalDecoration(
            imageRes = R.drawable.shape_5,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .offset(x = 80.dp, y = (-50).dp)
                .height(130.dp)
        )
        // üst sağ
        BotanicalDecoration(
            imageRes = R.drawable.leaf_16,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .offset(x = 0.dp, y = (-20).dp)
                .height(140.dp)
        )
        BotanicalDecoration(
            imageRes = R.drawable.leaf_12,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .offset(x = 0.dp, y = 70.dp)
                .height(130.dp)
        )
        val imeBottom = WindowInsets.ime.asPaddingValues().calculateBottomPadding()
        val bottomPadding = maxOf(contentPadding.calculateBottomPadding(), imeBottom)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    top = contentPadding.calculateTopPadding(),
                    bottom = bottomPadding
                )
        ) {
            AssistantHeader(onBack = onBack)
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(items = messages, key = { it.id }) { message ->
                    MessageBubble(message)
                }
            }

            ChatInputBar(
                text = inputText,
                onTextChange = { inputText = it },
                onSend = {
                    if (inputText.isNotBlank()) {
                        messages.add(
                            ChatMessage(
                                id = System.currentTimeMillis(),
                                sender = Sender.User,
                                text = inputText.trim()
                            )
                        )
                        inputText = ""
                    }
                },
                onCameraClick = { },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            )
        }
    }
}

@Preview
@Composable
fun SimpleComposablePreview() {
    AssistantScreen()
}