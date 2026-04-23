package main.kotlin.data

data class Activity(
    val id: Long,
    val name: String,
    val date: String,
    val time: String,
    val location: String,
    val instructor: String,
    val image: String,
    val capacity: Int
)
