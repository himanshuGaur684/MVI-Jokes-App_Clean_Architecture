package dev.himanshu.jokes.data.model

data class JokeDTO(
    val id: Int,
    val punchline: String,
    val setup: String,
    val type: String
)