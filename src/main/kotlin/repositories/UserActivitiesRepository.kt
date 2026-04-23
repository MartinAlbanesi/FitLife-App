package main.kotlin.repositories

import main.kotlin.data.UserActivities

object UserActivitiesRepository {

    private val userActivities = mutableListOf<UserActivities>()

    init {
        userActivities.add(
            UserActivities(
                1L,
                1510L,
                mutableListOf(1L, 3L, 12L, 27L, 5L, 19L, 8L, 30L, 2L, 14L, 22L, 9L)
            )
        )
        userActivities.add(
            UserActivities(
                2L,
                1504L,
                mutableListOf(1L, 3L, 6L, 17L, 30L, 11L, 24L, 3L, 29L, 18L, 6L, 10L)
            )
        )
        userActivities.add(
            UserActivities(
                3L,
                2802L,
                mutableListOf(1L, 3L, 25L, 7L, 14L, 30L, 2L, 12L, 28L, 19L, 5L, 25L)
            )
        )
    }

    fun get(): List<UserActivities> {
        return emptyList()
    }

}
