package com.example.plantguide.ui.screens.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.plantguide.R
import com.example.plantguide.ui.components.BotanicalDecoration
import com.example.plantguide.ui.components.HandDrawHalfWave
import com.example.plantguide.ui.components.HandDrawWaveHeart
import com.example.plantguide.ui.components.PlantGuideOutlinedTextField
import com.example.plantguide.ui.components.PlantGuideSecureTextField
import com.example.plantguide.ui.theme.DarkGreen
import com.example.plantguide.ui.theme.LeafGreen
import com.example.plantguide.ui.theme.LoraFontFamily
import com.example.plantguide.ui.theme.PoppinsFamily

@Composable
fun LoginScreen(
    email: String,
    onEmailChange: (String) -> Unit,
    passwordState: TextFieldState,
) {
    val rememberMe = remember { mutableStateOf(false) }

    Box(Modifier.fillMaxSize()) {

        LoginBackgroundDecorations(Modifier.matchParentSize())

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(35.dp))
            Image(
                painter = painterResource(R.drawable.ic_logo),
                contentDescription = null,
                modifier = Modifier
                    .size(150.dp)
                    .clip(RoundedCornerShape(30.dp)),
                contentScale = ContentScale.Crop,
            )
            Spacer(Modifier.height(15.dp))

            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                HandDrawWaveHeart(width = 220.dp, height = 26.dp)
                HandDrawHalfWave(
                    modifier = Modifier.offset(y = (-15).dp),
                    width = 220.dp,
                    height = 26.dp,
                    visibleFraction = 0.85f
                )
            }

            Spacer(Modifier.height(18.dp))

            Text(
                text = "Hoş Geldiniz!",
                fontFamily = LoraFontFamily,
                fontSize = 24.sp,
                color = DarkGreen,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            Text(
                text = "Senin bahçen, senin ritmin.",
                fontFamily = PoppinsFamily,
                fontSize = 15.sp,
                color = LeafGreen,
            )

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

            PlantGuideSecureTextField(state = passwordState)

            Spacer(Modifier.height(16.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Checkbox(
                    checked = rememberMe.value,
                    onCheckedChange = { rememberMe.value = it },
                    colors = CheckboxDefaults.colors(
                        checkedColor = LeafGreen,
                        uncheckedColor = DarkGreen
                    )
                )
                Text(
                    "Beni hatırla",
                    color = DarkGreen,
                    fontFamily = PoppinsFamily,
                    fontSize = 15.sp
                )

                Spacer(Modifier.weight(1f))

                TextButton(onClick = { /* Şifre sıfırlama */ }) {
                    Text(
                        "Şifremi Unuttum",
                        color = DarkGreen,
                        fontFamily = PoppinsFamily,
                        fontSize = 15.sp
                    )
                }
            }

            Spacer(Modifier.height(16.dp))
            Button(
                onClick = { /* Giriş yapma */ },
                modifier = Modifier.fillMaxWidth()
                    .padding(10.dp),
                shape = RoundedCornerShape(20.dp),
                colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                    containerColor = DarkGreen
                ),
                contentPadding = androidx.compose.material3.ButtonDefaults.ContentPadding,

            ) {
                Text("Giriş Yap", color = Color.White, fontFamily = PoppinsFamily, fontSize = 15.sp,
                    modifier = Modifier.padding(vertical = 5.dp))
                Icon(
                    painter = painterResource(R.drawable.ic_right_arrow),
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.padding(start = 10.dp)
                )
            }
            Spacer(Modifier.height(16.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    "Hesabın yok mu?",
                    color = LeafGreen,
                    fontFamily = PoppinsFamily,
                    fontSize = 15.sp
                )
                TextButton(onClick = { /* Kayıt olma */ }) {
                    Text(
                        "Kayıt Ol",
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
private fun LoginBackgroundDecorations(modifier: Modifier = Modifier) {
    Box(modifier = modifier) {
        // Sağ üst
        BotanicalDecoration(
            imageRes = R.drawable.leaf_3,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .offset(x = (-12).dp)
                .height(90.dp),
            opacity = 0.65f
        )
        // Sol üst
        BotanicalDecoration(
            imageRes = R.drawable.leaf_1,
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(top = 200.dp)
                .offset(x = (-40).dp)
                .height(90.dp),
            opacity = 0.65f
        )
        // Sağ alt

        BotanicalDecoration(
            imageRes = R.drawable.leaf_6,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .offset(x = 30.dp, y = (-30).dp)
                .height(90.dp),
            opacity = 0.45f
        )
        // Sol alt
        BotanicalDecoration(
            imageRes = R.drawable.leaf_5,
            modifier = Modifier
                .align(Alignment.BottomStart)
                .offset(x = (-25).dp, y = (-20).dp)
                .height(80.dp),
            opacity = 0.45f
        )
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    var email by remember { mutableStateOf("") }

    LoginScreen(
        email = email,
        onEmailChange = { email = it },
        passwordState = rememberTextFieldState()
    )
}