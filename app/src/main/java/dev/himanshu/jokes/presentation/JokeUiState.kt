package dev.himanshu.jokes.presentation

import androidx.compose.runtime.Immutable
import dev.himanshu.jokes.domain.model.Joke

@Immutable
data class JokeUiState(
    val isLoading: Boolean = false,
    val error: String = "",
    val joke: Joke? = null
)
