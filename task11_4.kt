class Task11Book4(
    var title: String,
    var author: String,
    var pages: Int
)

fun main() {

    val b1 = Task11Book4("Sample", "Someone", 0).let {
        it.pages = 400
        it
    }
    println(b1.title)

    val b2 = Task11Book4("Sample", "Someone", 0).apply {
        pages = 400
    }
    println(b2.title)
    
    val b3 = Task11Book4("Sample", "Someone", 400).also {
        println(it.title)
    }
    println(b3.title)
}