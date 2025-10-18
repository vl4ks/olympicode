package com.denisova.olympicode.data.remote

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST

interface AiApi {

    @Headers("Content-Type: application/json")
    @POST("chat/completions")
    suspend fun getHint(@Body request: AiRequest): Response<AiResponse>
}