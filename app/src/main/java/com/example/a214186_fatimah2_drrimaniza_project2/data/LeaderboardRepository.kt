package com.example.a214186_fatimah2_drrimaniza_project2.data

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class LeaderboardRepository {

    private val db = FirebaseFirestore.getInstance()

    fun updateLeaderboard(
        totalXp: Int,
        level: String,
        streak: Int
    ) {
        val user = FirebaseAuth.getInstance().currentUser ?: return

        val leaderboardUser = LeaderboardUser(
            name = user.email ?: "Unknown User",
            totalXp = totalXp,
            level = level,
            streak = streak
        )

        val userProfile = UserProfile(
            email = user.email ?: "Unknown User",
            totalXp = totalXp,
            level = level,
            streak = streak,
            lastUpdated = System.currentTimeMillis()
        )

        db.collection("leaderboard")
            .document(user.uid)
            .set(leaderboardUser)

        db.collection("users")
            .document(user.uid)
            .set(userProfile)
    }
}