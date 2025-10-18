package com.denisova.olympicode.domain.usecase

import com.denisova.olympicode.data.model.SubmissionResult
import com.denisova.olympicode.data.repository.CodeExecutionRepository

class ExecuteCodeUseCase(
    private val repository: CodeExecutionRepository
) {
    suspend operator fun invoke(sourceCode: String, stdin: String): SubmissionResult? {
        return repository.executeCode(sourceCode, stdin)
    }
}