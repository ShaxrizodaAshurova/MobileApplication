class Task11Book2(
    var title: String = "",
    var author: String = "",
    var pages: Int = 0
)

fun main() {
    val book = Task11Book2().apply {
        title = "Kotlin in Action"
        author = "Dmitry Jemerov"
        pages = 360
    }

    println(book.title)
    println(book.author)
    println(book.pages)
}