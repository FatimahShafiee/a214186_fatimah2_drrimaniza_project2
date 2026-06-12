package com.example.a214186_fatimah2_drrimaniza_project2

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a214186_fatimah2_drrimaniza_project2.viewmodel.MissionViewModel
import com.example.a214186_fatimah2_drrimaniza_project2.viewmodel.StudentViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import androidx.compose.runtime.*
import androidx.compose.material3.*

@Composable
fun SmartLearningHome(
    studentViewModel: StudentViewModel,
    missionViewModel: MissionViewModel,
    onStartLearningPath: () -> Unit,
    onOpenAbout: () -> Unit
) {
    val colorScheme = MaterialTheme.colorScheme
    val isDark = isSystemInDarkTheme()

    val totalXp by missionViewModel.totalXp.collectAsState()



    var showAchievementDialog by remember {
        mutableStateOf(false)
    }

    var achievementTitle by remember {
        mutableStateOf("")
    }


    val streakDays by missionViewModel.streakDays.collectAsState()
    val missionList by missionViewModel.missionList.collectAsState()

    val weeklyTarget = 50
    val progress = (totalXp.toFloat() / weeklyTarget).coerceAtMost(1f)

    val level = when {
        totalXp >= 200 -> "Master"
        totalXp >= 100 -> "Scholar"
        totalXp >= 50 -> "Explorer"
        else -> "Beginner"
    }


    LaunchedEffect(totalXp) {

        when {

            totalXp == 50 -> {
                achievementTitle = "🥈 Explorer Badge Unlocked"
                showAchievementDialog = true
            }

            totalXp == 100 -> {
                achievementTitle = "🥇 Scholar Badge Unlocked"
                showAchievementDialog = true
            }

            totalXp == 200 -> {
                achievementTitle = "🏆 Master Badge Unlocked"
                showAchievementDialog = true
            }
        }
    }



    val dateFormatter = SimpleDateFormat("EEEE, dd MMM yyyy", Locale.getDefault())
    dateFormatter.timeZone = TimeZone.getTimeZone("Asia/Kuala_Lumpur")
    val currentDate = dateFormatter.format(Date())

    Box(modifier = Modifier.fillMaxSize()) {




        if (showAchievementDialog) {

            AlertDialog(
                onDismissRequest = {
                    showAchievementDialog = false
                },

                confirmButton = {
                    Button(
                        onClick = {
                            showAchievementDialog = false
                        }
                    ) {
                        Text("Awesome!")
                    }
                },

                title = {
                    Text("🏅 Achievement Unlocked")
                },

                text = {
                    Text(achievementTitle)
                }
            )
        }


        Image(
            painter = painterResource(id = R.drawable.bg_pattern),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )


        if (showAchievementDialog) {

            AlertDialog(
                onDismissRequest = {
                    showAchievementDialog = false
                },

                confirmButton = {

                    Button(
                        onClick = {
                            showAchievementDialog = false
                        }
                    ) {
                        Text("Awesome!")
                    }
                },

                title = {
                    Text("🏅 Achievement Unlocked")
                },

                text = {
                    Text(achievementTitle)
                }
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.Top
        ) {
            Text(
                text = "FunLearn Quest",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = colorScheme.onSurface
            )

            Text(
                text = "Build better learning habits with short daily missions.",
                style = MaterialTheme.typography.bodyMedium,
                color = colorScheme.onSurfaceVariant
            )

            Text(
                text = currentDate,
                style = MaterialTheme.typography.bodySmall,
                color = colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(18.dp))

            HomeHeroCard(
                totalXp = totalXp,
                level = level,
                streakDays = streakDays,
                onStartLearningPath = onStartLearningPath
            )

            Spacer(modifier = Modifier.height(16.dp))

            TodayGoalCard(
                totalXp = totalXp,
                weeklyTarget = weeklyTarget,
                progress = progress
            )

            Spacer(modifier = Modifier.height(16.dp))

            QuickSummaryCard(
                totalXp = totalXp,
                level = level,
                streakDays = streakDays,
                completedActivities = missionList.size
            )

            Spacer(modifier = Modifier.height(16.dp))

            DailyMotivationCard()

            Spacer(modifier = Modifier.height(16.dp))

            LearningJourneyCard()

            Spacer(modifier = Modifier.height(14.dp))

            Button(
                onClick = onStartLearningPath,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("Start Learning")
            }

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = onOpenAbout,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("View My Profile")
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun HomeHeroCard(
    totalXp: Int,
    level: String,
    streakDays: Int,
    onStartLearningPath: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(modifier = Modifier.padding(22.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "🎓", fontSize = 28.sp)
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column {
                    Text(
                        text = "Ready to learn today?",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "Complete one mission to keep your progress moving.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text("Current Level: $level")
            Text("Total XP: $totalXp")
            Text("Study Streak: $streakDays Days")

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onStartLearningPath,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("Continue Learning")
            }
        }
    }
}

@Composable
fun TodayGoalCard(
    totalXp: Int,
    weeklyTarget: Int,
    progress: Float
) {
    val remainingXp = (weeklyTarget - totalXp).coerceAtLeast(0)

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Text(
                text = "Today’s Learning Goal",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "$totalXp / $weeklyTarget XP this week",
                style = MaterialTheme.typography.bodyLarge
            )

            Spacer(modifier = Modifier.height(8.dp))

            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = if (progress >= 1f)
                    "Weekly goal completed. Keep learning to maintain your streak."
                else
                    "$remainingXp XP more to complete this week’s goal.",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
fun QuickSummaryCard(
    totalXp: Int,
    level: String,
    streakDays: Int,
    completedActivities: Int
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Text(
                text = "Quick Summary",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                MiniDashboardCard("📚", "XP", "$totalXp", Modifier.weight(1f))
                MiniDashboardCard("🏆", "Level", level, Modifier.weight(1f))
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                MiniDashboardCard("🔥", "Streak", "$streakDays Days", Modifier.weight(1f))
                MiniDashboardCard("✅", "Done", "$completedActivities", Modifier.weight(1f))
            }
        }
    }
}

@Composable
fun MiniDashboardCard(
    emoji: String,
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = emoji, fontSize = 22.sp)

            Spacer(modifier = Modifier.height(5.dp))

            Text(
                text = title,
                style = MaterialTheme.typography.bodySmall
            )

            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun DailyMotivationCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        )
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Text(
                text = "💡 Daily Motivation",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Small progress every day leads to meaningful learning growth.",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
fun LearningJourneyCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Text(
                text = "Learning Journey",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(10.dp))

            JourneyItem("1", "Choose a learning path")
            JourneyItem("2", "Complete a short quiz")
            JourneyItem("3", "Earn XP and build your level")
            JourneyItem("4", "Track progress and compete on the leaderboard")
        }
    }
}

@Composable
fun JourneyItem(
    number: String,
    text: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(vertical = 5.dp)
    ) {
        Box(
            modifier = Modifier
                .size(28.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primary),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = number,
                color = MaterialTheme.colorScheme.onPrimary,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.width(10.dp))

        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}