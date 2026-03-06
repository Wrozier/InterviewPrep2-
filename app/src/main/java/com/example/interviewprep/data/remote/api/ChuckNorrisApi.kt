package com.example.interviewprep.data.remote.api

import com.example.interviewprep.data.model.JokesResponse
import com.example.interviewprep.data.model.JokesResponse
import com.google.android.libraries.places.api.net.SearchResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface  ChuckNorrisApi {

    @GET ("jokes/random")
    suspend fun getRandomJokes(
        @Query("category") category :String?

    ): JokesResponse

    @GET("jokes/categories")
    suspend fun getCategories(): List<String>

    @GET("jokes/search")
    suspend fun searchJokes(@Query("query") query: String): SearchResponse
}