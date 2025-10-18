package com.denisova.olympicode.data.model

data class Task(
    val id: Int,
    val title: String,
    val description: String,
    val difficulty: String, // "Easy", "Medium", "Hard", "Olympiad"
    val sampleInput: String,
    val sampleOutput: String,
    val testCases: List<TestCase>,
    val solutionCode: String // для ИИ-подсказок
)

data class TestCase(
    val input: String,
    val expectedOutput: String
)