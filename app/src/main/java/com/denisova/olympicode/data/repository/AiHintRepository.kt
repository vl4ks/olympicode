package com.denisova.olympicode.data.repository

import com.denisova.olympicode.data.model.Task
import com.denisova.olympicode.data.remote.AiApi
import com.denisova.olympicode.data.remote.AiRequest
import com.denisova.olympicode.data.remote.Message

class AiHintRepository(
    private val aiApi: AiApi
) {

    suspend fun getHint(task: Task, userCode: String, userOutput: String?): String {
        val prompt = buildString {
            appendLine("Ты — наставник по олимпиадному программированию. Пользователь пытается решить задачу, но его код содержит ошибку.")
            appendLine("Твоя задача — дать **короткую, обучающую подсказку**, которая:")
            appendLine("- Не содержит готового кода.")
            appendLine("- Не раскрывает алгоритм полностью.")
            appendLine("- Указывает на типичную ошибку (например, переполнение, неправильные границы цикла, неверный формат ввода/вывода).")
            appendLine("- Помогает пользователю самому додуматься.")
            appendLine()
            appendLine("Задача: ${task.description}")
            appendLine("Правильный ответ на тест: ${task.testCases.first().expectedOutput}")
            appendLine("Код пользователя:")
            appendLine(userCode)
            appendLine("Вывод пользователя: ${userOutput ?: "ничего не вывел"}")
            appendLine()
            appendLine("Дай подсказку на русском языке, не более 2 предложений.")
        }

        val request = AiRequest(
            model = "deepseek-coder",
            messages = listOf(
                Message(role = "user", content = prompt)
            )
        )

        val response = aiApi.getHint(request)
        return if (response.isSuccessful && response.body() != null) {
            response.body()!!.choices.firstOrNull()?.message?.content?.trim() ?: "Не удалось получить подсказку."
        } else {
            "Ошибка при получении подсказки. Попробуй позже."
        }
    }
}