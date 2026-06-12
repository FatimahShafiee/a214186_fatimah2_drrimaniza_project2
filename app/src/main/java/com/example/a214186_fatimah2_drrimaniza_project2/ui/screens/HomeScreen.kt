package com.example.a214186_fatimah2_drrimaniza_project2.ui.screens

import androidx.compose.runtime.Composable
import com.example.a214186_fatimah2_drrimaniza_project2.SmartLearningHome
import com.example.a214186_fatimah2_drrimaniza_project2.viewmodel.MissionViewModel
import com.example.a214186_fatimah2_drrimaniza_project2.viewmodel.StudentViewModel

@Composable
fun HomeScreen(
    studentViewModel: StudentViewModel,
    missionViewModel: MissionViewModel,
    onStartClick: () -> Unit,
    onAboutClick: () -> Unit,
    onGameDetailClick: (String) -> Unit
)

{
    SmartLearningHome(
        studentViewModel = studentViewModel,
        missionViewModel = missionViewModel,
        onStartLearningPath = onStartClick,
        onOpenAbout = onAboutClick
    )
}