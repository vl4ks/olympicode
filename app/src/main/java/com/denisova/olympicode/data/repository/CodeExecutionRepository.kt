package com.denisova.olympicode.data.repository

import com.denisova.olympicode.data.model.SubmissionRequest
import com.denisova.olympicode.data.model.SubmissionResult
import com.denisova.olympicode.data.remote.CodeExecutionApi
import kotlinx.coroutines.delay

class CodeExecutionRepository(
    private val api: CodeExecutionApi
) {

    suspend fun executeCode(sourceCode: String, stdin: String): SubmissionResult? {
        val request = SubmissionRequest(
            source_code = sourceCode,
            stdin = stdin
        )

        val response = api.submitCode(request)
        var result: SubmissionResult? = null
        var attempts = 0
        while (attempts < 10) {
            result = api.getSubmissionResult(response.token)
            if (result.status?.id != 1 && result.status?.id != 2) break
            delay(500)
            attempts++
        }
        return result
    }
}