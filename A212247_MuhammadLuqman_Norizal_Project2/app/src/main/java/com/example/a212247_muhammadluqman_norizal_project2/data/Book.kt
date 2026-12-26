package com.example.a212247_muhammadluqman_norizal_project2.data

import androidx.room3.Entity
import androidx.room3.PrimaryKey
import java.util.UUID

// A book saved in the user's private "My Bookshelf" (Room table "books").
@Entity(tableName = "books")
data class Book(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val isbn: String,
    val title: String,
    val author: String,
    val publishDate: String,
    val pages: Int?,               // null if Open Library doesn't know
    val coverUrl: String?,         // null if there is no cover picture
    val userId: String = "",
    val cloudId: String = UUID.randomUUID().toString()
)
