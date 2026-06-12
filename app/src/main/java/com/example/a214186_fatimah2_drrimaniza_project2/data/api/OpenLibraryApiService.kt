package com.example.a214186_fatimah2_drrimaniza_project2.data.api

import retrofit2.http.GET
import retrofit2.http.Query

interface OpenLibraryApiService {
    @GET("search.json")
    suspend fun searchBooks(
        @Query("q") query: String,
        @Query("limit") limit: Int = 3
    ): OpenLibraryResponse
}

data class OpenLibraryResponse(
    val docs: List<OpenLibraryBook> = emptyList()
)

data class OpenLibraryBook(
    val title: String = "",
    val author_name: List<String>? = null,
    val first_publish_year: Int? = null
)