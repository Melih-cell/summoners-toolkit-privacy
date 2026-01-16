package com.myproject.summonerstoolkit.data.remote.api

import com.myproject.summonerstoolkit.data.remote.dto.GlmChatRequest
import com.myproject.summonerstoolkit.data.remote.dto.GlmChatResponse
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST

interface GlmApi {

    @POST("openai/v1/chat/completions")
    suspend fun chat(
        @Header("Authorization") authorization: String,
        @Body request: GlmChatRequest
    ): GlmChatResponse

    companion object {
        // Groq API endpoint (OpenAI compatible)
        const val BASE_URL = "https://api.groq.com/"
    }
}
