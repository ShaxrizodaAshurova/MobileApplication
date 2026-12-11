fun absoluteValue(x: Int): Int = if (x < 0) -x else x

fun main() {
    println(absoluteValue(-10))
    println(absoluteValue(20))
}