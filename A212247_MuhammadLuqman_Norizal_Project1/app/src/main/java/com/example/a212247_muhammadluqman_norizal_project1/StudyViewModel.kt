package com.example.a212247_muhammadluqman_norizal_project1

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.a212247_muhammadluqman_norizal_project1.data.SaplingStage
import com.example.a212247_muhammadluqman_norizal_project1.data.StudyClass
import com.example.a212247_muhammadluqman_norizal_project1.data.StudyTask
import com.example.a212247_muhammadluqman_norizal_project1.data.saplingStageFor

// ONE ViewModel shared by every screen (Home, Tasks, Add Task, Task Details,
// Classes, Progress). It survives rotation. No Room / Firebase: state only.
class StudyViewModel : ViewModel() {

    // ---------- State (mutableStateOf: the UI recomposes when these change) ----------
    var userName by mutableStateOf("Luqman")
        private set

    var tasks by mutableStateOf(listOf<StudyTask>())
        private set

    var classes by mutableStateOf(listOf<StudyClass>())
        private set

    // Which task is open on the Task Details screen.
    var selectedTaskId by mutableStateOf<Int?>(null)
        private set

    private var nextId = 1

    // ---------- Values calculated from the state ----------
    val selectedTask: StudyTask?
        get() = tasks.find { it.id == selectedTaskId }

    val pendingTasks: List<StudyTask>
        get() = tasks.filter { !it.isDone }

    val completedCount: Int
        get() = tasks.count { it.isDone }

    val completionPercent: Int
        get() = if (tasks.isEmpty()) 0 else completedCount * 100 / tasks.size

    val highPriorityPending: Int
        get() = pendingTasks.count { it.priority == "High" }

    val saplingStage: SaplingStage
        get() = saplingStageFor(completedCount)

    // ---------- Actions the screens can call ----------
    fun updateUserName(name: String) {
        userName = name
    }

    fun addTask(
        title: String,
        description: String,
        dueDate: String,
        priority: String
    ) {
        val task = StudyTask(nextId++, title, description, dueDate, priority)
        tasks = tasks + task              // new list -> Compose notices the change
        selectedTaskId = task.id          // so Task Details shows the new task
    }

    fun selectTask(id: Int) {
        selectedTaskId = id
    }

    fun toggleDone(id: Int) {
        tasks = tasks.map { if (it.id == id) it.copy(isDone = !it.isDone) else it }
    }

    fun deleteTask(id: Int) {
        tasks = tasks.filter { it.id != id }
        if (selectedTaskId == id) selectedTaskId = null
    }

    fun addClass(subject: String, day: String, time: String, room: String) {
        classes = classes + StudyClass(nextId++, subject, day, time, room)
    }

    fun deleteClass(id: Int) {
        classes = classes.filter { it.id != id }
    }
}
