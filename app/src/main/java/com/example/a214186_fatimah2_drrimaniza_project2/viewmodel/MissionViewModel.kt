package com.example.a214186_fatimah2_drrimaniza_project2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a214186_fatimah2_drrimaniza_project2.data.MissionEntity
import com.example.a214186_fatimah2_drrimaniza_project2.data.MissionRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import com.example.a214186_fatimah2_drrimaniza_project2.data.LeaderboardRepository



class MissionViewModel(
    private val repository: MissionRepository
) : ViewModel() {

    private val leaderboardRepository = LeaderboardRepository()

    val missionList = repository.allMissions.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val totalXp = repository.totalXp
        .map { it ?: 0 }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = 0
        )


    val streakDays = missionList
        .map { missions ->

            if (missions.isEmpty()) 0
            else missions.size.coerceAtMost(7)

        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = 0
        )


    fun completeMission(missionName: String, xpEarned: Int) {
        viewModelScope.launch {

            repository.insertMission(
                MissionEntity(
                    missionName = missionName,
                    xpEarned = xpEarned,
                    isCompleted = true
                )
            )

            val newTotalXp = totalXp.value + xpEarned

            val level = when {
                newTotalXp >= 200 -> "Master"
                newTotalXp >= 100 -> "Scholar"
                newTotalXp >= 50 -> "Explorer"
                else -> "Beginner"
            }

            leaderboardRepository.updateLeaderboard(
                totalXp = newTotalXp,
                level = level,
                streak = streakDays.value
            )
        }
    }







    fun updateMissionXp(
        mission: MissionEntity,
        newXp: Int
    ) {
        viewModelScope.launch {
            repository.updateMission(
                mission.copy(
                    xpEarned = newXp
                )
            )

            val newTotalXp = totalXp.value - mission.xpEarned + newXp

            val level = when {
                newTotalXp >= 200 -> "Master"
                newTotalXp >= 100 -> "Scholar"
                newTotalXp >= 50 -> "Explorer"
                else -> "Beginner"
            }

            leaderboardRepository.updateLeaderboard(
                totalXp = newTotalXp,
                level = level,
                streak = streakDays.value
            )
        }
    }

    fun deleteMission(
        mission: MissionEntity
    ) {
        viewModelScope.launch {
            repository.deleteMission(mission)

            val newTotalXp = (totalXp.value - mission.xpEarned).coerceAtLeast(0)

            val level = when {
                newTotalXp >= 200 -> "Master"
                newTotalXp >= 100 -> "Scholar"
                newTotalXp >= 50 -> "Explorer"
                else -> "Beginner"
            }

            leaderboardRepository.updateLeaderboard(
                totalXp = newTotalXp,
                level = level,
                streak = streakDays.value
            )
        }
    }



    fun resetWeeklyProgress() {
        viewModelScope.launch {
            repository.resetAllMissions()
        }
    }
}
