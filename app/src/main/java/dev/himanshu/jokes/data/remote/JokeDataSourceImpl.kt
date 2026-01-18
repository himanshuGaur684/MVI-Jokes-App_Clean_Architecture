package dev.himanshu.jokes.data.remote

import dev.himanshu.jokes.data.model.JokeDTO

class JokeDataSourceImpl(private val apiService: ApiService) : JokeDataSource {
    override suspend fun getJoke(): Result<JokeDTO> {
        try {
            val response = apiService.getJoke()
            if (response.isSuccessful) {
                val body = response.body()!!
                return Result.success(body)
            } else {
                return Result.failure(Exception(response.message().toString()))
            }
        } catch (e: Exception) {
            return Result.failure(e)
        }
    }
}