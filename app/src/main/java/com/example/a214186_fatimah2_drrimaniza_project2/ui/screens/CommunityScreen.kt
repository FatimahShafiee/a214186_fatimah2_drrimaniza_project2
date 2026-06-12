package com.example.a214186_fatimah2_drrimaniza_project2.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.a214186_fatimah2_drrimaniza_project2.data.LeaderboardUser
import com.example.a214186_fatimah2_drrimaniza_project2.viewmodel.MissionViewModel
import com.example.a214186_fatimah2_drrimaniza_project2.viewmodel.StudentViewModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query

@Composable
fun CommunityScreen(
    studentViewModel: StudentViewModel,
    missionViewModel: MissionViewModel,
    onBackClick: () -> Unit
) {
    val db = FirebaseFirestore.getInstance()
    val currentUser = FirebaseAuth.getInstance().currentUser
    val currentEmail = currentUser?.email ?: ""

    val totalXp by missionViewModel.totalXp.collectAsState()
    val streakDays by missionViewModel.streakDays.collectAsState()

    var leaderboard by remember { mutableStateOf<List<LeaderboardUser>>(emptyList()) }
    var message by remember { mutableStateOf("") }

    fun loadLeaderboard() {
        db.collection("leaderboard")
            .orderBy("totalXp", Query.Direction.DESCENDING)
            .get()
            .addOnSuccessListener { result ->
                leaderboard = result.documents.mapNotNull {
                    it.toObject(LeaderboardUser::class.java)
                }
            }
            .addOnFailureListener {
                message = "Failed to load leaderboard."
            }
    }

    LaunchedEffect(Unit) {
        loadLeaderboard()
    }

    val level = when {
        totalXp >= 200 -> "Master"
        totalXp >= 100 -> "Scholar"
        totalXp >= 50 -> "Explorer"
        else -> "Beginner"
    }

    val myRankIndex = leaderboard.indexOfFirst {
        it.name == currentEmail
    }

    val myRankText = if (myRankIndex >= 0) {
        "#${myRankIndex + 1}"
    } else {
        "Not ranked yet"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        Text(
            text = "Community Leaderboard",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Compare your progress with other learners.",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(18.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            ),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Column(
                modifier = Modifier.padding(18.dp)
            ) {
                Text(
                    text = "⭐ My Community Rank",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text("Email: ${currentUser?.email ?: "Not logged in"}")
                Text("Rank: $myRankText")
                Text("Level: $level")
                Text("Total XP: $totalXp")
                Text("Study Streak: $streakDays Days")

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Your progress is updated after completing learning activities.",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Top Learners",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (leaderboard.isEmpty()) {
            Text("No learner records available yet.")
        } else {
            leaderboard.forEachIndexed { index, user ->
                val isCurrentUser = user.name == currentEmail

                val rank = when (index) {
                    0 -> "🥇"
                    1 -> "🥈"
                    2 -> "🥉"
                    else -> "#${index + 1}"
                }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 10.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isCurrentUser)
                            MaterialTheme.colorScheme.secondaryContainer
                        else
                            MaterialTheme.colorScheme.surface
                    ),
                    elevation = CardDefaults.cardElevation(5.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp)
                    ) {
                        Text(
                            text = if (isCurrentUser)
                                "$rank ${user.name} ⭐ You"
                            else
                                "$rank ${user.name}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text("XP: ${user.totalXp}")
                        Text("Level: ${user.level}")
                        Text("Streak: ${user.streak} Days")
                    }
                }
            }
        }

        if (message.isNotBlank()) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(message)
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = { loadLeaderboard() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Refresh Leaderboard")
        }

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedButton(
            onClick = onBackClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back")
        }

        Spacer(modifier = Modifier.height(30.dp))
    }
}