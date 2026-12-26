package com.example.a212247_muhammadluqman_norizal_project2.data

// A book that a student recommended to everyone.
// Stored in Firebase Firestore (collection "community_books"), NOT in Room.
// Firestore needs default values (an empty constructor) to turn a document back into this class.
data class CommunityBook(
    val id: String = "",              // Firestore document id
    val isbn: String = "",
    val title: String = "",
    val author: String = "",
    val coverUrl: String? = null,
    val recommendedBy: String = "",       // display name of the student
    val ownerUid: String = "",            // Firebase Auth user id (only the owner can delete)
    val timestamp: Long = 0L          // when it was shared (for sorting, newest first)
)
