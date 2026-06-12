package com.example.a214186_fatimah2_drrimaniza_project2.data.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object QuoteRepository {

    private val dictionaryRetrofit = Retrofit.Builder()
        .baseUrl("https://api.dictionaryapi.dev/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val openLibraryRetrofit = Retrofit.Builder()
        .baseUrl("https://openlibrary.org/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()



    private val dictionaryApi =
        dictionaryRetrofit.create(DictionaryApiService::class.java)

    private val openLibraryApi =
        openLibraryRetrofit.create(OpenLibraryApiService::class.java)


    suspend fun getWordMeaning(word: String): DictionaryResponse {
        return dictionaryApi.getWordMeaning(word).first()
    }

    suspend fun searchOpenLibraryBooks(query: String): OpenLibraryResponse {
        return openLibraryApi.searchBooks(query)
    }


}