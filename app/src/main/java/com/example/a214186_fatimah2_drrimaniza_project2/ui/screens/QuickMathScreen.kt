package com.example.a214186_fatimah2_drrimaniza_project2.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.a214186_fatimah2_drrimaniza_project2.viewmodel.MissionViewModel

data class MathQuestion(
    val question: String,
    val answer: String
)

@Composable
fun QuickMathScreen(
    missionViewModel: MissionViewModel,
    onBackToMissionClick: () -> Unit,
    onViewProgressClick: () -> Unit
) {

    val questions = remember {
        listOf(
            MathQuestion("8 + 7", "15"),
            MathQuestion("12 - 5", "7"),
            MathQuestion("9 × 3", "27"),
            MathQuestion("20 ÷ 4", "5"),
            MathQuestion("14 + 9", "23"),
            MathQuestion("25 - 10", "15"),
            MathQuestion("7 × 8", "56"),
            MathQuestion("18 ÷ 3", "6"),
            MathQuestion("11 + 13", "24"),
            MathQuestion("30 - 12", "18")
        )
            .shuffled()
            .take(5)
    }

    var currentQuestionIndex by remember { mutableStateOf(0) }
    var score by remember { mutableStateOf(0) }
    var answer by remember { mutableStateOf("") }
    var quizCompleted by remember { mutableStateOf(false) }

    val currentQuestion = questions[currentQuestionIndex]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Top
    ) {

        Text(
            text = "Mathematics Practice",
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
                        style = MaterialTheme.typography.headlineMedium
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = answer,
                        onValueChange = { answer = it },
                        label = { Text("Enter Answer") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = {

                            if (answer.trim() == currentQuestion.answer) {
                                score++
                            }

                            answer = ""

                            if (currentQuestionIndex < questions.lastIndex) {
                                currentQuestionIndex++
                            } else {

                                val xpReward = score * 3 + 5

                                missionViewModel.completeMission(
                                    missionName = "Mathematics Practice",
                                    xpEarned = xpReward
                                )

                                quizCompleted = true
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Next Question")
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
                        text = "Quiz Completed 🎉",
                        style = MaterialTheme.typography.headlineSmall
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Score: $score / ${questions.size}"
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "XP Earned: ${score * 3 + 5}"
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