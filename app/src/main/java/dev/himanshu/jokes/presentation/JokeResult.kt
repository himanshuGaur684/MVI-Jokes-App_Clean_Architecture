package dev.himanshu.jokes.presentation

import dev.himanshu.jokes.domain.model.Joke

sealed interface JokeResult {
    data object Loading : JokeResult
    data class Error(val message: String) : JokeResult
    data class Success(val joke: Joke) : JokeResult
}