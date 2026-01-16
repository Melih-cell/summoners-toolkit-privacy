package com.myproject.summonerstoolkit.data.remote.dto

import com.google.gson.annotations.SerializedName

// Request DTOs
data class GlmChatRequest(
    @SerializedName("model")
    val model: String = "llama-3.3-70b-versatile", // Groq Llama 3.3 70B
    @SerializedName("messages")
    val messages: List<GlmMessage>,
    @SerializedName("temperature")
    val temperature: Double = 0.7,
    @SerializedName("max_tokens")
    val maxTokens: Int = 2048,
    @SerializedName("stream")
    val stream: Boolean = false
)

data class GlmMessage(
    @SerializedName("role")
    val role: String, // "system", "user", "assistant"
    @SerializedName("content")
    val content: String
)

// Response DTOs
data class GlmChatResponse(
    @SerializedName("id")
    val id: String?,
    @SerializedName("created")
    val created: Long?,
    @SerializedName("model")
    val model: String?,
    @SerializedName("choices")
    val choices: List<GlmChoice>?,
    @SerializedName("usage")
    val usage: GlmUsage?,
    @SerializedName("error")
    val error: GlmError?
)

data class GlmChoice(
    @SerializedName("index")
    val index: Int,
    @SerializedName("message")
    val message: GlmMessage?,
    @SerializedName("finish_reason")
    val finishReason: String?
)

data class GlmUsage(
    @SerializedName("prompt_tokens")
    val promptTokens: Int,
    @SerializedName("completion_tokens")
    val completionTokens: Int,
    @SerializedName("total_tokens")
    val totalTokens: Int
)

data class GlmError(
    @SerializedName("code")
    val code: String?,
    @SerializedName("message")
    val message: String?
)
