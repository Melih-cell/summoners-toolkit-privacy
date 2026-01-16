package com.myproject.summonerstoolkit.domain.model

import java.util.UUID

data class ChatMessage(
    val id: String = UUID.randomUUID().toString(),
    val role: MessageRole,
    val content: String,
    val timestamp: Long = System.currentTimeMillis(),
    val isError: Boolean = false
)

enum class MessageRole {
    USER,
    ASSISTANT,
    SYSTEM
}

sealed class ChatState {
    data object Idle : ChatState()
    data object Loading : ChatState()
    data class Success(val response: String) : ChatState()
    data class Error(val message: String) : ChatState()
}

// Predefined quick prompts for LoL
data class QuickPrompt(
    val icon: String,
    val title: String,
    val prompt: String
)

object LoLQuickPrompts {
    val prompts = listOf(
        QuickPrompt(
            icon = "⚔️",
            title = "Build Önerisi",
            prompt = "Bana şu an meta'da en güçlü ADC şampiyonları ve onlar için en iyi build'leri söyler misin?"
        ),
        QuickPrompt(
            icon = "🛡️",
            title = "Counter Taktik",
            prompt = "Yasuo'ya karşı hangi şampiyonlar iyi gelir ve nasıl oynamalıyım?"
        ),
        QuickPrompt(
            icon = "📈",
            title = "Rank Yükselme",
            prompt = "Gold'dan Platinum'a çıkmak için en etkili stratejiler neler?"
        ),
        QuickPrompt(
            icon = "🎯",
            title = "Jungle Pathing",
            prompt = "Lee Sin için optimal jungle pathing ve gank zamanlamaları neler?"
        ),
        QuickPrompt(
            icon = "🤝",
            title = "Takım Kompozisyonu",
            prompt = "Engage takım kompozisyonu için hangi şampiyonları seçmeliyim?"
        ),
        QuickPrompt(
            icon = "💡",
            title = "Lane Kontrolü",
            prompt = "Wave management ve freeze tekniklerini açıklar mısın?"
        )
    )
}
