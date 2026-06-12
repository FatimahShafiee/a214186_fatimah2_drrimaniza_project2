package com.example.a214186_fatimah2_drrimaniza_project2.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.size
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a214186_fatimah2_drrimaniza_project2.R
import com.example.a214186_fatimah2_drrimaniza_project2.viewmodel.MissionViewModel
import com.google.firebase.auth.FirebaseAuth

@Composable
fun AboutScreen(
    missionViewModel: MissionViewModel,
    onLogoutClick: () -> Unit
) {
    val currentUser = FirebaseAuth.getInstance().currentUser
    val totalXp by missionViewModel.totalXp.collectAsState()
    val streakDays by missionViewModel.streakDays.collectAsState()
    val missionList by missionViewModel.missionList.collectAsState()

    val mathCompleted = missionList.count {
        it.missionName.contains("Math", ignoreCase = true) ||
                it.missionName.contains("Arithmetic", ignoreCase = true)
    }

    val englishCompleted = missionList.count {
        it.missionName.contains("Word", ignoreCase = true) ||
                it.missionName.contains("English", ignoreCase = true) ||
                it.missionName.contains("Vocabulary", ignoreCase = true)
    }

    val logicCompleted = missionList.count {
        it.missionName.contains("Logic", ignoreCase = true) ||
                it.missionName.contains("Critical", ignoreCase = true)
    }

    val weeklyTarget = 50
    val progress = (totalXp.toFloat() / weeklyTarget).coerceAtMost(1f)

    val level = when {
        totalXp >= 200 -> "Master"
        totalXp >= 100 -> "Scholar"
        totalXp >= 50 -> "Explorer"
        else -> "Beginner"
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Image(
            painter = painterResource(id = R.drawable.bg_pattern),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White.copy(alpha = 0.35f))
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.Top
        ) {
            Text(
                text = "My Profile",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(62.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primary),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "👤",
                                fontSize = 30.sp
                            )
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Column {
                            Text(
                                text = currentUser?.email ?: "Guest User",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                text = "FunLearn Member",
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text("Current Level: $level")
                    Text("Total XP: $totalXp")
                    Text("Study Streak: $streakDays Days")
                    Text("Completed Activities: ${missionList.size}")

                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = "Weekly Goal: $totalXp / $weeklyTarget XP",
                        fontWeight = FontWeight.SemiBold
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            ProfileAchievementCard(
                totalXp = totalXp,
                completedActivities = missionList.size,
                streakDays = streakDays
            )

            Spacer(modifier = Modifier.height(16.dp))

            SubjectStatisticsCard(
                mathCompleted = mathCompleted,
                englishCompleted = englishCompleted,
                logicCompleted = logicCompleted
            )



            Spacer(modifier = Modifier.height(16.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
            ) {
                Column(
                    modifier = Modifier.padding(18.dp)
                ) {
                    Text(
                        text = "My Learning Overview",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    ProfileSummaryItem(
                        "📚",
                        "Learning Focus",
                        "You are building skills in Mathematics, English and Critical Thinking."
                    )

                    ProfileSummaryItem(
                        "🎯",
                        "Weekly Goal",
                        "Complete short learning activities to reach your weekly XP target."
                    )

                    ProfileSummaryItem(
                        "🏆",
                        "Progress Tracking",
                        "Your completed activities and XP help show your learning growth."
                    )

                    ProfileSummaryItem(
                        "📍",
                        "Study Habit",
                        "Check in when you study to build a more consistent learning routine."
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onLogoutClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("🚪 Logout")
            }

            Spacer(modifier = Modifier.height(30.dp))
        }
    }
}

@Composable
fun ProfileAchievementCard(
    totalXp: Int,
    completedActivities: Int,
    streakDays: Int
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp)
        ) {
            Text(
                text = "🏅 Achievements",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            ProfileAchievementItem(
                unlocked = completedActivities >= 1,
                badge = "🥉",
                title = "First Step",
                description = "Complete your first activity"
            )

            ProfileAchievementItem(
                unlocked = totalXp >= 50,
                badge = "🥈",
                title = "Explorer",
                description = "Reach 50 XP"
            )

            ProfileAchievementItem(
                unlocked = totalXp >= 100,
                badge = "🥇",
                title = "Scholar",
                description = "Reach 100 XP"
            )

            ProfileAchievementItem(
                unlocked = streakDays >= 5,
                badge = "🔥",
                title = "Consistent Learner",
                description = "Complete learning activities consistently"
            )

            ProfileAchievementItem(
                unlocked = totalXp >= 200,
                badge = "🏆",
                title = "Master Learner",
                description = "Reach 200 XP"
            )
        }
    }
}

@Composable
fun ProfileAchievementItem(
    unlocked: Boolean,
    badge: String,
    title: String,
    description: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = if (unlocked) badge else "🔒",
            fontSize = 24.sp
        )

        Spacer(modifier = Modifier.width(12.dp))

        Column {
            Text(
                text = title,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@Composable
fun ProfileSummaryItem(
    icon: String,
    title: String,
    description: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 7.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = icon,
            fontSize = 22.sp
        )

        Spacer(modifier = Modifier.width(12.dp))

        Column {
            Text(
                text = title,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@Composable
fun SubjectStatisticsCard(
    mathCompleted: Int,
    englishCompleted: Int,
    logicCompleted: Int
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp)
        ) {
            Text(
                text = "📊 Subject Statistics",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            SubjectStatItem("🔢", "Mathematics Completed", mathCompleted)
            SubjectStatItem("🔤", "English Completed", englishCompleted)
            SubjectStatItem("🧠", "Critical Thinking Completed", logicCompleted)
        }
    }
}

@Composable
fun SubjectStatItem(
    icon: String,
    title: String,
    count: Int
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 7.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = icon,
            fontSize = 24.sp
        )

        Spacer(modifier = Modifier.width(12.dp))

        Column {
            Text(
                text = title,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "$count activities completed",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}