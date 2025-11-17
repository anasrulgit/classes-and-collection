package pnm.tigade.classesandcollection

data class OldEvent (
    val title: String,
    val description: String? = null,
    val daypart: String,
    val durationInMinutes: Int
)

fun main() {
    println("=== TUGAS 1: Membuat Instance Event ===\n")

    // Membuat instance Event sesuai contoh - Tugas 1
    val event = OldEvent(
        title = "Study Kotlin",
        description = "Commit to studying Kotlin at least 15 minutes per day",
        daypart = "Evening",
        durationInMinutes = 15
    )

    // Mencetak detail event
    println("Event created:")
    println(event)

    println("\n--- Event Details ---")
    println("Judul: ${event.title}")
    println("Deskripsi: ${event.description}")
    println("Pemisahan hari: ${event.daypart}")
    println("Durasi: ${event.durationInMinutes} menit")
}