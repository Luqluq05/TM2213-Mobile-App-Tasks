package com.example.a212247_muhammadluqman_norizal_lab05.data

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import androidx.room3.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface StudyTaskDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: StudyTask): Long

    // Room emits a new list whenever the study_tasks table changes.
    @Query("SELECT * FROM study_tasks ORDER BY id DESC")
    fun getAllTasks(): Flow<List<StudyTask>>

    @Delete
    suspend fun deleteTask(task: StudyTask)

    @Update
    suspend fun updateTask(task: StudyTask)
}
