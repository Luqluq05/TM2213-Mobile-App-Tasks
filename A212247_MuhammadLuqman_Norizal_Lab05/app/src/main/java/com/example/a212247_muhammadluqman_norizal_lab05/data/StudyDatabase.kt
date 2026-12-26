package com.example.a212247_muhammadluqman_norizal_lab05.data

import android.content.Context
import androidx.room3.Database
import androidx.room3.Room
import androidx.room3.RoomDatabase
import androidx.sqlite.driver.AndroidSQLiteDriver

@Database(
    entities = [StudyTask::class],
    version = 1,
    exportSchema = false
)
abstract class StudyDatabase : RoomDatabase() {

    abstract fun studyTaskDao(): StudyTaskDao

    companion object {
        @Volatile
        private var INSTANCE: StudyDatabase? = null

        fun getDatabase(context: Context): StudyDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder<StudyDatabase>(
                    context.applicationContext,
                    "study_sapling_database"
                )
                    .setDriver(AndroidSQLiteDriver())
                    .build()

                INSTANCE = instance
                instance
            }
        }
    }
}
