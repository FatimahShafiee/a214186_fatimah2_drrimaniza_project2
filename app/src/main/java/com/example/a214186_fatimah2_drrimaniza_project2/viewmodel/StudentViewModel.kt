package com.example.a214186_fatimah2_drrimaniza_project2.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.a214186_fatimah2_drrimaniza_project2.data.StudentUiState

class StudentViewModel : ViewModel() {

    var uiState by mutableStateOf(StudentUiState())
        private set

    fun updateName(newName: String) {
        uiState = uiState.copy(name = newName)
    }

    fun updateStudentId(studentId: String) {
        uiState = uiState.copy(studentId = studentId)
    }

    fun updateAge(age: String) {
        uiState = uiState.copy(age = age)
    }

    fun updateTargetXp(newTargetXp: String) {
        uiState = uiState.copy(targetXp = newTargetXp)
    }

    fun updateGame(game: String) {
        uiState = uiState.copy(selectedGame = game)
    }

    fun updateLevel(level: String) {
        uiState = uiState.copy(selectedLevel = level)
    }

    fun updateTotalXp(totalXp: Int) {
        uiState = uiState.copy(totalXp = totalXp)
    }

    fun addCompletedActivity(activity: String) {
        uiState = uiState.copy(
            completedActivities = uiState.completedActivities + activity
        )
    }

    fun resetData() {
        uiState = StudentUiState()
    }
}