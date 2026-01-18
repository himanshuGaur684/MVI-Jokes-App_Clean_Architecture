package dev.himanshu.jokes.domain.repository

import dev.himanshu.jokes.domain.model.Joke

interface JokeRepository {
    suspend fun getJoke(): Result<Joke>
}