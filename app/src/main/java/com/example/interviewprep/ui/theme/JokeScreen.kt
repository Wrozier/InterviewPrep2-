package com.example.interviewprep.ui.theme

import android.R.attr.onClick
import android.R.attr.text
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.interviewprep.viewmodel.JokesViewModel

@Composable
fun JokeScreen(viewModel: JokesViewModel = hiltViewModel()) {
    val state by viewModel.jokeState.collectAsStateWithLifecycle()
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement =  Arrangement.Center
    ) {
        when (state) {
            is JokesViewModel.JokeUiState.Loading -> CircularProgressIndicator()
            is JokesViewModel.JokeUiState.Success -> {
                val joke = (state as JokesViewModel.JokeUiState.Success).joke
                AsyncImage(model = joke.iconUrl, contentDescription = "Chuck icon"
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(text = joke.text, style = MaterialTheme.typography.headlineMedium)

            }
            is JokesViewModel.JokeUiState.Error -> Text("Error: ${(state as JokesViewModel.JokeUiState.Error).message}")
            else -> Button(onClick = { viewModel.loadRandomJoke() }) {
                Text("Get Chuck Norris Fact")
            }
        }
    }



}