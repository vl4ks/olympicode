package com.denisova.olympicode.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import com.denisova.olympicode.data.model.Task
import com.denisova.olympicode.ui.components.CodeEditor
import kotlinx.coroutines.launch

@Composable
fun TaskScreen(viewModel: TaskViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    val scope = rememberCoroutineScope()
    var code by remember { mutableStateOf("") }

    val task = uiState.task ?: return

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(task.title, style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))
        Text("Описание:\n${task.description}")
        Spacer(modifier = Modifier.height(8.dp))
        Text("Пример ввода:\n${task.sampleInput}")
        Spacer(modifier = Modifier.height(4.dp))
        Text("Пример вывода:\n${task.sampleOutput}")

        Spacer(modifier = Modifier.height(16.dp))
        CodeEditor(
            value = TextFieldValue(code),
            onValueChange = { code = it.text },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))
        Row {
            Button(
                onClick = { viewModel.checkCode(code) },
                enabled = !uiState.isChecking
            ) {
                if (uiState.isChecking) {
                    CircularProgressIndicator(modifier = Modifier.size(24.dp))
                } else {
                    Text("Проверить")
                }
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(onClick = { viewModel.getHint(code) }) {
                Text("Подсказка")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
        if (uiState.resultMessage.isNotEmpty()) {
            Text(
                uiState.resultMessage,
                color = if (uiState.resultMessage.contains("✅")) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
            )
        }

        if (uiState.error != null) {
            Text(uiState.error ?: "", color = MaterialTheme.colorScheme.error)
        }

        if (uiState.showHint) {
            Spacer(modifier = Modifier.height(16.dp))
            Card {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("💡 Подсказка:", style = MaterialTheme.typography.titleMedium)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(uiState.hint)
                }
            }
        }
    }
}