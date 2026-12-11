class Task11Book3(
    var title: String,
    var author: String,
    var pages: Int
)

fun main() {
    val book = Task11Book3(
        "Atomic Habits",
        "James Clear",
        320
    ).also {
        println("Created book: ${it.title}")
    }
}