package com.example.plantguide.ui.screens.settings

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.plantguide.R
import com.example.plantguide.ui.components.BotanicalDecoration
import com.example.plantguide.ui.components.CustomTopBar
import com.example.plantguide.ui.screens.settings.components.SettingsGroup
import com.example.plantguide.ui.screens.settings.components.SettingsMenuItem
import com.example.plantguide.ui.theme.LabelColor

@Composable
fun SettingsScreen(
    onBack: () -> Unit = {},
    onChangePassword: () -> Unit = {},
    onLogout: () -> Unit = {},
    onDeleteAccount: () -> Unit = {}
) {
    var showLogoutDialog by rememberSaveable { mutableStateOf(false) }
    var showDeleteDialog by rememberSaveable { mutableStateOf(false) }

    // Yapraklar da liste ile aynı miktarda kayar
    val scrollState = rememberScrollState()
    val scrollWithContent = Modifier.offset { IntOffset(0, -scrollState.value) }

    Box(modifier = Modifier.fillMaxSize()) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            // Üst bar
            CustomTopBar(
                title = "Ayarlar",
                leftPainter = painterResource(R.drawable.ic_chevron_left),
                onLeftIconClick = onBack,
                modifier = Modifier.padding(horizontal = 8.dp)
            )

            // Başlığın altındaki alan
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .clipToBounds()
            ) {
                // Sol orta yaprak
                BotanicalDecoration(
                    imageRes = R.drawable.leaf_7,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .then(scrollWithContent)
                        .offset(x = 2.dp, y = 40.dp)
                        .height(150.dp)
                        .rotate(90f),
                    opacity = 0.45f
                )
                // Sağ alt yaprak
                BotanicalDecoration(
                    imageRes = R.drawable.leaf_2,
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .then(scrollWithContent)
                        .offset(x = 50.dp, y = (-50).dp)
                        .height(120.dp)
                        .rotate(200f),
                    opacity = 0.45f
                )
                // Sağ üst yaprak
                BotanicalDecoration(
                    imageRes = R.drawable.leaf_6,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .then(scrollWithContent)
                        .offset(x = 5.dp, y = 16.dp)
                        .height(150.dp)
                        .rotate(45f),
                    opacity = 0.45f
                )

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(scrollState)
                        .padding(start = 20.dp, end = 20.dp, bottom = 96.dp)
                ) {
                    SettingsGroup(
                        title = "Hesap",
                        items = listOf(
                            SettingsMenuItem(
                                R.drawable.ic_lock,
                                "Şifre Değiştir",
                                "Hesap güvenliğini güncelle",
                                onClick = onChangePassword
                            )
                        )
                    )
                    SettingsGroup(
                        title = "Tercihler",
                        items = listOf(
                            SettingsMenuItem(
                                R.drawable.ic_notification,
                                "Bildirim Ayarları",
                                "Sulama ve bakım hatırlatma saatlerin"
                            ) { },
                            SettingsMenuItem(
                                R.drawable.ic_language,
                                "Dil",
                                "Uygulama dilini değiştir"
                            ) { },
                            SettingsMenuItem(
                                R.drawable.ic_place,
                                "Bahçe Konumu & İklim",
                                "Bölgene uygun bakım önerileri al"
                            ) { }
                        )
                    )
                    SettingsGroup(
                        title = "Destek",
                        items = listOf(
                            SettingsMenuItem(
                                R.drawable.ic_help,
                                "Yardım ve Destek",
                                "Sık sorulanlar ve yardım merkezi"
                            ) { },
                            SettingsMenuItem(
                                R.drawable.ic_feedback,
                                "Geri Bildirim",
                                "Fikirlerini ve önerilerini bize ilet"
                            ) { }
                        )
                    )
                    SettingsGroup(
                        title = "Yasal",
                        items = listOf(
                            SettingsMenuItem(
                                R.drawable.ic_privacy,
                                "Gizlilik Politikası",
                                "Verilerini nasıl kullandığımız"
                            ) { },
                            SettingsMenuItem(
                                R.drawable.ic_document,
                                "Kullanım Koşulları",
                                "Uygulama kullanım şartları"
                            ) { },
                            SettingsMenuItem(
                                R.drawable.ic_info,
                                "Hakkında",
                                "Sürüm ve uygulama bilgisi"
                            ) { }
                        )
                    )
                    SettingsGroup(
                        title = "Oturum",
                        items = listOf(
                            SettingsMenuItem(
                                R.drawable.ic_logout,
                                "Çıkış Yap",
                                "Hesabından çıkış yap",
                                isDanger = true
                            ) { showLogoutDialog = true },
                            SettingsMenuItem(
                                R.drawable.ic_delete,
                                "Hesabı Sil",
                                "Hesabın ve verilerin kalıcı silinir",
                                isDanger = true
                            ) { showDeleteDialog = true }
                        )
                    )
                    Text(
                        text = "PlantGuide v1.0.0",
                        fontSize = 12.sp,
                        color = LabelColor,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 24.dp)
                    )
                }
            }
        }
    }

    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { showLogoutDialog = false },
            title = { Text("Çıkış yapılsın mı?") },
            text = { Text("Hesabından çıkış yapacaksın.") },
            confirmButton = {
                TextButton(onClick = { showLogoutDialog = false; onLogout() }) { Text("Çıkış Yap") }
            },
            dismissButton = {
                TextButton(onClick = { showLogoutDialog = false }) { Text("Vazgeç") }
            }
        )
    }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Hesap silinsin mi?") },
            text = { Text("Hesabın ve tüm bitki verilerin kalıcı olarak silinir. Bu işlem geri alınamaz.") },
            confirmButton = {
                TextButton(onClick = { showDeleteDialog = false; onDeleteAccount() }) {
                    Text("Hesabı Sil", color = Color(0xFFB3261E))
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) { Text("Vazgeç") }
            }
        )
    }
}