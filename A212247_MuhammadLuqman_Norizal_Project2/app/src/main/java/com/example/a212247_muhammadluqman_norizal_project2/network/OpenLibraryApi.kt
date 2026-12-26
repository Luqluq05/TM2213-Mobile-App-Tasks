package com.example.a212247_muhammadluqman_norizal_project2.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

// ---------- 1. The shape of the JSON that Open Library sends back ----------
// Example: https://openlibrary.org/api/books?bibkeys=ISBN:9780140328721&format=json&jscmd=data
// Returns { "ISBN:9780140328721": { "title": "...", "authors": [{"name": "..."}], ... } }
// Every field is nullable because some books are missing some data.
data class OpenLibraryBook(
    val title: String?,
    val authors: List<OpenLibraryAuthor>?,
    val publish_date: String?,
    val number_of_pages: Int?,
    val cover: OpenLibraryCover?
)

data class OpenLibraryAuthor(val name: String?)

data class OpenLibraryCover(val small: String?, val medium: String?, val large: String?)

// ---------- 2. The Retrofit interface: one function = one API endpoint ----------
interface OpenLibraryApi {
    @GET("api/books")
    suspend fun getBookByIsbn(
        @Query("bibkeys") bibkeys: String,           // "ISBN:9780140328721"
        @Query("format") format: String = "json",
        @Query("jscmd") jscmd: String = "data"
    ): Map<String, OpenLibraryBook>                   // empty map = book not found
}

// ---------- 3. One Retrofit object for the whole app ----------
object RetrofitInstance {
    private const val BASE_URL = "https://openlibrary.org/"

    val api: OpenLibraryApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())   // JSON -> Kotlin
            .build()
            .create(OpenLibraryApi::class.java)
    }
}
