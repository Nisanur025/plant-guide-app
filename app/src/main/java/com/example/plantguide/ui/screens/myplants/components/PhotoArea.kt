package com.example.plantguide.ui.screens.myplants.components

import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.plantguide.R

@Composable
fun PhotoArea(uri: Uri?, onTakePhoto: () -> Unit) {
    Box(
        Modifier
            .fillMaxWidth()
            .height(148.dp)
            .clip(RoundedCornerShape(22.dp))
            .background(
                if (uri == null) Brush.linearGradient(listOf(Color(0xFFE8E4D6), Color(0xFFE8E4D6)))
                else Brush.linearGradient(listOf(Color(0xFFA3B89A), Color(0xFF4A6B50)))
            ),
        contentAlignment = Alignment.Center,
    ) {
        if (uri == null) {
            FilledTonalButton(onClick = onTakePhoto) { Text("Fotoğraf çek") }
        } else {
            Icon(
                painter = painterResource(R.drawable.ic_eco),
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(40.dp),
            )
            Button(
                onClick = onTakePhoto,
                modifier = Modifier.align(Alignment.BottomEnd).padding(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White,
                    contentColor = Color(0xFF2F3B30),
                ),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_camera),
                    contentDescription = null,
                    modifier = Modifier.size(16.dp),
                )
                Spacer(Modifier.width(6.dp))
                Text("Yeniden çek", style = MaterialTheme.typography.labelMedium)
            }
        }
    }
}