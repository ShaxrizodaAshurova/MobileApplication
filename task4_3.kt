fun main() {
    val signIns = listOf(
        "Aziz",
        "Nodira",
        "Aziz",
        "Bekzod",
        "Nodira",
        "Aziz"
    )

    val uniqueStudents: Set<String> = signIns.toSet()

    val attendance: Map<String, Boolean> =
        uniqueStudents.associateWith { true }

    println("Attendance: $attendance")
    println("Unique students present: ${attendance.size}")
}