package com.example.a214186_fatimah2_drrimaniza_project2.data.api

import retrofit2.http.GET
import retrofit2.http.Path

interface DictionaryApiService {
    @GET("api/v2/entries/en/{word}")
    suspend fun getWordMeaning(
        @Path("word") word: String
    ): List<DictionaryResponse>
}

data class DictionaryResponse(
    val word: String = "",
    val phonetic: String? = null,
    val meanings: List<Meaning> = emptyList()
)

data class Meaning(
    val partOfSpeech: String = "",
    val definitions: List<Definition> = emptyList()
)

data class Definition(
    val definition: String = "",
    val example: String? = null
)