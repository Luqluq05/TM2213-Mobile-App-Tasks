package com.example.a212247_muhammadluqman_norizal_lab04

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.a212247_muhammadluqman_norizal_lab04.data.StudyTask

// Shared by the Home, Add Task and Task Details screens.
// ViewModel survives configuration changes such as device rotation.
class StudyViewModel : ViewModel() {

    var task by mutableStateOf<StudyTask?>(null)
        private set

    fun addTask(newTask: StudyTask) {
        task = newTask
    }

    fun clearTask() {
        task = null
    }
}
