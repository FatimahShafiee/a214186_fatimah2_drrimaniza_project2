package com.example.a214186_fatimah2_drrimaniza_project2.data.api


import retrofit2.http.GET

interface QuoteApiService {
    @GET("random")
    suspend fun getRandomQuote(): List<QuoteResponse>
}