package com.example.plantguide.ui.screens.profile.components

import android.content.Context
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.plantguide.R
import com.example.plantguide.ui.theme.CreamBg
import com.example.plantguide.ui.theme.DarkGreen
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

@Composable
fun ProfileCard(
    name: String,
    email: String,
    subtitle: String,
    avatarUri: Uri?,
    onEditClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 24.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        ProfileAvatar(avatarUri)

        Spacer(Modifier.width(16.dp))

        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = name,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1B4D1B)
                )
                Spacer(Modifier.width(6.dp))
                Icon(
                    painter = painterResource(R.drawable.ic_leaf),
                    contentDescription = null,
                    tint = DarkGreen,
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(Modifier.height(2.dp))

            Text(
                text = email,
                fontSize = 13.sp,
                color = Color(0xFF6B6B5E)
            )

            Spacer(Modifier.height(2.dp))

            Text(
                text = subtitle,
                fontSize = 14.sp,
                color = Color(0xFF6B6B5E)
            )

            Spacer(Modifier.height(14.dp))

            Surface(
                onClick = onEditClick,
                shape = RoundedCornerShape(50),
                color = Color(0xFFDDE8D0),
                border = BorderStroke(1.dp, Color(0xFFB9CBA5))
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 18.dp, vertical = 9.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_edit),
                        contentDescription = null,
                        tint = Color(0xFF1B4D1B),
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = "Profili Düzenle",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF1B4D1B)
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditProfileSheet(
    name: String,
    email: String,
    avatarUri: Uri?,
    onDismiss: () -> Unit,
    onSave: (name: String, email: String, avatarUri: Uri?) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope = rememberCoroutineScope()

    val nameState = rememberTextFieldState(initialText = name)
    val emailState = rememberTextFieldState(initialText = email)
    var pickedUri by rememberSaveable { mutableStateOf(avatarUri) }

    val context = LocalContext.current

    val photoPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            scope.launch {
                val copied = withContext(Dispatchers.IO) { copyToInternalStorage(context, uri) }
                if (copied != null) pickedUri = copied
            }
        }
    }

    ModalBottomSheet(onDismissRequest = onDismiss, sheetState = sheetState, containerColor = CreamBg) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .navigationBarsPadding()
                .imePadding()
                .padding(bottom = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(104.dp)
                    .clickable {
                        photoPicker.launch(
                            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                        )
                    }
            ) {
                // Çerçeve + zemin + fotoğraf
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .border(3.dp, Color(0xFFB9CBA5), CircleShape)
                        .padding(6.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFDCE6CF))
                ) {
                    AsyncImage(
                        model = pickedUri ?: R.drawable.girl,
                        contentDescription = "Profil fotoğrafı",
                        contentScale = if (pickedUri == null) ContentScale.Fit else ContentScale.Crop,
                        alignment = if (pickedUri == null) Alignment.BottomCenter else Alignment.Center,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                // Düzenle rozeti
                Icon(
                    painter = painterResource(R.drawable.ic_edit),
                    contentDescription = "Fotoğrafı değiştir",
                    tint = Color.White,
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .size(30.dp)
                        .border(2.dp, CreamBg, CircleShape)
                        .background(Color(0xFF1B4D1B), CircleShape)
                        .padding(7.dp)
                )
            }

            OutlinedTextField(
                state = nameState,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Ad Soyad") },
                lineLimits = TextFieldLineLimits.SingleLine,
                shape = RoundedCornerShape(20.dp)
            )

            OutlinedTextField(
                state = emailState,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("E-Posta") },
                lineLimits = TextFieldLineLimits.SingleLine,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                shape = RoundedCornerShape(20.dp)
            )

            Button(
                onClick = {
                    onSave(nameState.text.toString(), emailState.text.toString(), pickedUri)
                    onDismiss()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1B4D1B))
            ) { Text("Kaydet") }
        }
    }
}

@Composable
private fun ProfileAvatar(avatarUri: Uri?) {
    val circleSize = 100.dp
    val boxSize = 124.dp

    Box(modifier = Modifier.size(boxSize)) {
        SparkLines(
            modifier = Modifier.fillMaxSize(),
            circleRadius = circleSize / 2
        )

        Box(
            modifier = Modifier
                .size(circleSize)
                .align(Alignment.BottomEnd)
                .border(2.dp, Color(0xFFE9EFDF), CircleShape)
                .padding(4.dp)
                .clip(CircleShape)
                .background(Color(0xFFDCE6CF))
        ) {
            AsyncImage(
                model = avatarUri ?: R.drawable.girl,
                contentDescription = "Profil fotoğrafı",
                contentScale = if (avatarUri == null) ContentScale.Fit else ContentScale.Crop,
                alignment = if (avatarUri == null) Alignment.BottomCenter else Alignment.Center,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}
fun copyToInternalStorage(context: Context, uri: Uri): Uri? = runCatching {
    val file = File(context.filesDir, "avatar_${System.currentTimeMillis()}.jpg")
    context.contentResolver.openInputStream(uri)?.use { input ->
        file.outputStream().use { input.copyTo(it) }
    }
    Uri.fromFile(file)
}.getOrNull()