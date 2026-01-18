package dev.himanshu.jokes.data.remote

import dev.himanshu.jokes.data.model.JokeDTO

interface JokeDataSource {
    suspend fun getJoke(): Result<JokeDTO>
}
