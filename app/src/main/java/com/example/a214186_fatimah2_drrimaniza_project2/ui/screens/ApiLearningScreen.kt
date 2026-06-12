package com.example.a214186_fatimah2_drrimaniza_project2.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.a214186_fatimah2_drrimaniza_project2.data.api.OpenLibraryBook
import com.example.a214186_fatimah2_drrimaniza_project2.data.api.QuoteRepository
import kotlinx.coroutines.launch

@Composable
fun ApiLearningScreen(
    onBackClick: () -> Unit
) {
    var wordInput by remember { mutableStateOf("education") }
    var wordResult by remember { mutableStateOf("Search a word to view its meaning.") }
    var phonetic by remember { mutableStateOf("") }

    var openLibraryInput by remember { mutableStateOf("learning") }
    var openLibraryBooks by remember { mutableStateOf<List<OpenLibraryBook>>(emptyList()) }

    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }

    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        Text(
            text = "Study Resources Hub",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Search words and learning books to support your study session.",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "📖 Word Explorer",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = wordInput,
                    onValueChange = { wordInput = it },
                    label = { Text("Enter English word") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(10.dp))

                Button(
                    onClick = {
                        scope.launch {
                            isLoading = true
                            errorMessage = ""

                            try {
                                val result = QuoteRepository.getWordMeaning(wordInput.trim())

                                phonetic = result.phonetic ?: ""

                                val firstMeaning = result.meanings.firstOrNull()
                                val firstDefinition = firstMeaning?.definitions?.firstOrNull()

                                wordResult =
                                    "Word: ${result.word}\n" +
                                            "Part of Speech: ${firstMeaning?.partOfSpeech ?: "-"}\n" +
                                            "Meaning: ${firstDefinition?.definition ?: "No definition found."}"

                            } catch (e: Exception) {
                                errorMessage = "Unable to find word meaning."
                            }

                            isLoading = false
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Search Word")
                }

                Spacer(modifier = Modifier.height(12.dp))

                if (phonetic.isNotBlank()) {
                    Text("Pronunciation: $phonetic")
                    Spacer(modifier = Modifier.height(8.dp))
                }

                Text(wordResult)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "📚 Open Library Finder",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = openLibraryInput,
                    onValueChange = { openLibraryInput = it },
                    label = { Text("Search book topic") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(10.dp))

                Button(
                    onClick = {
                        scope.launch {
                            isLoading = true
                            errorMessage = ""

                            try {
                                val result = QuoteRepository.searchOpenLibraryBooks(openLibraryInput.trim())
                                openLibraryBooks = result.docs
                            } catch (e: Exception) {
                                errorMessage = "Unable to load Open Library books."
                            }

                            isLoading = false
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Find Open Library Books")
                }

                Spacer(modifier = Modifier.height(12.dp))

                if (openLibraryBooks.isEmpty()) {
                    Text("Search for learning books by topic.")
                } else {
                    openLibraryBooks.forEach { book ->
                        BookResultItem(
                            title = book.title,
                            author = book.author_name?.joinToString(", ") ?: "Unknown author",
                            year = book.first_publish_year?.toString() ?: "Unknown year"
                        )
                    }
                }
            }
        }

        if (isLoading) {
            Spacer(modifier = Modifier.height(16.dp))
            CircularProgressIndicator()
        }

        if (errorMessage.isNotBlank()) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedButton(
            onClick = onBackClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back")
        }

        Spacer(modifier = Modifier.height(30.dp))
    }
}

@Composable
fun BookResultItem(
    title: String,
    author: String,
    year: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp),
        elevation = CardDefaults.cardElevation(3.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Text("Author: $author")
            Text("Year: $year")
        }
    }
}