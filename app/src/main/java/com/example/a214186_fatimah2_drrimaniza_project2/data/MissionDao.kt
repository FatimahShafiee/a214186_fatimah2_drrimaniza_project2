package com.example.a214186_fatimah2_drrimaniza_project2.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
import androidx.room.Delete
import androidx.room.Update

@Dao
interface MissionDao {

    @Insert
    suspend fun insertMission(mission: MissionEntity)

    @Update
    suspend fun updateMission(mission: MissionEntity)

    @Delete
    suspend fun deleteMission(mission: MissionEntity)

    @Query("SELECT * FROM mission_table ORDER BY completedAt DESC")
    fun getAllMissions(): Flow<List<MissionEntity>>

    @Query("SELECT SUM(xpEarned) FROM mission_table WHERE isCompleted = 1")
    fun getTotalXp(): Flow<Int?>

    @Query("DELETE FROM mission_table")
    suspend fun resetAllMissions()


}