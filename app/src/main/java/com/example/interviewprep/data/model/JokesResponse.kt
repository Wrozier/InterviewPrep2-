package com.example.interviewprep.data.model

import com.example.interviewprep.data.remote.api.Jokes

data class JokesResponse(
    val categories: List<Any>,
    val created_at: String,
    val icon_url: String,
    val id: String,
    val updated_at: String,
    val url: String,
    val value: String
)

