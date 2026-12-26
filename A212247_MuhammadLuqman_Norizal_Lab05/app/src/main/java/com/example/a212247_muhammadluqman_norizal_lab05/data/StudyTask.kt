package com.example.a212247_muhammadluqman_norizal_lab05.data

import androidx.room3.Entity
import androidx.room3.PrimaryKey

// Each StudyTask object represents one row in the study_tasks database table.
@Entity(tableName = "study_tasks")
data class StudyTask(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val description: String,
    val dueDate: String,
    val priority: String
)
