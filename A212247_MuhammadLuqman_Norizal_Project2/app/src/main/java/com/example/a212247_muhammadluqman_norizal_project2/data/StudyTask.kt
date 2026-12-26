package com.example.a212247_muhammadluqman_norizal_project2.data

import androidx.room3.Entity
import androidx.room3.PrimaryKey
import java.util.UUID

// One academic task entered by the user (Room table "tasks").
@Entity(tableName = "tasks")
data class StudyTask(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,               // local Room id (0 = let Room pick)
    val title: String,
    val description: String,
    val dueDate: String,
    val priority: String,          // "Low", "Medium" or "High"
    val isDone: Boolean = false,
    val userId: String = "",       // which Firebase account owns this task
    val cloudId: String = UUID.randomUUID().toString()   // document id of its Firestore backup
)
