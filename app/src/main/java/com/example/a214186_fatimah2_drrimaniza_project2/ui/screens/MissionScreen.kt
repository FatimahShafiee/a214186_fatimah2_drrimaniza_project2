package com.example.a214186_fatimah2_drrimaniza_project2.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.a214186_fatimah2_drrimaniza_project2.viewmodel.MissionViewModel

@Composable
fun MissionScreen(
    missionViewModel: MissionViewModel,
    onQuickMathClick: () -> Unit,
    onWordFlowClick: () -> Unit,
    onLogicPointClick: () -> Unit,
    onBossChallengeClick: () -> Unit,
    onViewProgressClick: () -> Unit
) {
    val totalXp by missionViewModel.totalXp.collectAsState()

    val weeklyTarget = 50
    val progress = (totalXp.toFloat() / weeklyTarget).coerceAtMost(1f)
    val assessmentUnlocked = totalXp >= weeklyTarget
    val remainingXp = (weeklyTarget - totalXp).coerceAtLeast(0)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "Learning Path",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Choose a subject and complete short quizzes to earn XP.",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(18.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier.padding(18.dp)
            ) {
                Text(
                    text = "Weekly Mission Goal",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "$totalXp / $weeklyTarget XP earned",
                    style = MaterialTheme.typography.bodyLarge
                )

                Spacer(modifier = Modifier.height(8.dp))

                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = if (assessmentUnlocked)
                        "Advanced assessment is unlocked."
                    else
                        "$remainingXp XP more to unlock Integrated Assessment.",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = "Core Subjects",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        LearningPathCard(
            icon = "🔢",
            subject = "Mathematics",
            title = "Arithmetic Practice",
            description = "Train calculation speed and accuracy through 5 short questions.",
            level = "Beginner",
            xp = 15,
            progressText = "5-question quiz",
            onStartClick = onQuickMathClick
        )

        Spacer(modifier = Modifier.height(12.dp))

        LearningPathCard(
            icon = "🔤",
            subject = "English Language",
            title = "Vocabulary Builder",
            description = "Improve spelling, word recognition and vocabulary recall.",
            level = "Beginner",
            xp = 10,
            progressText = "5-word challenge",
            onStartClick = onWordFlowClick
        )

        Spacer(modifier = Modifier.height(12.dp))

        LearningPathCard(
            icon = "🧠",
            subject = "Critical Thinking",
            title = "Logic Practice",
            description = "Strengthen reasoning, pattern recognition and problem solving.",
            level = "Intermediate",
            xp = 20,
            progressText = "5-logic challenge",
            onStartClick = onLogicPointClick
        )

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = "Advanced Challenge",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (assessmentUnlocked) {
            LearningPathCard(
                icon = "👑",
                subject = "Integrated Assessment",
                title = "Mixed Learning Challenge",
                description = "Combine Mathematics, English and Critical Thinking in one final challenge.",
                level = "Advanced",
                xp = 30,
                progressText = "Unlocked",
                onStartClick = onBossChallengeClick
            )
        } else {
            LockedLearningPathCard(
                icon = "👑",
                subject = "Integrated Assessment",
                title = "Mixed Learning Challenge",
                description = "Complete your weekly learning goal first to unlock this final challenge.",
                requirement = "Locked: Need $remainingXp more XP"
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedButton(
            onClick = onViewProgressClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("View XP Progress")
        }

        Spacer(modifier = Modifier.height(30.dp))
    }
}

@Composable
fun LearningPathCard(
    icon: String,
    subject: String,
    title: String,
    description: String,
    level: String,
    xp: Int,
    progressText: String,
    onStartClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 7.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row {
                Text(
                    text = icon,
                    style = MaterialTheme.typography.headlineSmall
                )

                Spacer(modifier = Modifier.padding(6.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = subject,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Level: $level",
                    style = MaterialTheme.typography.bodySmall
                )

                Text(
                    text = "Reward: +$xp XP",
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Text(
                text = progressText,
                style = MaterialTheme.typography.bodySmall
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = onStartClick,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("Start")
            }
        }
    }
}

@Composable
fun LockedLearningPathCard(
    icon: String,
    subject: String,
    title: String,
    description: String,
    requirement: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row {
                Text(
                    text = "🔒",
                    style = MaterialTheme.typography.headlineSmall
                )

                Spacer(modifier = Modifier.padding(6.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = "$icon $subject",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = requirement,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Bold
            )
        }
    }
}