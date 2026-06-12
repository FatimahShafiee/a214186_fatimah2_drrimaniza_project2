package com.example.a214186_fatimah2_drrimaniza_project2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.a214186_fatimah2_drrimaniza_project2.data.MissionDatabase
import com.example.a214186_fatimah2_drrimaniza_project2.data.MissionRepository
import com.example.a214186_fatimah2_drrimaniza_project2.viewmodel.MissionViewModel
import com.example.a214186_fatimah2_drrimaniza_project2.viewmodel.MissionViewModelFactory
import com.example.a214186_fatimah2_drrimaniza_project2.viewmodel.StudentViewModel
import com.example.a214186_fatimah2_drrimaniza_project2.ui.screens.AuthScreen
import com.google.firebase.auth.FirebaseAuth
import androidx.compose.runtime.*


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {

            val auth = FirebaseAuth.getInstance()

            var isLoggedIn by remember {
                mutableStateOf(auth.currentUser != null)
            }

            val studentViewModel: StudentViewModel = viewModel()

            val database = MissionDatabase.getDatabase(applicationContext)
            val repository = MissionRepository(database.missionDao())

            val missionViewModel: MissionViewModel = viewModel(
                factory = MissionViewModelFactory(repository)
            )

            if (isLoggedIn) {

                AppNavigation(
                    studentViewModel = studentViewModel,
                    missionViewModel = missionViewModel,
                    onLogout = {
                        missionViewModel.resetWeeklyProgress()
                        FirebaseAuth.getInstance().signOut()
                        isLoggedIn = false
                    }
                )

            } else {

                AuthScreen(
                    onAuthSuccess = {
                        isLoggedIn = true
                    }
                )

            }
        }
    }
}