package main.kotlin.data

data class Reservation(
    val id: Long,
    val activityId: Long,
    val duration: Int, // en minutos
    val type: String // Ej: "Presencial", "Virtual"
)
