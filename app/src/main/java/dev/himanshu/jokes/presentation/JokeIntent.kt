package dev.himanshu.jokes.presentation

import dev.himanshu.jokes.domain.model.Joke

sealed interface JokeIntent {
    data object GetJoke : JokeIntent
}


