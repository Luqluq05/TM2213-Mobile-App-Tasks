package com.example.a212247_muhammadluqman_norizal_project2.data

import android.content.Context
import androidx.room3.Database
import androidx.room3.Room
import androidx.room3.RoomDatabase

// The Room database file (studysapling.db) saved on the phone.
// If you add a new @Entity or change a column, add it to entities and bump version.
@Database(entities = [StudyTask::class, StudyClass::class, Book::class], version = 3, exportSchema = false)
abstract class StudyDatabase : RoomDatabase() {

    abstract fun studyDao(): StudyDao

    companion object {
        @Volatile
        private var INSTANCE: StudyDatabase? = null

        // Only ONE database object for the whole app (singleton).
        fun getDatabase(context: Context): StudyDatabase =
            INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(context, StudyDatabase::class.java, "studysapling.db")
                    .fallbackToDestructiveMigration(true)   // dev only: wipes data if version changes
                    .build()
                    .also { INSTANCE = it }
            }
    }
}
