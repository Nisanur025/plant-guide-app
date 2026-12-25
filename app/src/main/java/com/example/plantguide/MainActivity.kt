package com.example.plantguide

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import com.example.plantguide.ui.screens.MainScreen
import com.example.plantguide.ui.theme.PlantGuideTheme

class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setTheme(R.style.Theme_PlantGuide)
        enableEdgeToEdge() //durum çubuğunu
        setContent {
            PlantGuideTheme {
                MainScreen()
            }
        }
    }
}