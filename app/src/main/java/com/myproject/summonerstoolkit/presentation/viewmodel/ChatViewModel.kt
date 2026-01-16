package com.myproject.summonerstoolkit.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.myproject.summonerstoolkit.domain.model.ChatMessage
import com.myproject.summonerstoolkit.domain.model.ChatState
import com.myproject.summonerstoolkit.domain.model.MessageRole
import com.myproject.summonerstoolkit.domain.repository.ChatLimitRepository
import com.myproject.summonerstoolkit.domain.repository.ChatRepository
import com.myproject.summonerstoolkit.domain.repository.SubscriptionRepository
import com.myproject.summonerstoolkit.R
import com.myproject.summonerstoolkit.util.Resource
import com.myproject.summonerstoolkit.util.StringProvider
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val chatRepository: ChatRepository,
    private val chatLimitRepository: ChatLimitRepository,
    private val subscriptionRepository: SubscriptionRepository,
    private val stringProvider: StringProvider
) : ViewModel() {

    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages.asStateFlow()

    private val _chatState = MutableStateFlow<ChatState>(ChatState.Idle)
    val chatState: StateFlow<ChatState> = _chatState.asStateFlow()

    private val _inputText = MutableStateFlow("")
    val inputText: StateFlow<String> = _inputText.asStateFlow()

    val remainingMessages: StateFlow<Int> = chatLimitRepository.getRemainingMessages()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), ChatLimitRepository.FREE_DAILY_LIMIT)

    val canSendMessage: StateFlow<Boolean> = chatLimitRepository.canSendMessage()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), true)

    val isPremium: StateFlow<Boolean> = subscriptionRepository.isPremium()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    fun updateInputText(text: String) {
        _inputText.value = text
    }

    fun sendMessage(message: String = _inputText.value) {
        if (message.isBlank()) return

        viewModelScope.launch {
            // Check if user can send message (has remaining messages or is premium)
            val canSend = chatLimitRepository.canSendMessage().first()
            if (!canSend) {
                _chatState.value = ChatState.Error(stringProvider.getString(R.string.chat_limit_reached))
                return@launch
            }

            val userMessage = ChatMessage(
                role = MessageRole.USER,
                content = message.trim()
            )

            // Add user message to chat
            _messages.value = _messages.value + userMessage
            _inputText.value = ""
            _chatState.value = ChatState.Loading

            // Decrement message count (only affects free users)
            chatLimitRepository.decrementMessageCount()

            chatRepository.sendMessage(
                userMessage = message.trim(),
                conversationHistory = _messages.value.dropLast(1) // Exclude the message we just added
            ).collect { result ->
                when (result) {
                    is Resource.Loading -> {
                        _chatState.value = ChatState.Loading
                    }
                    is Resource.Success -> {
                        val assistantMessage = ChatMessage(
                            role = MessageRole.ASSISTANT,
                            content = result.data ?: ""
                        )
                        _messages.value = _messages.value + assistantMessage
                        _chatState.value = ChatState.Idle
                    }
                    is Resource.Error -> {
                        val errorMessage = ChatMessage(
                            role = MessageRole.ASSISTANT,
                            content = stringProvider.getString(R.string.chat_error_occurred, result.message ?: ""),
                            isError = true
                        )
                        _messages.value = _messages.value + errorMessage
                        _chatState.value = ChatState.Error(result.message ?: stringProvider.getString(R.string.error_unknown))
                    }
                }
            }
        }
    }

    fun addBonusMessages() {
        viewModelScope.launch {
            chatLimitRepository.addBonusMessages(ChatLimitRepository.REWARDED_AD_BONUS)
        }
    }

    fun clearChat() {
        _messages.value = emptyList()
        _chatState.value = ChatState.Idle
    }

    fun sendQuickPrompt(prompt: String) {
        sendMessage(prompt)
    }
}
