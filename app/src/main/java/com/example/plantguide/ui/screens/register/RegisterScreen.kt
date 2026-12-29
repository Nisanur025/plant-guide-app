package com.example.plantguide.ui.screens.register

import android.util.Patterns
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.plantguide.R
import com.example.plantguide.ui.components.BotanicalDecoration
import com.example.plantguide.ui.components.PlantGuideOutlinedTextField
import com.example.plantguide.ui.components.PlantGuideSecureTextField
import com.example.plantguide.ui.screens.login.HeroSection
import com.example.plantguide.ui.theme.DarkGreen
import com.example.plantguide.ui.theme.LeafGreen
import com.example.plantguide.ui.theme.PoppinsFamily

@Composable

fun RegisterScreen(
    nameSurname: String,
    email: String,
    passwordState: TextFieldState,
    passwordAgainState: TextFieldState,
    onEmailChange: (String) -> Unit,
    onLoginClick: () -> Unit = {},
    onRegisterClick: () -> Unit = {},
    onNameSurnameChange: (String) -> Unit = {},
    serverMessage: String = ""
) {
    val password = passwordState.text.toString()
    val passwordAgain = passwordAgainState.text.toString()
    val sifrelerFarkli = passwordAgain.isNotEmpty() && password != passwordAgain
    var message by remember { mutableStateOf("") }
    val showbutton = remember { BringIntoViewRequester() }
    var tekrarOdakli by remember { mutableStateOf(false) }
    val keyboardHeight = WindowInsets.ime.getBottom(LocalDensity.current)

    LaunchedEffect(tekrarOdakli, keyboardHeight) {
        if (tekrarOdakli && keyboardHeight > 0) {
            showbutton.bringIntoView()
        }
    }
    LaunchedEffect(nameSurname, email, password, passwordAgain) {
        message = ""
    }
    Box(
        Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .imePadding()
            .verticalScroll(rememberScrollState())
    ) {
        RegisterBackgroundDecorations(Modifier.matchParentSize())

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            HeroSection(
                "Hemen Başla!",
                "Doğayla daha yakın olmak için bir hesap oluştur."
            )

            // AdSoyad
            PlantGuideOutlinedTextField(
                value = nameSurname,
                onValueChange = onNameSurnameChange,
                label = "Ad Soyad",
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Next
                ),
                modifier = Modifier.padding(top = 16.dp, bottom = 12.dp),
                leadingIcon = {
                    Icon(
                        painter = painterResource(R.drawable.ic_user_unfilled),
                        contentDescription = null,
                        tint = LeafGreen
                    )
                }
            )
            // Email
            PlantGuideOutlinedTextField(
                value = email,
                onValueChange = onEmailChange,
                label = "E-posta Adresi",
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email,
                    imeAction = ImeAction.Next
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
            // Şifre
            PlantGuideSecureTextField(
                state = passwordState,
                modifier = Modifier.padding(top = 16.dp, bottom = 12.dp),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
            )
            // Şifre Tekrar
            PlantGuideSecureTextField(
                state = passwordAgainState,
                label = "Şifre Tekrar",
                modifier = Modifier
                    .padding(top = 16.dp, bottom = 12.dp)
                    .onFocusChanged { tekrarOdakli = it.hasFocus },
                isError = sifrelerFarkli,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done)
            )
            if (sifrelerFarkli) {
                Text(
                    "Şifreler eşleşmiyor.",
                    color = MaterialTheme.colorScheme.error,
                    fontSize = 13.sp
                )
            } else if (message.isNotEmpty()) {
                Text(message, color = MaterialTheme.colorScheme.error, fontSize = 13.sp)
            }

            if (serverMessage.isNotEmpty()) {
                Text(serverMessage, color = MaterialTheme.colorScheme.error, fontSize = 13.sp)
            }
            Button(
                onClick = {
                    message = when {
                        nameSurname.isBlank() -> "Ad soyad boş bırakılamaz."
                        email.isBlank() -> "E-posta adresi boş bırakılamaz."
                        !Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches() ->
                            "Geçerli bir e-posta adresi giriniz."

                        password.isBlank() -> "Şifre boş bırakılamaz."
                        password.length < 6 -> "Şifre en az 6 karakter olmalı."
                        passwordAgain.isBlank() -> "Şifre tekrar boş bırakılamaz."
                        password != passwordAgain -> "Şifreler eşleşmiyor."
                        else -> ""
                    }
                    if (message.isEmpty()) onRegisterClick()
                },
                modifier = Modifier
                    .bringIntoViewRequester(showbutton)
                    .fillMaxWidth()
                    .padding(10.dp),
                shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(containerColor = DarkGreen)
            ) {
                Text(
                    "Kayıt Ol",
                    color = Color.White,
                    fontFamily = PoppinsFamily,
                    fontSize = 15.sp,
                    modifier = Modifier.padding(vertical = 5.dp)
                )
                Icon(
                    painter = painterResource(R.drawable.ic_right_arrow),
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.padding(start = 10.dp)
                )
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    "Zaten hesabın var mı?",
                    color = LeafGreen,
                    fontFamily = PoppinsFamily,
                    fontSize = 15.sp
                )
                TextButton(onClick = { onLoginClick() }) {
                    Text(
                        "Giriş Yap",
                        color = DarkGreen,
                        fontFamily = PoppinsFamily,
                        fontSize = 15.sp
                    )
                }
            }
        }
    }
}


@Composable
private fun RegisterBackgroundDecorations(modifier: Modifier = Modifier) {
    Box(modifier = modifier) {
        // Sağ üst
        BotanicalDecoration(
            imageRes = R.drawable.leaf_4,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .offset(x = (-12).dp)
                .height(90.dp),
            opacity = 0.65f
        )
        // Sol üst
        BotanicalDecoration(
            imageRes = R.drawable.leaf_5,
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(top = 280.dp)
                .offset(x = (-40).dp)
                .height(80.dp),
            opacity = 0.65f
        )
        // Sol alt
        BotanicalDecoration(
            imageRes = R.drawable.leaf_1,
            modifier = Modifier
                .align(Alignment.BottomStart)
                .offset(x = (-25).dp, y = (-20).dp)
                .height(80.dp),
            opacity = 0.45f
        )
    }
}


