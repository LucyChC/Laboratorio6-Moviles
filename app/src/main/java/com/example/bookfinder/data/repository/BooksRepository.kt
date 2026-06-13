package com.example.bookfinder.data.repository

import com.example.bookfinder.data.model.BookItem
import com.example.bookfinder.data.remote.RetrofitClient

class BooksRepository {

    suspend fun searchBooks(query: String): List<BookItem> {
        val response = RetrofitClient.api.searchBooks(
            query = query,
            apiKey = "AIzaSyBoVEXkm3kh5oJUvYXVwnR7L-TJFAN8rXE"
        )

        return response.items ?: emptyList()
    }
}