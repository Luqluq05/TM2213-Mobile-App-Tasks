package com.example.a212247_muhammadluqman_norizal_project1.data

// One academic task entered by the user.
data class StudyTask(
    val id: Int,
    val title: String,
    val description: String,
    val dueDate: String,
    val priority: String,          // "Low", "Medium" or "High"
    val isDone: Boolean = false
)
