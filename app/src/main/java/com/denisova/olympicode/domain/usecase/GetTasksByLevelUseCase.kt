package com.denisova.olympicode.domain.usecase

import com.denisova.olympicode.data.model.Task
import com.denisova.olympicode.data.repository.TaskRepository

class GetTasksByLevelUseCase(
    private val repository: TaskRepository
) {
    operator fun invoke(difficulty: String): List<Task> {
        return repository.getTasksByDifficulty(difficulty)
    }
}