package com.denisova.olympicode

import androidx.lifecycle.viewmodel.compose.viewModel
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.denisova.olympicode.data.remote.ApiClient
import com.denisova.olympicode.data.repository.AiHintRepository
import com.denisova.olympicode.data.repository.CodeExecutionRepository
import com.denisova.olympicode.data.repository.TaskRepository
import com.denisova.olympicode.ui.screens.HomeScreen
import com.denisova.olympicode.ui.screens.TaskScreen
import com.denisova.olympicode.ui.screens.TaskViewModel
import com.denisova.olympicode.ui.theme.OlympiCodeTheme
import kotlinx.coroutines.runBlocking

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            OlympiCodeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    NavHost(navController = navController, startDestination = "home") {
                        composable("home") {
                            HomeScreen(navController)
                        }
                        composable("task_list/{difficulty}") { backStackEntry ->
                            val difficulty = backStackEntry.arguments?.getString("difficulty") ?: "Easy"
                            val task = TaskRepository().getTasksByDifficulty(difficulty).first()

                            // Создаём репозитории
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

                            LaunchedEffect(task) {
                                viewModel.setTask(task)
                            }

                            TaskScreen(viewModel = viewModel)
                        }
                    }
                }
            }
        }
    }
}