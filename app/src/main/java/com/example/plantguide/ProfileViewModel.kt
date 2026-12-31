package com.example.plantguide

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.github.jan.supabase.auth.auth
import kotlinx.coroutines.launch
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.jsonPrimitive
import kotlinx.serialization.json.put

class ProfileViewModel : ViewModel() {
    var name by mutableStateOf("")
        private set

    var email by mutableStateOf("")
        private set

    var message by mutableStateOf("")
        private set

    fun load() {
        val user = supabase.auth.currentUserOrNull() ?: return
        name = user.userMetadata?.get("full_name")?.jsonPrimitive?.contentOrNull ?: ""
        email = user.email ?: ""
    }

    fun save(newName: String, newEmail: String) {
        viewModelScope.launch {
            try {
                val emailChanged = newEmail.trim() != email
                supabase.auth.updateUser {
                    data = buildJsonObject { put("full_name", newName.trim()) }
                    if (emailChanged) this.email = newEmail.trim()
                }
                load()

                message = if (emailChanged && email != newEmail.trim())
                    "Onay için e-postanızı kontrol ediniz."
                else
                    "Profil güncellendi."
            } catch (e :Exception){
                Log.e("Profile", "Güncelleme Hatası")
                message = "Profil Güncellenemedi."
             }
        }
    }
    fun clearMessage() { message = "" }

}