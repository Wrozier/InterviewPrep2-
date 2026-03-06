package com.example.interviewprep.data.repository

import com.example.interviewprep.data.model.JokesResponse    // ← usually this one (check naming)
import com.example.interviewprep.data.remote.api.ChuckNorrisApi
import com.example.interviewprep.data.remote.api.Jokes        // ← is this the domain model?
import retrofit2.http.GET
import javax.inject.Inject
import com.example.interviewprep.data.model.toDomain   // or wherever it lives

class JokesRepositoryImpl @Inject constructor(
    private val api: ChuckNorrisApi
) : JokesRepository {

    override suspend fun getRandomJokes(category: String?): Result<Jokes> =
        try {
            val response = api.getRandomJokes(category)
            Result.success(response.toDomain())
        } catch (e: Exception) {
            Result.failure(e)
        }
}