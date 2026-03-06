package com.example.interviewprep.data.repository

interface JokesRepository {
    suspend fun getRandomJoke(category: String?): String? = null : Result <Jokes>
}