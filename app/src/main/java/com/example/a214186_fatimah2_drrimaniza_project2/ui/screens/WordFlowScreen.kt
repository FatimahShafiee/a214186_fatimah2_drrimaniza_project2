package com.example.a214186_fatimah2_drrimaniza_project2.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.a214186_fatimah2_drrimaniza_project2.viewmodel.MissionViewModel

data class VocabularyQuestion(
    val scrambledWord: String,
    val correctAnswer: String,
    val hint: String
)

@Composable
fun WordFlowScreen(
    missionViewModel: MissionViewModel,
    onBackToMissionClick: () -> Unit,
    onViewProgressClick: () -> Unit
)

{
    val questions = remember {
        listOf(
            VocabularyQuestion("ELPPA", "APPLE", "A fruit"),
            VocabularyQuestion("ECNEICS", "SCIENCE", "A school subject"),
            VocabularyQuestion("RETUPMOC", "COMPUTER", "Used for coding"),
            VocabularyQuestion("NOITACUDE", "EDUCATION", "The process of learning"),
            VocabularyQuestion("GNINRAEL", "LEARNING", "Gaining knowledge"),
            VocabularyQuestion("LOOHCS", "SCHOOL", "Place to study"),
            VocabularyQuestion("REHCAET", "TEACHER", "Person who teaches"),
            VocabularyQuestion("KOOB", "BOOK", "Used for reading"),
            VocabularyQuestion("TNEDUTS", "STUDENT", "Person who studies"),
            VocabularyQuestion("EGDEWLONK", "KNOWLEDGE", "Information and skills")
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
            text = "English Vocabulary Practice",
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
                        text = currentQuestion.scrambledWord,
                        style = MaterialTheme.typography.headlineMedium
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Hint: ${currentQuestion.hint}",
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = answer,
                        onValueChange = { answer = it.uppercase() },
                        label = { Text("Enter correct word") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = {
                            if (answer.trim().uppercase() == currentQuestion.correctAnswer) {
                                score++
                            }

                            answer = ""

                            if (currentQuestionIndex < questions.lastIndex) {
                                currentQuestionIndex++
                            } else {
                                val xpReward = score * 3 + 5

                                missionViewModel.completeMission(
                                    missionName = "English Vocabulary Practice",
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
                        text = "Vocabulary Quiz Completed 🎉",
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