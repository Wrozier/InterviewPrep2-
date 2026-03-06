package com.example.interviewprep.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.interviewprep.data.model.jokesResponse
import com.example.interviewprep.data.remote.api.Jokes
import com.example.interviewprep.data.repository.JokesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class JokesViewModel @Inject constructor(
    private  val respository: JokesRepository
): ViewModel() {
    private val _jokeState =  MutableStateFlow<jokesResponse>(jokesResponse(jokes))
    val jokeState : StateFlow<jokesResponse> =  _jokeState.asStateFlow()


    private val _categories =  MutableStateFlow<List<String>>(emptyList())
    val categories : StateFlow<List<String>> =  _categories.asStateFlow()

    init {
        loadCategories()
    }

    fun loadRandomJoke(category: String? = null) {
        viewModelScope.launch{
            _jokeState.value = JokeUiState.Loading
            repository.getRandomJoke(category)
                .onSuccess { _jokeState.value = JokeUiState.Success(it)}
                .onFailue {  _jokeState.value = JokeUiState.Error(it.message ?: "Error ") }
        }
    }

    private fun loadCategories() {
        viewModelScope.launch {

        }
    }

    sealed interface JokeUiState {
            data object Idle : JokeUiState
            data object Loading : JokeUiState
            data class   Success(val joke: Jokes) : JokeUiState
            data class    Error    (val message : String) : JokeUiState
    }






}