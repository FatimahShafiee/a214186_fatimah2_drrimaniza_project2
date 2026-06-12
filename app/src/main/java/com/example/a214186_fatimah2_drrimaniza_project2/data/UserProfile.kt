package com.example.a214186_fatimah2_drrimaniza_project2.data

data class UserProfile(
    val email: String = "",
    val totalXp: Int = 0,
    val level: String = "",
    val streak: Int = 0,
    val lastUpdated: Long = System.currentTimeMillis()
)