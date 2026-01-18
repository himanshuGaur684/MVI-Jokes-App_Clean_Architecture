package dev.himanshu.jokes.domain.useCases

import dev.himanshu.jokes.domain.repository.JokeRepository
import javax.inject.Inject

class GetJokeUseCase @Inject constructor(private val jokeRepository: JokeRepository) {
    suspend operator fun invoke() = jokeRepository.getJoke()
}