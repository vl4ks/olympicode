package com.denisova.olympicode.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.lifecycle.ViewModelProvider
import com.denisova.olympicode.data.remote.ApiClient
import com.denisova.olympicode.data.repository.CodeExecutionRepository
import com.denisova.olympicode.data.repository.TaskRepository
import com.denisova.olympicode.data.repository.AiHintRepository

fun NavGraphBuilder.homeGraph(navController: NavHostController) {
    composable("home") {
        HomeScreen(navController)
    }

    composable("task_list/{difficulty}") { backStackEntry ->
        val difficulty = backStackEntry.arguments?.getString("difficulty") ?: "Easy"

        // Получаем первую задачу для уровня
        val task = TaskRepository().getTasksByDifficulty(difficulty).firstOrNull()
            ?: return@composable // или покажи ошибку

        // Создаём зависимости
        val codeExecutionRepo = CodeExecutionRepository(ApiClient.judge0Api)
        val aiHintRepo = AiHintRepository(ApiClient.aiApi)

        // Создаём ViewModel
        val viewModel: TaskViewModel = viewModel(
            factory = object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return TaskViewModel(codeExecutionRepo, aiHintRepo) as T
                }
            }
        )

        // Устанавливаем задачу
        viewModel.setTask(task)

        // Отображаем экран
        TaskScreen(viewModel = viewModel)
    }
}