fun buildGreeting(action: StringBuilder.() -> Unit): String {
    val builder = StringBuilder()

    builder.action()

    return builder.toString()
}

fun main() {
    val message = buildGreeting {
        append("Hello, ")
        append("class! ")
        append("Welcome to Kotlin.")
    }

    println(message)
}