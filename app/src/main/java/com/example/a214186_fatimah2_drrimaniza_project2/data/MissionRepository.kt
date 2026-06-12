package com.example.a214186_fatimah2_drrimaniza_project2.data

import kotlinx.coroutines.flow.Flow

class MissionRepository(
    private val missionDao: MissionDao
) {
    val allMissions: Flow<List<MissionEntity>> = missionDao.getAllMissions()

    val totalXp: Flow<Int?> = missionDao.getTotalXp()

    suspend fun insertMission(mission: MissionEntity) {
        missionDao.insertMission(mission)
    }

    suspend fun updateMission(mission: MissionEntity) {
        missionDao.updateMission(mission)
    }

    suspend fun deleteMission(mission: MissionEntity) {
        missionDao.deleteMission(mission)
    }

    suspend fun resetAllMissions() {
        missionDao.resetAllMissions()
    }
}