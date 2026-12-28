package com.example.plantguide.ui.screens.forgotpassword

import android.util.Patterns
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.plantguide.R
import com.example.plantguide.ui.components.BotanicalDecoration
import com.example.plantguide.ui.components.PlantGuideOutlinedTextField
import com.example.plantguide.ui.screens.login.HeroSection
import com.example.plantguide.ui.theme.DarkGreen
import com.example.plantguide.ui.theme.LeafGreen
import com.example.plantguide.ui.theme.PoppinsFamily

@Composable
fun ForgotPassword(
    email : String,
    onEmailChange: (String) -> Unit,
    onBack : () -> Unit = {},
    onSendClick : () -> Unit = {}
){
    var mesaj by rememberSaveable { mutableStateOf("") }
    var hataVar by rememberSaveable { mutableStateOf(false) }

    fun gonder() {
        val adres = email.trim()
        hataVar = !Patterns.EMAIL_ADDRESS.matcher(adres).matches()
        mesaj = when {
            adres.isEmpty() -> "Lütfen e-posta adresini giriniz."
            hataVar -> "Geçerli bir e-posta adresi giriniz."
            else -> "Bağlantı gönderildi. E-posta kutunuzu kontrol ediniz."
        }
        if (!hataVar) onSendClick()
    }
    Box(Modifier.fillMaxSize()
        .background(MaterialTheme.colorScheme.background)) {
        ForgotPasswordBgDeco(Modifier.matchParentSize())

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .imePadding()
                .verticalScroll(rememberScrollState())
                .navigationBarsPadding()
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            HeroSection(
                "Şifreni mi Unuttun",
                "Endişelenme! E-posta adresini gir, şifreni yenilemek için sana bir bağlantı gönderelim."
            )

            PlantGuideOutlinedTextField(
                value = email,
                onValueChange = {
                    mesaj = ""
                    onEmailChange(it)
                },
                label = "E-posta Adresi",
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email,
                    imeAction = ImeAction.Done
                ),
                modifier = Modifier.padding(top = 16.dp, bottom = 12.dp),
                leadingIcon = {
                    Icon(
                        painter = painterResource(R.drawable.ic_email),
                        contentDescription = null,
                        tint = LeafGreen
                    )
                }
            )
            if (mesaj.isNotEmpty()) {
                Text(
                    text = mesaj,
                    color = if (hataVar) MaterialTheme.colorScheme.error else DarkGreen,
                    fontFamily = PoppinsFamily,
                    fontSize = 13.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp)
                )
            }

            Button(
                onClick = { gonder() },
                modifier = Modifier.fillMaxWidth().padding(10.dp),
                shape = RoundedCornerShape(20.dp),
                colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                    containerColor = DarkGreen
                )
            ) {
                Text(
                    "Bağlantı Gönder", color = Color.White, fontFamily = PoppinsFamily,
                    fontSize = 15.sp, modifier = Modifier.padding(vertical = 5.dp)
                )
                Icon(
                    painter = painterResource(R.drawable.ic_right_arrow),
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.padding(start = 10.dp)
                )
            }

            TextButton(
                onClick = { onBack() },
                modifier = Modifier.fillMaxWidth()
                    .padding(10.dp),
            ) {
                Text(
                    "Geri Dön",
                    color = DarkGreen,
                    fontFamily = PoppinsFamily,
                    fontSize = 15.sp,
                    textDecoration = TextDecoration.Underline
                )
            }
        }
    }

}

@Composable
fun ForgotPasswordBgDeco(modifier : Modifier = Modifier) {
    Box(modifier = modifier) {
        // Sağ alt
        BotanicalDecoration(
            imageRes = R.drawable.leaf_7,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .offset(x = 10.dp, y = 15.dp)
                .height(90.dp),
            opacity = 0.45f
        )
        // Sol alt
        BotanicalDecoration(
            imageRes = R.drawable.leaf_1,
            modifier = Modifier
                .align(Alignment.BottomStart)
                .offset(x = (-15).dp, y = (-20).dp)
                .height(100.dp),
            opacity = 0.65f
        )
        BotanicalDecoration(
            imageRes = R.drawable.leaf_4,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .offset(x = 40.dp, y = 20.dp)
                .height(100.dp)
                .rotate(180f),
            opacity = 0.55f
        )
    }
}

