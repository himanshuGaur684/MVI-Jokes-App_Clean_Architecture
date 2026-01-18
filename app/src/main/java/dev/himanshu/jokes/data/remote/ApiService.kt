package dev.himanshu.jokes.data.remote

import dev.himanshu.jokes.data.model.JokeDTO
import retrofit2.Response
import retrofit2.http.GET

interface ApiService {
    @GET("random_joke")
    suspend fun getJoke(): Response<JokeDTO>
}