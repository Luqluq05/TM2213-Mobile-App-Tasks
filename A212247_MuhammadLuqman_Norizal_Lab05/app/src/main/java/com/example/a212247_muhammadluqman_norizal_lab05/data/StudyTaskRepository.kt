package com.example.a212247_muhammadluqman_norizal_lab05.data

import kotlinx.coroutines.flow.Flow

// The Repository is the only layer between the ViewModel and the DAO.
class StudyTaskRepository(private val studyTaskDao: StudyTaskDao) {

    val allTasks: Flow<List<StudyTask>> = studyTaskDao.getAllTasks()

    suspend fun insertTask(task: StudyTask): Long {
        return studyTaskDao.insertTask(task)
    }

    suspend fun deleteTask(task: StudyTask) {
        studyTaskDao.deleteTask(task)
    }

    suspend fun updateTask(task: StudyTask) {
        studyTaskDao.updateTask(task)
    }
}
