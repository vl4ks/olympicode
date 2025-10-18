package com.denisova.olympicode.data.remote

import okhttp3.Interceptor
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {
    private const val JUDGE0_URL = "https://ce.judge0.com/"
    private const val DEEPSEEK_API_URL = "https://api.deepseek.com/"

    val judge0Api: CodeExecutionApi by lazy {
        Retrofit.Builder()
            .baseUrl(JUDGE0_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(CodeExecutionApi::class.java)
    }

    private val deepseekClient = OkHttpClient.Builder()
        .addInterceptor(Interceptor { chain ->
            val request = chain.request().newBuilder()
                .addHeader("Authorization", "")
                .addHeader("Content-Type", "application/json")
                .build()
            chain.proceed(request)
        })
        .build()

    val aiApi: AiApi by lazy {
        Retrofit.Builder()
            .baseUrl(DEEPSEEK_API_URL)
            .client(deepseekClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(AiApi::class.java)
    }
}