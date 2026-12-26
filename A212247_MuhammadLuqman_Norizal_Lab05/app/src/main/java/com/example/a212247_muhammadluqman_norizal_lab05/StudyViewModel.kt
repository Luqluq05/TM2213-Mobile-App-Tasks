package com.example.a212247_muhammadluqman_norizal_lab05

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.a212247_muhammadluqman_norizal_lab05.data.StudyDatabase
import com.example.a212247_muhammadluqman_norizal_lab05.data.StudyTask
import com.example.a212247_muhammadluqman_norizal_lab05.data.StudyTaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class StudyViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: StudyTaskRepository

    // The UI observes this Flow. Room emits a fresh list whenever data changes.
    val allTasks: Flow<List<StudyTask>>

    // Keeps track of the task currently opened on the Task Details screen.
    var selectedTask by mutableStateOf<StudyTask?>(null)
        private set

    init {
        val studyTaskDao = StudyDatabase.getDatabase(application).studyTaskDao()
        repository = StudyTaskRepository(studyTaskDao)
        allTasks = repository.allTasks
    }

    fun selectTask(task: StudyTask) {
        selectedTask = task
    }

    fun addTask(
        newTask: StudyTask,
        onSaved: () -> Unit,
        onError: (String) -> Unit
    ) {
        viewModelScope.launch {
            try {
                val insertedId = repository.insertTask(newTask)
                selectedTask = newTask.copy(id = insertedId.toInt())
                onSaved()
            } catch (exception: Exception) {
                onError(exception.message ?: "Unable to save the task. Please try again.")
            }
        }
    }

    fun deleteTask(task: StudyTask, onDeleted: () -> Unit = {}) {
        viewModelScope.launch {
            repository.deleteTask(task)
            if (selectedTask?.id == task.id) {
                selectedTask = null
            }
            onDeleted()
        }
    }
}
