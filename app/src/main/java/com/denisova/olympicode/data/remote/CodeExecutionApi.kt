package com.denisova.olympicode.data.remote

import com.denisova.olympicode.data.model.SubmissionRequest
import com.denisova.olympicode.data.model.SubmissionResponse
import com.denisova.olympicode.data.model.SubmissionResult
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface CodeExecutionApi {

    @POST("submissions")
    suspend fun submitCode(@Body request: SubmissionRequest): SubmissionResponse

    @GET("submissions/{token}")
    suspend fun getSubmissionResult(@Path("token") token: String): SubmissionResult
}