package com.denisova.olympicode.data.remote

import com.google.gson.annotations.SerializedName

data class AiRequest(
    val model: String,
    val messages: List<Message>,
    val temperature: Float = 0.3f
)

data class Message(
    val role: String,
    val content: String
)

data class AiResponse(
    val choices: List<Choice>
)

data class Choice(
    @SerializedName("message")
    val message: AiMessage
)

data class AiMessage(
    val content: String
)