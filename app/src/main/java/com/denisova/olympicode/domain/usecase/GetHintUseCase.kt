package com.denisova.olympicode.domain.usecase

import com.denisova.olympicode.data.model.Task
import com.denisova.olympicode.data.repository.AiHintRepository

class GetHintUseCase(
    private val repository: AiHintRepository
) {
    suspend operator fun invoke(task: Task, userCode: String, userOutput: String?): String {
        return repository.getHint(task, userCode, userOutput)
    }
}