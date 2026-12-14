package com.example.plantguide.ui.screens.assistant.components

import android.content.Context
import android.net.Uri
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

const val KEY_CAPTURED_IMAGE = "captured_image_path"

suspend fun copyUriToCacheFile(context: Context, uri: Uri): String? =
    withContext(Dispatchers.IO) {
        runCatching {
            val dir = File(context.cacheDir, "picked_images").apply { mkdirs() }
            val outFile = File(dir, "picked_${System.currentTimeMillis()}.jpg")
            context.contentResolver.openInputStream(uri)?.use { input ->
                FileOutputStream(outFile).use { output -> input.copyTo(output) }
            }
            outFile.absolutePath
        }.getOrNull()
    }