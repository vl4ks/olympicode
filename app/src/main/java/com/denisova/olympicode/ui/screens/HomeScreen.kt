package com.denisova.olympicode.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun HomeScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("OlympiCode", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(32.dp))

        DifficultyButton("Простой", "Easy", navController)
        DifficultyButton("Средний", "Medium", navController)
        DifficultyButton("Продвинутый", "Hard", navController)
        DifficultyButton("Олимпиадный", "Olympiad", navController)
    }
}

@Composable
fun DifficultyButton(label: String, difficulty: String, navController: NavController) {
    Button(
        onClick = { navController.navigate("task_list/$difficulty") },
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(label)
    }
    Spacer(modifier = Modifier.height(8.dp))
}