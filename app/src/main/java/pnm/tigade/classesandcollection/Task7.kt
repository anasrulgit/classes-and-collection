package pnm.tigade.classesandcollection

val Event.durationOfEvent: String
    get() = if (this.durationInMinutes < 60) {
        "short"
    } else {
        "long"
    }

fun main() {
    println("=== TUGAS 7: Extension Property Untuk Event ===\n")
    // Membuat beberapa event untuk testing
    val event1 = Event(
        title = "Wake up",
        description = "Time to get up",
        daypart = Daypart.MORNING,
        durationInMinutes = 0
    )

    val event2 = Event(
        title = "Eat breakfast",
        daypart = Daypart.MORNING,
        durationInMinutes = 15
    )

    val event3 = Event(
        title = "Learn about Kotlin",
        daypart = Daypart.AFTERNOON,
        durationInMinutes = 30
    )

    val event4 = Event(
        title = "Practice Compose",
        daypart = Daypart.AFTERNOON,
        durationInMinutes = 60
    )

    val event5 = Event(
        title = "Watch latest DevBytes video",
        daypart = Daypart.AFTERNOON,
        durationInMinutes = 10
    )

    val event6 = Event(
        title = "Check out latest Android Jetpack library",
        daypart = Daypart.EVENING,
        durationInMinutes = 45
    )

    // Menyimpan dalam list
    val events = mutableListOf(event1, event2, event3, event4, event5, event6)

    // Testing extension property - sesuai contoh di soal
    println("Duration of first event of the day: ${events[0].durationOfEvent}")

    // Menampilkan semua event dengan durasi
    println("\nSemua event dengan klasifikasi durasi:")
    events.forEachIndexed { index, event ->
        println("${index + 1}. ${event.title} - ${event.durationInMinutes} menit (${event.durationOfEvent})")
    }
}