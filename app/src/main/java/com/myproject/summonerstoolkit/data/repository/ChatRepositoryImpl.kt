package com.myproject.summonerstoolkit.data.repository

import android.util.Log
import com.myproject.summonerstoolkit.R
import com.myproject.summonerstoolkit.data.remote.api.GlmApi
import com.myproject.summonerstoolkit.data.remote.dto.GlmChatRequest
import com.myproject.summonerstoolkit.data.remote.dto.GlmMessage
import com.myproject.summonerstoolkit.domain.model.ChatMessage
import com.myproject.summonerstoolkit.domain.model.MessageRole
import com.myproject.summonerstoolkit.domain.repository.ChatRepository
import com.myproject.summonerstoolkit.util.Constants
import com.myproject.summonerstoolkit.util.Resource
import com.myproject.summonerstoolkit.util.StringProvider
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException
import java.time.LocalDate
import javax.inject.Inject
import javax.inject.Named

class ChatRepositoryImpl @Inject constructor(
    private val glmApi: GlmApi,
    @Named("GlmApiKey") private val apiKey: String,
    private val stringProvider: StringProvider,
    private val remoteConfigRepository: RemoteConfigRepository
) : ChatRepository {

    override fun sendMessage(
        userMessage: String,
        conversationHistory: List<ChatMessage>
    ): Flow<Resource<String>> = flow {
        emit(Resource.Loading())

        try {
            val aiConfig = runCatching { remoteConfigRepository.getAiConfig() }.getOrNull()
            val messages = buildMessageList(userMessage, conversationHistory, aiConfig?.systemPrompt, aiConfig?.gamePatch, aiConfig?.season)

            val request = GlmChatRequest(
                model = aiConfig?.model ?: "llama-3.3-70b-versatile",
                messages = messages,
                temperature = aiConfig?.temperature ?: 0.7,
                maxTokens = aiConfig?.maxTokens ?: 2048
            )

            Log.d("ChatRepository", "Sending request to Groq API")

            val response = glmApi.chat(
                authorization = "Bearer $apiKey",
                request = request
            )

            if (response.error != null) {
                emit(Resource.Error(response.error.message ?: stringProvider.getString(R.string.error_api)))
                return@flow
            }

            val assistantMessage = response.choices?.firstOrNull()?.message?.content

            if (assistantMessage != null) {
                emit(Resource.Success(assistantMessage))
            } else {
                emit(Resource.Error(stringProvider.getString(R.string.error_no_response)))
            }
        } catch (e: HttpException) {
            val errorBody = e.response()?.errorBody()?.string()
            Log.e("ChatRepository", "HTTP Error: ${e.code()} - $errorBody")
            val errorMessage = when (e.code()) {
                401 -> stringProvider.getString(R.string.error_invalid_api_key)
                429 -> stringProvider.getString(R.string.error_rate_limit)
                500 -> stringProvider.getString(R.string.error_server)
                else -> stringProvider.getString(R.string.error_http, e.code())
            }
            emit(Resource.Error(errorMessage))
        } catch (e: IOException) {
            Log.e("ChatRepository", "Network Error: ${e.message}")
            emit(Resource.Error(stringProvider.getString(R.string.error_no_internet)))
        } catch (e: Exception) {
            Log.e("ChatRepository", "Error: ${e.message}", e)
            emit(Resource.Error(e.message ?: stringProvider.getString(R.string.error_generic)))
        }
    }

    private fun buildMessageList(
        userMessage: String,
        conversationHistory: List<ChatMessage>,
        remotePrompt: String? = null,
        remotePatch: String? = null,
        remoteSeason: String? = null
    ): List<GlmMessage> {
        val messages = mutableListOf<GlmMessage>()

        // Dynamic system prompt with current date and patch info
        val currentYear = LocalDate.now().year
        val currentPatch = remotePatch ?: Constants.CURRENT_PATCH
        val currentSeason = remoteSeason ?: Constants.CURRENT_SEASON

        // Prefer remote prompt (hot-updatable) over hardcoded one
        val basePrompt = remotePrompt?.takeIf { it.isNotBlank() }
            ?: stringProvider.getString(R.string.ai_system_prompt)
        val dynamicContext = """

📅 GÜNCEL BİLGİ:
- Bugünün tarihi: ${LocalDate.now()}
- Yıl: $currentYear
- Güncel Yama: $currentPatch
- Sezon: $currentSeason

⚠️ ÖNEMLİ: Eski meta bilgisi verme! Sadece $currentYear yılı ve Patch $currentPatch metasını kullan. 2023, 2024 gibi eski yılların metasını ASLA verme.
        """.trimIndent()

        messages.add(GlmMessage(role = "system", content = basePrompt + dynamicContext))

        // Conversation history (last 10 messages to stay within token limit)
        conversationHistory.takeLast(10).forEach { msg ->
            val role = when (msg.role) {
                MessageRole.USER -> "user"
                MessageRole.ASSISTANT -> "assistant"
                MessageRole.SYSTEM -> "system"
            }
            messages.add(GlmMessage(role = role, content = msg.content))
        }

        // Current user message
        messages.add(GlmMessage(role = "user", content = userMessage))

        return messages
    }
}
