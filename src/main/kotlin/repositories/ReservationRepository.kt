package main.kotlin.repositories

import main.kotlin.data.Reservation

object ReservationRepository {

    private val reservations = mutableListOf<Reservation>()

    init {
        reservations.add(Reservation(1L, 4L, 60, "Presencial"))
        reservations.add(Reservation(2L, 3L, 45, "Virtual"))
        reservations.add(Reservation(3L, 1L, 60, "Presencial"))
        reservations.add(Reservation(4L, 5L, 90, "Presencial"))
        reservations.add(Reservation(5L, 2L, 60, "Virtual"))
        reservations.add(Reservation(6L, 1L, 45, "Presencial"))
        reservations.add(Reservation(7L, 3L, 60, "Presencial"))
        reservations.add(Reservation(8L, 1L, 30, "Virtual"))
        reservations.add(Reservation(9L, 7L, 60, "Presencial"))
        reservations.add(Reservation(10L, 7L, 90, "Presencial"))
        reservations.add(Reservation(11L, 5L, 60, "Virtual"))
        reservations.add(Reservation(12L, 2L, 45, "Presencial"))
        reservations.add(Reservation(13L, 4L, 60, "Presencial"))
        reservations.add(Reservation(14L, 6L, 60, "Virtual"))
        reservations.add(Reservation(15L, 2L, 90, "Presencial"))
        reservations.add(Reservation(16L, 5L, 60, "Virtual"))
        reservations.add(Reservation(17L, 3L, 45, "Presencial"))
        reservations.add(Reservation(18L, 1L, 60, "Presencial"))
        reservations.add(Reservation(19L, 3L, 60, "Virtual"))
        reservations.add(Reservation(20L, 1L, 30, "Presencial"))
        reservations.add(Reservation(21L, 5L, 90, "Presencial"))
        reservations.add(Reservation(22L, 4L, 60, "Virtual"))
        reservations.add(Reservation(23L, 6L, 45, "Presencial"))
        reservations.add(Reservation(24L, 3L, 60, "Presencial"))
        reservations.add(Reservation(25L, 2L, 60, "Virtual"))
        reservations.add(Reservation(26L, 7L, 90, "Presencial"))
        reservations.add(Reservation(27L, 7L, 30, "Virtual"))
        reservations.add(Reservation(28L, 1L, 60, "Presencial"))
        reservations.add(Reservation(29L, 2L, 45, "Virtual"))
        reservations.add(Reservation(30L, 5L, 60, "Presencial"))
    }
}
