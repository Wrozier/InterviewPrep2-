package com.example.interviewprep.data.remote.api

import retrofit2.http.Url

data class Jokes (
    val id: String,
    val text: String,
    val iconUrl: String,
    val url : String
)