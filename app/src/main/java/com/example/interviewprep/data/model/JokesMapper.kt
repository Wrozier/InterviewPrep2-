package com.example.interviewprep.data.model


import com.example.interviewprep.data.remote.api.Jokes

fun JokesResponse.toDomain(): Jokes {
    return Jokes(
        id = id,
        value = value,
        icon_Url = icon_url
    )
}