package com.myproject.summonerstoolkit.domain.repository

import com.myproject.summonerstoolkit.domain.model.ChatMessage
import com.myproject.summonerstoolkit.util.Resource
import kotlinx.coroutines.flow.Flow

interface ChatRepository {
    fun sendMessage(
        userMessage: String,
        conversationHistory: List<ChatMessage>
    ): Flow<Resource<String>>
}
