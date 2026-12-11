class Student(
    val name: String,
    val grades: List<Int>
) {
    fun average(): Double {
        return grades.sumOf { it }.toDouble() / grades.size
    }
}

fun main() {
    val amina = Student("Amina", listOf(85, 90, 78))
    val diyor = Student("Diyor", listOf(60, 72, 68, 74))

    println("${amina.name}: ${amina.average()}")
    println("${diyor.name}: ${diyor.average()}")
}