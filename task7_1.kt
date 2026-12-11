class BasicBook(
    val title: String,
    val author: String,
    val pages: Int
)

fun main() {
    val book1 = BasicBook("Atomic Habits", "James Clear", 320)
    val book2 = BasicBook("Kotlin in Action", "Dmitry Jemerov", 360)

    println("${book1.title} by ${book1.author}")
    println("${book2.title} by ${book2.author}")
}