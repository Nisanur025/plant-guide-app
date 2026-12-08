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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import android.net.Uri
import com.example.plantguide.R
import com.example.plantguide.ui.components.BotanicalDecoration
import com.example.plantguide.ui.screens.profile.components.EditProfileSheet
import com.example.plantguide.ui.screens.profile.components.PlantAssistantCard
import com.example.plantguide.ui.screens.profile.components.ProfileCard
import com.example.plantguide.ui.screens.profile.components.ProfileMenuItem
import com.example.plantguide.ui.screens.profile.components.ProfileMenuRow
import com.example.plantguide.ui.screens.profile.components.ProfileTopBar
import com.example.plantguide.ui.screens.profile.components.StatItem
import com.example.plantguide.ui.screens.profile.components.StatsCard
import com.example.plantguide.ui.theme.CreamBg
import com.example.plantguide.ui.theme.PlantGuideTheme

@Composable
fun ProfileScreen(
    onAssistantClick: () -> Unit = {}
) {
    var name by rememberSaveable { mutableStateOf("Nisanur Türkmen") }
    var email by rememberSaveable { mutableStateOf("nisanur@mail.com") }
    var avatarUri by rememberSaveable { mutableStateOf<Uri?>(null) }
    var showEdit by rememberSaveable { mutableStateOf(false) }
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = CreamBg
    ) {
        Box(modifier = Modifier.fillMaxSize()) {

            BotanicalDecoration(
                imageRes = R.drawable.leaf_7,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .offset(x = 2.dp, y = 100.dp)
                    .height(150.dp)
                    .rotate(90f),
                opacity = 0.45f
            )
            BotanicalDecoration(
                imageRes = R.drawable.leaf_2,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .offset(x = 50.dp, y = (-50).dp)
                    .height(120.dp)
                    .rotate(200f),
                opacity = 0.45f
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
            ) {
                // Sabit üst başlık
                Box(
                    modifier = Modifier.padding(
                        horizontal = 20.dp,
                    )
                ) {
                    BotanicalDecoration(
                        imageRes = R.drawable.leaf_6,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .offset(x = 25.dp, y = 0.dp)
                            .height(150.dp)
                            .rotate(45f),
                        opacity = 0.45f
                    )
                    ProfileTopBar()
                }


                // kayan içerik
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(
                        start = 20.dp,
                        end = 20.dp,
                        top = 6.dp,
                        bottom = 96.dp
                    )
                ) {
                    item {
                        ProfileCard(
                            name = name,
                            subtitle = "Bitkilerle dolu bir yaşam",
                            avatarUri = avatarUri as android.net.Uri?,
                            onEditClick = { showEdit = true }
                        )
                    }

                    val stats = listOf(
                        StatItem(R.drawable.ic_plant, 24, "Toplam Bitki"),
                        StatItem(R.drawable.ic_strain, 9, "Bitki Türü"),
                        StatItem(R.drawable.ic_sprout, 5, "Yeni Ekilen")
                    )
                    item {
                        StatsCard(stats = stats)
                    }

                    item{
                        PlantAssistantCard(onClick = onAssistantClick)
                    }
                    item{
                        Image(
                            painter = painterResource(R.drawable.banner_handwriting),
                            contentDescription = null,
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(1774f / 887f),
                            contentScale = ContentScale.Fit
                        )
                    }
                    val menuItems = listOf(
                        ProfileMenuItem(R.drawable.ic_place, "Bahçe Konumu & İklim", "Bölgene uygun bakım önerileri al") { },
                        ProfileMenuItem(R.drawable.ic_notification, "Bildirim Ayarları", "Sulama ve bakım hatırlatma saatlerin") { },
                        ProfileMenuItem(R.drawable.ic_language, "Dil", "Uygulama dilini değiştir") { },
                        ProfileMenuItem(R.drawable.ic_help, "Destek", "Sık sorulanlar ve yardım merkezi") { },
                        ProfileMenuItem(R.drawable.ic_feedback, "Geri Bildirim", "Fikirlerini ve önerilerini bize ilet") { }
                    )

                    items(menuItems) { item ->
                        ProfileMenuRow(item)
                    }




                }


            }

            if (showEdit) {
                EditProfileSheet(
                    name = name,
                    email = email,
                    avatarUri = avatarUri as android.net.Uri?,
                    onDismiss = { showEdit = false },
                    onSave = { newName, newEmail, newUri ->
                        name = newName
                        email = newEmail
                        avatarUri = newUri as Uri?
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