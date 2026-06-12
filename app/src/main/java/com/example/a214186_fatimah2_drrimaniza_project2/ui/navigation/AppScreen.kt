package com.example.a214186_fatimah2_drrimaniza_project2.ui.navigation

sealed class AppScreen(val route: String) {
    data object Home : AppScreen("home")
    data object ProfileForm : AppScreen("profile_form")
    data object Progress : AppScreen("progress")
    data object About : AppScreen("about")
}