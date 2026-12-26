package com.example.a212247_muhammadluqman_norizal_project1.data

// One class in the user's timetable.
data class StudyClass(
    val id: Int,
    val subject: String,
    val day: String,               // "Mon" ... "Sun"
    val time: String,
    val room: String
)
