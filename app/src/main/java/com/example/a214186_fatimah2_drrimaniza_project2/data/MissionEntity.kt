package com.example.a214186_fatimah2_drrimaniza_project2.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "mission_table")
data class MissionEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val userId: String = "",

    val studentName: String = "",

    val missionName: String,

    val xpEarned: Int,

    val isCompleted: Boolean,

    val completedAt: Long = System.currentTimeMillis()
)