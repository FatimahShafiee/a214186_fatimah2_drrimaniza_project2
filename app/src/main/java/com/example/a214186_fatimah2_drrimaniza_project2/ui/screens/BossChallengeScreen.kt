package com.example.a214186_fatimah2_drrimaniza_project2.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.a214186_fatimah2_drrimaniza_project2.viewmodel.MissionViewModel

@Composable
fun BossChallengeScreen(
    missionViewModel: MissionViewModel,
    onViewProgressClick: () -> Unit
) {
    var answer by remember { mutableStateOf("") }
    var resultMessage by remember { mutableStateOf("") }
    var completed by remember { mutableStateOf(false) }

    val question = "What is the correct word for: gaining knowledge through study?"
    val correctAnswer = "LEARNING"
    val xpReward = 30

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text("Boss Challenge", style = MaterialTheme.typography.headlineSmall)

        Spacer(modifier = Modifier.height(8.dp))

        Text("Final challenge unlocked after reaching 50 XP.")

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(question, style = MaterialTheme.typography.titleMedium)

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = answer,
                    onValueChange = { answer = it.uppercase() },
                    label = { Text("Your answer") },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = !completed
                )

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = {
                        if (answer == correctAnswer) {
                            missionViewModel.completeMission("Boss Challenge", xpReward)
                            completed = true
                            resultMessage = "Boss defeated! +$xpReward XP saved."
                        } else {
                            resultMessage = "Not correct yet. Try again."
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = !completed
                ) {
                    Text(if (completed) "Boss Defeated ✅" else "Submit Answer")
                }

                if (resultMessage.isNotBlank()) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(resultMessage)
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = onViewProgressClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("View Progress")
        }
    }
}