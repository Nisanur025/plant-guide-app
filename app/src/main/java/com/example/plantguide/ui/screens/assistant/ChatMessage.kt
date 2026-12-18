package com.example.plantguide.ui.screens.assistant

enum class Sender{Bot, User}
data class ChatMessage(
    val id : Long,
    val sender : Sender,
    val text:String = "",
    val title : String? = null, // öneri kartlı başlığı
    val bullets: List<String> = emptyList(), // öneri maddeleri
    val showAvatar: Boolean = false,
    val imagePaths: List<String> = emptyList()  // Gönderilen fotoğraf
)
// Örnek veri
val sampleMessages = listOf(
    ChatMessage(1, Sender.Bot, "Merhaba İrem! Bitkilerle ilgili ne sormak istersin? Yaprak fotoğrafı da gönderebilirsin", showAvatar = true),
    ChatMessage(2, Sender.User, "Limon ağacımın yaprakları hafif sarardı, ne yapmalıyım?"),
    ChatMessage(
        id = 3, sender = Sender.Bot,
        title = "Limon ağacı yaprak sararması için öneriler:",
        bullets = listOf(
            "Sulama sıklığını kontrol et (toprak nemi)",
            "Güneş ışığını artır (günde en az 6 saat doğrudan ışık)",
            "Demir/magnezyum takviyesi yap (besin eksikliği olabilir)",
            "Yaprakları zararlılar için kontrol et"
        )
    )
)