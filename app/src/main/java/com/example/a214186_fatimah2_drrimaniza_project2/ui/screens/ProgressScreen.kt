package com.example.a214186_fatimah2_drrimaniza_project2.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.a214186_fatimah2_drrimaniza_project2.R
import com.example.a214186_fatimah2_drrimaniza_project2.data.MissionEntity
import com.example.a214186_fatimah2_drrimaniza_project2.viewmodel.MissionViewModel
import com.example.a214186_fatimah2_drrimaniza_project2.viewmodel.StudentViewModel
import com.google.firebase.auth.FirebaseAuth
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit

@Composable
fun ProgressScreen(
    studentViewModel: StudentViewModel,
    missionViewModel: MissionViewModel,
    onResetClick: () -> Unit
) {
    val currentUser = FirebaseAuth.getInstance().currentUser
    val totalXp by missionViewModel.totalXp.collectAsState()
    val missionList by missionViewModel.missionList.collectAsState()
    val streakDays by missionViewModel.streakDays.collectAsState()

    var selectedMission by remember { mutableStateOf<MissionEntity?>(null) }
    var showEditDialog by remember { mutableStateOf(false) }
    var showDeleteDialog by remember { mutableStateOf(false) }
    var newXpText by remember { mutableStateOf("") }

    val weeklyTarget = 50
    val progress = (totalXp.toFloat() / weeklyTarget).coerceAtMost(1f)
    val xpToGoal = (weeklyTarget - totalXp).coerceAtLeast(0)

    val level = when {
        totalXp >= 200 -> "Master"
        totalXp >= 100 -> "Scholar"
        totalXp >= 50 -> "Explorer"
        else -> "Beginner"
    }

    val nextLevelTarget = when {
        totalXp < 50 -> 50
        totalXp < 100 -> 100
        totalXp < 200 -> 200
        else -> totalXp
    }

    val nextLevelText = when {
        totalXp < 50 -> "${50 - totalXp} XP to Explorer"
        totalXp < 100 -> "${100 - totalXp} XP to Scholar"
        totalXp < 200 -> "${200 - totalXp} XP to Master"
        else -> "You have reached the highest level"
    }

    val remainingMillis =
        7 * 24 * 60 * 60 * 1000L -
                (System.currentTimeMillis() % (7 * 24 * 60 * 60 * 1000L))

    val days = TimeUnit.MILLISECONDS.toDays(remainingMillis)
    val hours = TimeUnit.MILLISECONDS.toHours(remainingMillis) % 24

    if (showEditDialog && selectedMission != null) {
        AlertDialog(
            onDismissRequest = {
                showEditDialog = false
                selectedMission = null
            },
            title = {
                Text("Edit Activity Record")
            },
            text = {
                Column {
                    Text("Activity: ${selectedMission!!.missionName}")
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Current XP: ${selectedMission!!.xpEarned}")
                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = newXpText,
                        onValueChange = { input ->
                            if (input.all { it.isDigit() }) {
                                newXpText = input
                            }
                        },
                        label = { Text("Correct XP") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Use this only when a learning activity record needs correction.",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val newXp = newXpText.toIntOrNull()

                        if (newXp != null && newXp >= 0) {
                            missionViewModel.updateMissionXp(
                                mission = selectedMission!!,
                                newXp = newXp
                            )
                        }

                        showEditDialog = false
                        selectedMission = null
                    }
                ) {
                    Text("Save")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showEditDialog = false
                        selectedMission = null
                    }
                ) {
                    Text("Cancel")
                }
            }
        )
    }

    if (showDeleteDialog && selectedMission != null) {
        AlertDialog(
            onDismissRequest = {
                showDeleteDialog = false
                selectedMission = null
            },
            title = {
                Text("Remove Activity Record?")
            },
            text = {
                Text(
                    "This will remove '${selectedMission!!.missionName}' from your learning history."
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        missionViewModel.deleteMission(selectedMission!!)
                        showDeleteDialog = false
                        selectedMission = null
                    }
                ) {
                    Text("Remove")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showDeleteDialog = false
                        selectedMission = null
                    }
                ) {
                    Text("Cancel")
                }
            }
        )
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
                .background(Color.White.copy(alpha = 0.28f))
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.Top
        ) {
            Text(
                text = "My Learning Progress",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = currentUser?.email ?: "Guest Learner",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.DarkGray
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
                    Text("Current Level")

                    Text(
                        text = level,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        ProgressMiniCard("Total XP", "$totalXp", Modifier.weight(1f))
                        ProgressMiniCard("Streak", "$streakDays Days", Modifier.weight(1f))
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        ProgressMiniCard("Activities", "${missionList.size}", Modifier.weight(1f))
                        ProgressMiniCard(
                            "Next Level",
                            if (totalXp >= 200) "Max" else "$nextLevelTarget XP",
                            Modifier.weight(1f)
                        )
                    }
                }
            }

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
                        text = "Weekly Learning Goal",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text("$totalXp / $weeklyTarget XP")

                    Spacer(modifier = Modifier.height(8.dp))

                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = if (progress >= 1f)
                            "Weekly goal achieved. Keep your learning streak active."
                        else
                            "$xpToGoal XP more to complete this week’s goal."
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "$days Days $hours Hours remaining before weekly reset",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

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
                        text = "Next Milestone",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(nextLevelText)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Recent Activities",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            if (missionList.isEmpty()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = "No activities yet.",
                            style = MaterialTheme.typography.titleMedium
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text("Complete a learning path to start building your progress.")
                    }
                }
            } else {
                missionList.forEach { mission ->
                    MissionHistoryCard(
                        missionName = mission.missionName,
                        xpEarned = mission.xpEarned,
                        timestamp = mission.completedAt,
                        onEditClick = {
                            selectedMission = mission
                            newXpText = mission.xpEarned.toString()
                            showEditDialog = true
                        },
                        onDeleteClick = {
                            selectedMission = mission
                            showDeleteDialog = true
                        }
                    )

                    Spacer(modifier = Modifier.height(10.dp))
                }
            }



            Spacer(modifier = Modifier.height(30.dp))
        }
    }
}

@Composable
fun ProgressMiniCard(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(
            modifier = Modifier.padding(14.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun MissionHistoryCard(
    missionName: String,
    xpEarned: Int,
    timestamp: Long,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit
) {
    val formattedDate =
        SimpleDateFormat(
            "dd MMM yyyy, hh:mm a",
            Locale.getDefault()
        ).format(Date(timestamp))

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = missionName,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text("XP Earned: $xpEarned")

            Text(
                text = "Completed: $formattedDate",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Learning activity recorded",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedButton(
                    onClick = onEditClick,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Edit Record")
                }

                OutlinedButton(
                    onClick = onDeleteClick,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Remove")
                }
            }
        }
    }
}