package com.example.plantguide.ui.screens.profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import android.net.Uri
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import com.example.plantguide.R
import com.example.plantguide.ui.components.BotanicalDecoration
import com.example.plantguide.ui.components.CustomTopBar
import com.example.plantguide.ui.screens.profile.components.EditProfileSheet
import com.example.plantguide.ui.screens.profile.components.PlantAssistantCard
import com.example.plantguide.ui.screens.profile.components.ProfileCard
import com.example.plantguide.ui.screens.profile.components.StatItem
import com.example.plantguide.ui.screens.profile.components.StatsCard
import com.example.plantguide.ui.theme.CreamBg
import com.example.plantguide.ui.theme.DarkGreen
import com.example.plantguide.ui.theme.PlantGuideTheme

@Composable
fun ProfileScreen(
    onAssistantClick: () -> Unit = {},
    onSettingsClick: () -> Unit = {}
) {
    var name by rememberSaveable { mutableStateOf("Nisanur Türkmen") }
    var email by rememberSaveable { mutableStateOf("nisanur@gmail.com") }
    var avatarUri by rememberSaveable { mutableStateOf<Uri?>(null) }
    var showEdit by rememberSaveable { mutableStateOf(false) }
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = CreamBg
    ) {
        Box(modifier = Modifier.fillMaxSize()) {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
            ) {
                // Sabit üst başlık
                CustomTopBar(
                    title = "Profilim",
                    subtitle = "Bahçenle daha yakın ol",
                    actionContent = {
                        Surface(
                            onClick = onSettingsClick,
                            shape = CircleShape,
                            color = Color.White,
                            shadowElevation = 4.dp,
                            modifier = Modifier.size(48.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    painter = painterResource(R.drawable.ic_setting),
                                    contentDescription = "Ayarlar",
                                    tint = DarkGreen,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                        }
                    },
                    showHandDraw = true,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                ) {
                    BotanicalDecoration(
                        imageRes = R.drawable.leaf_7,
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .offset(x = (-15).dp, y = (-38).dp)
                            .height(120.dp)
                            .rotate(100f),
                        opacity = 0.45f
                    )
                    BotanicalDecoration(
                        imageRes = R.drawable.leaf_2,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .offset(x = 45.dp, y =110.dp)
                            .height(100.dp)
                            .rotate(220f),
                        opacity = 0.45f
                    )

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 20.dp, end = 20.dp, top = 6.dp, bottom = 96.dp)
                    ) {
                        ProfileCard(
                            name = name,
                            email = email,
                            subtitle = "Bitkilerle dolu bir yaşam",
                            avatarUri = avatarUri,
                            onEditClick = { showEdit = true }
                        )
                        StatsCard(
                            stats = listOf(
                                StatItem(R.drawable.ic_plant, 24, "Toplam Bitki"),
                                StatItem(R.drawable.ic_strain, 9, "Bitki Türü"),
                                StatItem(R.drawable.ic_sprout, 5, "Yeni Ekilen")
                            )
                        )
                        PlantAssistantCard(onClick = onAssistantClick)
                        Image(
                            painter = painterResource(R.drawable.banner_handwriting),
                            contentDescription = null,
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(1774f / 887f),
                            contentScale = ContentScale.Fit
                        )
                    }
                }
            }

            if (showEdit) {
                EditProfileSheet(
                    name = name,
                    email = email,
                    avatarUri = avatarUri,
                    onDismiss = { showEdit = false },
                    onSave = { newName, newEmail, newUri ->
                        name = newName
                        email = newEmail
                        avatarUri = newUri
                    }
                )
            }
        }
    }
}
@Preview
@Composable
fun ProfileScreenPreview() {
    PlantGuideTheme {
        ProfileScreen()
    }
}