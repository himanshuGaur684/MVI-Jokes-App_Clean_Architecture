package dev.himanshu.jokes.presentation

sealed interface JokeAction {
    data object GetJoke : JokeAction
}
