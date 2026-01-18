package dev.himanshu.jokes.data.repository

import dev.himanshu.jokes.data.remote.JokeDataSource
import dev.himanshu.jokes.domain.model.Joke
import dev.himanshu.jokes.domain.repository.JokeRepository

class JokeRepositoryImpl(private val dataSource: JokeDataSource) : JokeRepository {
    override suspend fun getJoke(): Result<Joke> {
        return dataSource.getJoke().map { jokeDTO ->
            Joke(
                id = jokeDTO.id,
                punchline = jokeDTO.punchline,
                setup = jokeDTO.setup,
                type = jokeDTO.type
            )
        }
    }
}