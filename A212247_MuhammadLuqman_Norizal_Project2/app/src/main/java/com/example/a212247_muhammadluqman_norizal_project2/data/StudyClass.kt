package com.example.a212247_muhammadluqman_norizal_project2.data

import androidx.room3.Entity
import androidx.room3.PrimaryKey
import java.util.UUID

// One class in the user's timetable (Room table "classes").
@Entity(tableName = "classes")
data class StudyClass(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val subject: String,
    val day: String,               // "Mon" ... "Sun"
    val time: String,
    val room: String,
    val userId: String = "",
    val cloudId: String = UUID.randomUUID().toString()
)
