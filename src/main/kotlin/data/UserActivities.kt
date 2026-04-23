package main.kotlin.data

data class UserActivities(
    val id: Long,
    val userId: Long,
    val activitiesIds: MutableList<Long>
)
