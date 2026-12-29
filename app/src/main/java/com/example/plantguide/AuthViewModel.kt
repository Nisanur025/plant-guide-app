package com.example.plantguide

import android.util.Log
import androidx.lifecycle.viewModelScope
import io.github.jan.supabase.auth.auth
import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import io.github.jan.supabase.auth.exception.AuthErrorCode
import io.github.jan.supabase.auth.exception.AuthRestException
import io.github.jan.supabase.auth.providers.builtin.Email
import io.ktor.client.plugins.HttpRequestTimeoutException
import kotlinx.coroutines.launch
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

class AuthViewModel : ViewModel() {

    var message by mutableStateOf("")
        private set
    var isLoading by mutableStateOf(false)
        private set

    fun signUp(adSoyad: String, mail: String, sifre: String, onSuccess: () -> Unit) {
        if (isLoading) return
        isLoading = true
        message = "Kayıt yapılıyor..."

        viewModelScope.launch {
            try {
                supabase.auth.signUpWith(Email) {
                    email = mail.trim()
                    password = sifre
                    data = buildJsonObject { put("full_name", adSoyad.trim()) }
                }
                message = ""
            } catch (e: Exception) {
                Log.e("Auth", "Kayıt hatası", e)
                message = when {
                    e is HttpRequestTimeoutException ->
                        "Sunucu geç yanıt verdi. Hesabın oluşmuş olabilir, giriş yapmayı dene."

                    e is AuthRestException && e.errorCode == AuthErrorCode.UserAlreadyExists ->
                        "Bu e-posta zaten kayıtlı."

                    e is AuthRestException && e.errorCode == AuthErrorCode.OverEmailSendRateLimit ->
                        "Çok fazla deneme yapıldı. Biraz sonra tekrar dene."

                    else -> "Kayıt olunamadı. Bilgilerini kontrol et."
                }
                return@launch
            } finally {
                isLoading = false
            }
            onSuccess()
        }
    }

    fun signIn(mail: String, sifre: String, onSuccess: () -> Unit) {
        viewModelScope.launch {
            try {
                supabase.auth.signInWith(Email) {
                    email = mail.trim()
                    password = sifre
                }
                supabase.auth.signOut()
                message = ""
                onSuccess()
            } catch (e: Exception) {
                Log.e("Auth", "Giriş hatası", e)
                message = "Giriş yapılamadı. E-posta veya şifreni kontrol et."
            }
        }
    }
}