package main.kotlin.repositories

import main.kotlin.data.Activity

object ActivityRepository {

    private val activities = mutableListOf<Activity>()

    init {
        activities.add(
            Activity(
                1L,
                "Yoga",
                "2025-10-02",
                "21:00",
                "Sede Belgrano",
                "Juan Perez",
                "https://images.unsplash.com/photo-1506126613408-eca07ce68773?ixlib=rb-4.0.3&auto=format&fit=crop&w=768&q=80",
                20
            )
        )

        activities.add(
            Activity(
                2L,
                "Crossfit",
                "2025-12-29",
                "20:00",
                "Sede Caballito",
                "Maria Garcia",
                "https://images.unsplash.com/photo-1541534741688-6078c6bfb5c5?ixlib=rb-4.0.3&auto=format&fit=crop&w=768&q=80",
                15
            )
        )

        activities.add(
            Activity(
                3L,
                "Spinning",
                "2021-07-30",
                "22:00",
                "Sede Palermo",
                "Carlos Sanchez",
                "https://images.unsplash.com/photo-1571019613454-1cb2f99b2d8b?ixlib=rb-4.0.3&auto=format&fit=crop&w=768&q=80",
                25
            )
        )

        activities.add(
            Activity(
                4L,
                "Zumba",
                "2025-11-16",
                "20:00",
                "Sede Almagro",
                "Lucia Gomez",
                "https://images.unsplash.com/photo-1524594152303-9fd13543fe6e?ixlib=rb-4.0.3&auto=format&fit=crop&w=768&q=80",
                30
            )
        )

        activities.add(
            Activity(
                5L,
                "Musculación",
                "2025-09-21",
                "19:00",
                "Sede Nuñez",
                "Ricardo Fort",
                "https://images.unsplash.com/photo-1534438327276-14e5300c3a48?ixlib=rb-4.0.3&auto=format&fit=crop&w=768&q=80",
                50
            )
        )

        activities.add(
            Activity(
                6L,
                "Pilates",
                "2025-11-09",
                "21:00",
                "Sede Flores",
                "Elena White",
                "https://images.unsplash.com/photo-1518611012118-696072aa579a?ixlib=rb-4.0.3&auto=format&fit=crop&w=768&q=80",
                12
            )
        )

        activities.add(
            Activity(
                7L,
                "Bodybuilding",
                "2025-07-18",
                "20:00",
                "Sede Recoleta",
                "Arnold Schwarzenegger",
                "https://images.unsplash.com/photo-1583454110551-21f2fa2afe61?ixlib=rb-4.0.3&auto=format&fit=crop&w=768&q=80",
                40
            )
        )
    }
}
