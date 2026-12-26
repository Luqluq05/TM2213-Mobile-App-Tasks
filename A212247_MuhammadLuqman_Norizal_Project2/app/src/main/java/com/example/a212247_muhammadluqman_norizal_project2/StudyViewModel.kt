package com.example.a212247_muhammadluqman_norizal_project2

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.a212247_muhammadluqman_norizal_project2.data.Book
import com.example.a212247_muhammadluqman_norizal_project2.data.CommunityBook
import com.example.a212247_muhammadluqman_norizal_project2.data.SaplingStage
import com.example.a212247_muhammadluqman_norizal_project2.data.StudyClass
import com.example.a212247_muhammadluqman_norizal_project2.data.StudyDatabase
import com.example.a212247_muhammadluqman_norizal_project2.data.StudyTask
import com.example.a212247_muhammadluqman_norizal_project2.data.saplingStageFor
import com.example.a212247_muhammadluqman_norizal_project2.repository.StudyRepository
import com.google.firebase.firestore.ListenerRegistration
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

// ONE ViewModel shared by every screen. It survives rotation.
// It holds the UI state and never talks to Room / Firebase / Retrofit directly:
// everything goes through the REPOSITORY.
class StudyViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = StudyRepository(StudyDatabase.getDatabase(application).studyDao())

    // ================= LOGIN STATE =================
    var isLoggedIn by mutableStateOf(repository.currentUser != null)   // Firebase remembers you
        private set

    var isAuthLoading by mutableStateOf(false)
        private set

    var authError by mutableStateOf("")
        private set

    var userName by mutableStateOf(repository.currentUser?.displayName ?: "Student")
        private set

    // The unique id Firebase gives each account (used to filter Room data).
    var currentUid by mutableStateOf(repository.currentUser?.uid ?: "")
        private set

    // ================= PERSONAL DATA (from Room) =================
    var tasks by mutableStateOf(listOf<StudyTask>())
        private set

    var classes by mutableStateOf(listOf<StudyClass>())
        private set

    var books by mutableStateOf(listOf<Book>())
        private set

    var selectedTaskId by mutableStateOf<Int?>(null)
        private set

    // ================= BOOK SEARCH (Web API) =================
    var foundBook by mutableStateOf<Book?>(null)
        private set

    var isSearching by mutableStateOf(false)
        private set

    var searchError by mutableStateOf("")
        private set

    // ================= COMMUNITY SHELF (Firestore) =================
    var communityBooks by mutableStateOf(listOf<CommunityBook>())
        private set

    var communityError by mutableStateOf("")
        private set

    // Things that belong to the current login session, stopped on logout.
    private var sessionJobs = listOf<Job>()
    private var communityListener: ListenerRegistration? = null

    init {
        // App opened while already logged in -> load this user's data straight away.
        if (isLoggedIn) startSession(currentUid)
    }

    // Start listening to THIS user's data. Called after login / register / app start.
    private fun startSession(uid: String) {
        endSession()
        sessionJobs = listOf(
            viewModelScope.launch { repository.getTasks(uid).collect { tasks = it } },
            viewModelScope.launch { repository.getClasses(uid).collect { classes = it } },
            viewModelScope.launch { repository.getBooks(uid).collect { books = it } },
            viewModelScope.launch {
                try {
                    repository.restoreFromCloud(uid)        // new phone? download the backup
                } catch (e: Exception) {
                    // No internet: fine, the user still sees what is saved on this phone.
                }
            }
        )
        // Started AFTER login, so Firestore knows who is asking.
        communityListener = repository.listenToCommunity(
            onChange = { communityBooks = it; communityError = "" },
            onError = { communityError = "Could not load the Community Shelf." }
        )
    }

    // Stop everything from the previous user and clear the screens.
    private fun endSession() {
        sessionJobs.forEach { it.cancel() }
        sessionJobs = emptyList()
        communityListener?.remove()
        communityListener = null
        tasks = emptyList()
        classes = emptyList()
        books = emptyList()
        communityBooks = emptyList()
        selectedTaskId = null
    }

    // ================= CALCULATED VALUES =================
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

    // ================= AUTHENTICATION =================
    fun register(name: String, email: String, password: String, confirmPassword: String) {
        if (name.isBlank() || email.isBlank() || password.length < 6) {
            authError = "Enter your name, email and a password of at least 6 characters."
            return
        }
        if (password != confirmPassword) {
            authError = "Passwords do not match."
            return
        }
        authenticate { repository.register(name, email, password) }
    }

    fun login(email: String, password: String) {
        if (email.isBlank() || password.isBlank()) {
            authError = "Please enter your email and password."
            return
        }
        authenticate { repository.login(email, password) }
    }

    // Shared by login and register: show loading, run the Firebase call, handle errors.
    private fun authenticate(action: suspend () -> com.google.firebase.auth.FirebaseUser) {
        isAuthLoading = true
        authError = ""
        viewModelScope.launch {
            try {
                val user = action()
                userName = user.displayName ?: "Student"
                currentUid = user.uid
                startSession(user.uid)
                isLoggedIn = true
            } catch (e: Exception) {
                authError = e.message ?: "Something went wrong."
            } finally {
                isAuthLoading = false
            }
        }
    }

    fun resetPassword(email: String, onResult: (String) -> Unit) {
        if (email.isBlank()) {
            onResult("Type your email first, then tap Forgot password.")
            return
        }
        viewModelScope.launch {
            try {
                repository.resetPassword(email)
                onResult("Password reset email sent to $email")
            } catch (e: Exception) {
                onResult(e.message ?: "Could not send reset email.")
            }
        }
    }

    fun logout() {
        endSession()
        repository.logout()
        isLoggedIn = false
        currentUid = ""
        userName = "Student"
    }

    // ================= TASKS =================
    fun addTask(title: String, description: String, dueDate: String, priority: String) {
        viewModelScope.launch {
            val newId = repository.addTask(
                StudyTask(title = title, description = description, dueDate = dueDate,
                    priority = priority, userId = currentUid)
            )
            selectedTaskId = newId              // so Task Details shows the new task
        }
    }

    fun updateTask(id: Int, title: String, description: String, dueDate: String, priority: String) {
        val old = tasks.find { it.id == id } ?: return
        viewModelScope.launch {
            repository.updateTask(
                old.copy(title = title, description = description, dueDate = dueDate, priority = priority)
            )
        }
    }

    fun selectTask(id: Int) {
        selectedTaskId = id
    }

    fun toggleDone(id: Int) {
        val task = tasks.find { it.id == id } ?: return
        viewModelScope.launch { repository.updateTask(task.copy(isDone = !task.isDone)) }
    }

    fun deleteTask(id: Int) {
        val task = tasks.find { it.id == id } ?: return
        if (selectedTaskId == id) selectedTaskId = null
        viewModelScope.launch { repository.deleteTask(task) }
    }

    // ================= CLASSES =================
    fun addClass(subject: String, day: String, time: String, room: String) {
        viewModelScope.launch {
            repository.addClass(
                StudyClass(subject = subject, day = day, time = time, room = room, userId = currentUid)
            )
        }
    }

    fun deleteClass(id: Int) {
        val studyClass = classes.find { it.id == id } ?: return
        viewModelScope.launch { repository.deleteClass(studyClass) }
    }

    // ================= BOOKS =================
    // Called after the camera scans an ISBN (or the user types one).
    fun fetchBook(isbn: String) {
        val cleanIsbn = isbn.filter { it.isDigit() || it == 'X' || it == 'x' }
        if (cleanIsbn.isEmpty()) {
            searchError = "Please scan or enter an ISBN."
            return
        }
        foundBook = null
        searchError = ""
        isSearching = true
        viewModelScope.launch {
            try {
                foundBook = repository.fetchBookByIsbn(cleanIsbn)
                if (foundBook == null) searchError = "No book found for ISBN $cleanIsbn."
            } catch (e: Exception) {
                searchError = "Could not reach Open Library. Check your internet connection."
            } finally {
                isSearching = false
            }
        }
    }

    // true if this ISBN is already in My Bookshelf (stops duplicates).
    fun isBookSaved(isbn: String): Boolean = books.any { it.isbn == isbn }

    fun saveFoundBook() {
        val book = foundBook ?: return
        if (isBookSaved(book.isbn)) return
        viewModelScope.launch { repository.addBook(book.copy(userId = currentUid)) }
        foundBook = null
    }

    fun clearBookSearch() {
        foundBook = null
        searchError = ""
    }

    fun deleteBook(id: Int) {
        val book = books.find { it.id == id } ?: return
        viewModelScope.launch { repository.deleteBook(book) }
    }

    // ================= COMMUNITY SHELF =================
    // Grouped by ISBN: one entry per book, with everyone who recommended it.
    val groupedCommunityBooks: List<List<CommunityBook>>
        get() = communityBooks.groupBy { it.isbn }.values.toList()

    fun isRecommendedByMe(isbn: String): Boolean =
        communityBooks.any { it.isbn == isbn && it.ownerUid == currentUid }

    fun recommendBook(book: Book, onDone: (String) -> Unit) {
        if (isRecommendedByMe(book.isbn)) {
            onDone("You already recommended this book")
            return
        }
        viewModelScope.launch {
            try {
                repository.recommendBook(
                    CommunityBook(
                        isbn = book.isbn,
                        title = book.title,
                        author = book.author,
                        coverUrl = book.coverUrl,
                        recommendedBy = userName,
                        ownerUid = currentUid,
                        timestamp = System.currentTimeMillis()
                    )
                )
                onDone("Shared to Community Shelf")
            } catch (e: Exception) {
                onDone("Sharing failed. Check your internet.")
            }
        }
    }

    // Copy someone else's recommended book into MY bookshelf.
    fun saveCommunityBook(communityBook: CommunityBook) {
        if (isBookSaved(communityBook.isbn)) return
        viewModelScope.launch {
            repository.addBook(
                Book(
                    isbn = communityBook.isbn,
                    title = communityBook.title,
                    author = communityBook.author,
                    publishDate = "-",
                    pages = null,
                    coverUrl = communityBook.coverUrl,
                    userId = currentUid
                )
            )
        }
    }

    // Remove MY recommendation of this book (other users' recommendations stay).
    fun removeMyRecommendation(isbn: String) {
        communityBooks.filter { it.isbn == isbn && it.ownerUid == currentUid }
            .forEach { repository.removeRecommendation(it.id) }
    }

    // Stop listening to Firestore when the ViewModel is destroyed (avoid leaks).
    override fun onCleared() {
        communityListener?.remove()
        super.onCleared()
    }
}
