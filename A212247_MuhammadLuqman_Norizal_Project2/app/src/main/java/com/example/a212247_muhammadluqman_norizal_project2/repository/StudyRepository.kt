package com.example.a212247_muhammadluqman_norizal_project2.repository

import com.example.a212247_muhammadluqman_norizal_project2.data.Book
import com.example.a212247_muhammadluqman_norizal_project2.data.CommunityBook
import com.example.a212247_muhammadluqman_norizal_project2.data.StudyClass
import com.example.a212247_muhammadluqman_norizal_project2.data.StudyDao
import com.example.a212247_muhammadluqman_norizal_project2.data.StudyTask
import com.example.a212247_muhammadluqman_norizal_project2.network.RetrofitInstance
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.UserProfileChangeRequest
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import com.google.firebase.firestore.Query
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.tasks.await

// REPOSITORY: the ONLY class that knows where data lives.
// The ViewModel just asks "add this task" and the repository decides:
//   - Room (on the phone, works offline)  -> the main copy of personal data
//   - Firestore (cloud)                    -> backup of personal data + shared Community Shelf
//   - Retrofit (Open Library web API)      -> book details
//   - Firebase Auth                        -> who is logged in
//
// Firestore layout:
//   users/{uid}/tasks/{cloudId}      personal backup
//   users/{uid}/classes/{cloudId}    personal backup
//   users/{uid}/books/{cloudId}      personal backup
//   community_books/{isbn_uid}       shared by everyone
class StudyRepository(private val dao: StudyDao) {

    private val auth = FirebaseAuth.getInstance()
    private val firestore = FirebaseFirestore.getInstance()

    private fun userDoc(uid: String) = firestore.collection("users").document(uid)

    // ================= AUTHENTICATION =================
    // .await() waits for the Firebase task to finish (needs kotlinx-coroutines-play-services).
    val currentUser: FirebaseUser?
        get() = auth.currentUser

    suspend fun register(name: String, email: String, password: String): FirebaseUser {
        val user = auth.createUserWithEmailAndPassword(email, password).await().user!!
        user.updateProfile(UserProfileChangeRequest.Builder().setDisplayName(name).build()).await()
        return user
    }

    suspend fun login(email: String, password: String): FirebaseUser =
        auth.signInWithEmailAndPassword(email, password).await().user!!

    suspend fun resetPassword(email: String) {
        auth.sendPasswordResetEmail(email).await()
    }

    fun logout() = auth.signOut()

    // ================= TASKS =================
    // Write to Room first (instant, offline), then back up to Firestore.
    // Firestore queues the backup by itself if there is no internet and sends it later.
    fun getTasks(uid: String): Flow<List<StudyTask>> = dao.getTasks(uid)

    suspend fun addTask(task: StudyTask): Int {
        val newId = dao.insertTask(task).toInt()
        userDoc(task.userId).collection("tasks").document(task.cloudId).set(task.toMap())
        return newId
    }

    suspend fun updateTask(task: StudyTask) {
        dao.updateTask(task)
        userDoc(task.userId).collection("tasks").document(task.cloudId).set(task.toMap())
    }

    suspend fun deleteTask(task: StudyTask) {
        dao.deleteTask(task)
        userDoc(task.userId).collection("tasks").document(task.cloudId).delete()
    }

    // ================= CLASSES =================
    fun getClasses(uid: String): Flow<List<StudyClass>> = dao.getClasses(uid)

    suspend fun addClass(studyClass: StudyClass) {
        dao.insertClass(studyClass)
        userDoc(studyClass.userId).collection("classes").document(studyClass.cloudId).set(studyClass.toMap())
    }

    suspend fun deleteClass(studyClass: StudyClass) {
        dao.deleteClass(studyClass)
        userDoc(studyClass.userId).collection("classes").document(studyClass.cloudId).delete()
    }

    // ================= MY BOOKSHELF =================
    fun getBooks(uid: String): Flow<List<Book>> = dao.getBooks(uid)

    suspend fun addBook(book: Book) {
        dao.insertBook(book)
        userDoc(book.userId).collection("books").document(book.cloudId).set(book.toMap())
    }

    suspend fun deleteBook(book: Book) {
        dao.deleteBook(book)
        userDoc(book.userId).collection("books").document(book.cloudId).delete()
    }

    // ================= RESTORE FROM CLOUD =================
    // Called after login. If this phone has no data for the user yet (new phone,
    // reinstalled app), download the backup from Firestore into Room.
    suspend fun restoreFromCloud(uid: String) {
        if (dao.countTasks(uid) == 0) {
            userDoc(uid).collection("tasks").get().await().documents.forEach { doc ->
                dao.insertTask(
                    StudyTask(
                        title = doc.getString("title") ?: "",
                        description = doc.getString("description") ?: "",
                        dueDate = doc.getString("dueDate") ?: "",
                        priority = doc.getString("priority") ?: "Medium",
                        isDone = doc.getBoolean("isDone") ?: false,
                        userId = uid,
                        cloudId = doc.id
                    )
                )
            }
        }
        if (dao.countClasses(uid) == 0) {
            userDoc(uid).collection("classes").get().await().documents.forEach { doc ->
                dao.insertClass(
                    StudyClass(
                        subject = doc.getString("subject") ?: "",
                        day = doc.getString("day") ?: "Mon",
                        time = doc.getString("time") ?: "",
                        room = doc.getString("room") ?: "",
                        userId = uid,
                        cloudId = doc.id
                    )
                )
            }
        }
        if (dao.countBooks(uid) == 0) {
            userDoc(uid).collection("books").get().await().documents.forEach { doc ->
                dao.insertBook(
                    Book(
                        isbn = doc.getString("isbn") ?: "",
                        title = doc.getString("title") ?: "",
                        author = doc.getString("author") ?: "",
                        publishDate = doc.getString("publishDate") ?: "-",
                        pages = doc.getLong("pages")?.toInt(),
                        coverUrl = doc.getString("coverUrl"),
                        userId = uid,
                        cloudId = doc.id
                    )
                )
            }
        }
    }

    // ================= WEB API (Open Library) =================
    // Returns the book, or null if Open Library doesn't know this ISBN.
    // Throws an exception if there is no internet (the ViewModel catches it).
    suspend fun fetchBookByIsbn(isbn: String): Book? {
        val key = "ISBN:$isbn"
        val result = RetrofitInstance.api.getBookByIsbn(key)[key] ?: return null
        return Book(
            isbn = isbn,
            title = result.title ?: "Unknown title",
            author = result.authors?.mapNotNull { it.name }?.joinToString(", ")
                ?.ifBlank { null } ?: "Unknown author",
            publishDate = result.publish_date ?: "-",
            pages = result.number_of_pages,
            coverUrl = (result.cover?.medium ?: result.cover?.small)?.replace("http://", "https://")
        )
    }

    // ================= COMMUNITY SHELF (shared) =================
    private val communityCollection = firestore.collection("community_books")

    // Real-time listener: called every time ANY user changes the Community Shelf.
    // Returns the registration so the ViewModel can stop listening on logout.
    fun listenToCommunity(
        onChange: (List<CommunityBook>) -> Unit,
        onError: () -> Unit
    ): ListenerRegistration =
        communityCollection
            .orderBy("timestamp", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    onError()
                    return@addSnapshotListener
                }
                onChange(snapshot?.documents?.mapNotNull { doc ->
                    doc.toObject(CommunityBook::class.java)?.copy(id = doc.id)
                } ?: emptyList())
            }

    // Document id = "isbn_uid" -> one user can only recommend the same book once.
    suspend fun recommendBook(communityBook: CommunityBook) {
        communityCollection.document("${communityBook.isbn}_${communityBook.ownerUid}")
            .set(communityBook).await()
    }

    fun removeRecommendation(documentId: String) {
        communityCollection.document(documentId).delete()
    }
}

// ---------- Kotlin object -> Firestore document (like hashMapOf in the lecture) ----------
private fun StudyTask.toMap() = hashMapOf(
    "title" to title, "description" to description, "dueDate" to dueDate,
    "priority" to priority, "isDone" to isDone
)

private fun StudyClass.toMap() = hashMapOf(
    "subject" to subject, "day" to day, "time" to time, "room" to room
)

private fun Book.toMap() = hashMapOf(
    "isbn" to isbn, "title" to title, "author" to author,
    "publishDate" to publishDate, "pages" to pages, "coverUrl" to coverUrl
)
