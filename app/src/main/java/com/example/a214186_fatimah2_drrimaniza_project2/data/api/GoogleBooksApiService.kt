package com.example.a214186_fatimah2_drrimaniza_project2.data.api

import retrofit2.http.GET
import retrofit2.http.Query

interface GoogleBooksApiService {
    @GET("books/v1/volumes")
    suspend fun searchGoogleBooks(
        @Query("q") query: String,
        @Query("maxResults") maxResults: Int = 3,
        @Query("printType") printType: String = "books"
    ): GoogleBooksResponse
}

data class GoogleBooksResponse(
    val items: List<GoogleBookItem>? = null
)

data class GoogleBookItem(
    val volumeInfo: GoogleVolumeInfo? = null
)

data class GoogleVolumeInfo(
    val title: String? = null,
    val authors: List<String>? = null,
    val publishedDate: String? = null,
    val description: String? = null
)
