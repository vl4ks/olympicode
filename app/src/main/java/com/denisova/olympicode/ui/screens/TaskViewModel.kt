package com.denisova.olympicode.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.denisova.olympicode.data.model.Task
import com.denisova.olympicode.data.repository.AiHintRepository
import com.denisova.olympicode.data.repository.CodeExecutionRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class TaskUiState(
    val task: Task? = null,
    val isChecking: Boolean = false,
    val resultMessage: String = "",
    val hint: String = "",
    val showHint: Boolean = false,
    val error: String? = null
)

class TaskViewModel(
    private val codeExecutionRepo: CodeExecutionRepository,
    private val aiHintRepo: AiHintRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(TaskUiState())
    val uiState: StateFlow<TaskUiState> = _uiState

    fun setTask(task: Task) {
        _uiState.value = _uiState.value.copy(task = task)
    }

    fun checkCode(userCode: String) {
        val task = _uiState.value.task ?: return
        if (userCode.isBlank()) {
            _uiState.value = _uiState.value.copy(
                error = "Код не может быть пустым"
            )
            return
        }

        viewModelScope.launch {
            var allPassed = true
            var firstOutput: String? = null

            // Проверяем на всех тестах
            for (testCase in task.testCases) {
                val result = codeExecutionRepo.executeCode(userCode, testCase.input)
                val output = result?.stdout?.trim()
                firstOutput = output ?: result?.stderr ?: "no output"

                if (output != testCase.expectedOutput.trim()) {
                    allPassed = false
                    break
                }
            }

            val message = if (allPassed) {
                "✅ Все тесты пройдены!"
            } else {
                "❌ Ошибка на тесте. Вывод: $firstOutput"
            }

            _uiState.value = _uiState.value.copy(
                isChecking = false,
                resultMessage = message,
                showHint = false
            )
        }
    }

    fun getHint(userCode: String) {
        val task = _uiState.value.task ?: return
        viewModelScope.launch {
            try {
                val userOutput = runCatching {
                    codeExecutionRepo.executeCode(userCode, task.testCases.first().input)?.stdout?.trim()
                }.getOrNull()

                val hint = aiHintRepo.getHint(task, userCode, userOutput)
                _uiState.value = _uiState.value.copy(
                    hint = hint,
                    showHint = true,
                    error = null
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = "Не удалось получить подсказку: ${e.message}",
                    showHint = false
                )
            }
        }
    }
}