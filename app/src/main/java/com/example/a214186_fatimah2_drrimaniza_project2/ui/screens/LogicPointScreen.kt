package com.example.a214186_fatimah2_drrimaniza_project2.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.a214186_fatimah2_drrimaniza_project2.viewmodel.MissionViewModel

data class LogicQuestion(
    val question: String,
    val correctAnswer: String,
    val hint: String
)

@Composable
fun LogicPointScreen(
    missionViewModel: MissionViewModel,
    onBackToMissionClick: () -> Unit,
    onViewProgressClick: () -> Unit
) {
    val questions = remember {
        listOf(
            LogicQuestion("2, 4, 8, 16, ?", "32", "Double each time"),
            LogicQuestion("3, 6, 9, 12, ?", "15", "Add 3"),
            LogicQuestion("1, 4, 9, 16, ?", "25", "Square numbers"),
            LogicQuestion("10, 20, 30, 40, ?", "50", "Add 10"),
            LogicQuestion("5, 10, 20, 40, ?", "80", "Double each time"),
            LogicQuestion("2, 6, 18, ?", "54", "Multiply by 3"),
            LogicQuestion("100, 90, 80, ?", "70", "Subtract 10"),
            LogicQuestion("1, 2, 4, 8, ?", "16", "Double each time"),
            LogicQuestion("7, 14, 21, ?", "28", "Add 7"),
            LogicQuestion("11, 22, 33, ?", "44", "Add 11")
        )
            .shuffled()
            .take(5)
    }


    var currentQuestionIndex by remember { mutableStateOf(0) }
    var score by remember { mutableStateOf(0) }
    var answer by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    var quizCompleted by remember { mutableStateOf(false) }

    val currentQuestion = questions[currentQuestionIndex]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "Critical Thinking Practice",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Question ${currentQuestionIndex + 1} of ${questions.size}",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (!quizCompleted) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(8.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = currentQuestion.question,
                        style = MaterialTheme.typography.headlineSmall
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Hint: ${currentQuestion.hint}",
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = answer,
                        onValueChange = { answer = it },
                        label = { Text("Enter answer") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = {
                            if (answer.trim() == currentQuestion.correctAnswer) {
                                score++
                                message = "Correct"
                            } else {
                                message = "Incorrect"
                            }

                            answer = ""

                            if (currentQuestionIndex < questions.lastIndex) {
                                currentQuestionIndex++
                            } else {
                                val xpReward = score * 4 + 5

                                missionViewModel.completeMission(
                                    missionName = "Critical Thinking Practice",
                                    xpEarned = xpReward
                                )

                                quizCompleted = true
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Next Question")
                    }

                    if (message.isNotBlank()) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Previous answer: $message",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        } else {
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(8.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "Thinking Practice Completed 🎉",
                        style = MaterialTheme.typography.headlineSmall
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Score: $score / ${questions.size}"
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "XP Earned: ${score * 4 + 5}"
                    )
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

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = onBackToMissionClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back to Learning Paths")
        }
    }
}