package com.example.a212247_muhammadluqman_norizal_project2.data

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query
import androidx.room3.Update
import kotlinx.coroutines.flow.Flow

// DAO = Data Access Object: every database command the app uses.
// Every query is filtered by userId, so each account only sees its own data.
// Flow = Room sends a new list automatically whenever the table changes.
@Dao
interface StudyDao {

    // ---------- Tasks ----------
    @Query("SELECT * FROM tasks WHERE userId = :userId ORDER BY id DESC")
    fun getTasks(userId: String): Flow<List<StudyTask>>

    @Query("SELECT COUNT(*) FROM tasks WHERE userId = :userId")
    suspend fun countTasks(userId: String): Int

    @Insert
    suspend fun insertTask(task: StudyTask): Long      // returns the new id

    @Update
    suspend fun updateTask(task: StudyTask)

    @Delete
    suspend fun deleteTask(task: StudyTask)

    // ---------- Classes ----------
    @Query("SELECT * FROM classes WHERE userId = :userId ORDER BY id")
    fun getClasses(userId: String): Flow<List<StudyClass>>

    @Query("SELECT COUNT(*) FROM classes WHERE userId = :userId")
    suspend fun countClasses(userId: String): Int

    @Insert
    suspend fun insertClass(studyClass: StudyClass)

    @Delete
    suspend fun deleteClass(studyClass: StudyClass)

    // ---------- Books (My Bookshelf) ----------
    @Query("SELECT * FROM books WHERE userId = :userId ORDER BY id DESC")
    fun getBooks(userId: String): Flow<List<Book>>

    @Query("SELECT COUNT(*) FROM books WHERE userId = :userId")
    suspend fun countBooks(userId: String): Int

    @Insert
    suspend fun insertBook(book: Book)

    @Delete
    suspend fun deleteBook(book: Book)
}
