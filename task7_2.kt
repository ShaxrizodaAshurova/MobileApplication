data class Book(
    val title: String,
    val author: String,
    val pages: Int
)

fun main() {
    val book1 = Book("Atomic Habits", "James Clear", 320)

    val book2 = Book("Atomic Habits", "James Clear", 320)

    val revisedEdition = book1.copy(pages = 340)

    println(book1)
    println(book1 == book2)
    println(revisedEdition)
}