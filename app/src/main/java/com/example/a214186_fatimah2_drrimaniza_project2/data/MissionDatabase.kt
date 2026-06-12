package com.example.a214186_fatimah2_drrimaniza_project2.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [MissionEntity::class],
    version = 1,
    exportSchema = false
)
abstract class MissionDatabase : RoomDatabase() {

    abstract fun missionDao(): MissionDao

    companion object {
        @Volatile
        private var INSTANCE: MissionDatabase? = null

        fun getDatabase(context: Context): MissionDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    MissionDatabase::class.java,
                    "funlearn_mission_database"
                ).build()

                INSTANCE = instance
                instance
            }
        }
    }
}