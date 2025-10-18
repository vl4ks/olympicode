package com.denisova.olympicode.data.model

data class SubmissionRequest(
    val source_code: String,
    val language_id: Int = 54, // C++ (GCC 9.2.0)
    val stdin: String? = null
)

data class Status(
    val id: Int,
    val description: String
)

data class SubmissionResponse(
    val token: String
)

data class SubmissionResult(
    val token: String,
    val stdout: String?,
    val stderr: String?,
    val compile_output: String?,
    val exit_code: Int?,
    val status: Status?
)