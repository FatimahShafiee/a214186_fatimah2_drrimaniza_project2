package com.example.a214186_fatimah2_drrimaniza_project2.data

data class StudentUiState(

    val totalXp: Int = 0,
    val completedActivities: List<String> = emptyList(),

    val name: String = "",
    val studentId: String = "",
    val email: String = "",

    val age: String = "",
    val targetXp: String = "",

    val selectedGame: String = "",
    val selectedLevel: String = ""



)