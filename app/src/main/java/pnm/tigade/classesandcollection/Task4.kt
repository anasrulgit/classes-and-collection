package pnm.tigade.classesandcollection

fun main() {
    println("\n=== TUGAS 4: Ringkasan Event Singkat ===\n")

// Membuat beberapa event sesuai contoh di gambar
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

    val events = mutableListOf<Event>(event1, event2, event3, event4, event5, event6)

    println("Total events: ${events.size}")
    println("\nDaftar semua events:")
    events.forEachIndexed { index, e ->
        println("${index + 1}. ${e.title} - ${e.daypart} - ${e.durationInMinutes} menit")
    }

// Menampilkan events berdasarkan daypart
    println("\n--- Events Berdasarkan Waktu ---")

    println("\nMORNING:")
    events.filter { it.daypart == Daypart.MORNING }.forEach {
        println("  - ${it.title} (${it.durationInMinutes} menit)")
    }

    println("\nAFTERNOON:")
    events.filter { it.daypart == Daypart.AFTERNOON }.forEach {
        println("  - ${it.title} (${it.durationInMinutes} menit)")
    }

    println("\nEVENING:")
    events.filter { it.daypart == Daypart.EVENING }.forEach {
        println("  - ${it.title} (${it.durationInMinutes} menit)")
    }

// Statistik
    println("\n--- Statistik ---")
    val totalDuration = events.sumOf { it.durationInMinutes }
    println("Total durasi semua events: $totalDuration menit")

    val shortestEvent = events.minByOrNull { it.durationInMinutes }
    val longestEvent = events.maxByOrNull { it.durationInMinutes }

    println("Event terpendek: ${shortestEvent?.title} (${shortestEvent?.durationInMinutes} menit)")
    println("Event terpanjang: ${longestEvent?.title} (${longestEvent?.durationInMinutes} menit)")

// Filter event dengan durasi < 60 menit
    val shortEvents = events.filter { it.durationInMinutes < 60 }
    println("You have ${shortEvents.size} short events.")

// Menampilkan detail event singkat
    println("\nDaftar event singkat (< 60 menit):")
    shortEvents.forEach { event ->
        println("  - ${event.title}: ${event.durationInMinutes} menit")
    }
}