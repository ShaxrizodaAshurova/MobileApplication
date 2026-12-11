
fun describeString(maybeString: String?): String {
    if (maybeString != null && maybeString.length > 0) {
        return maybeString
    }

    return "empty or null"
}


fun describeStringElvis(maybeString: String?): String {
    return maybeString?.takeIf { it.isNotEmpty() } ?: "empty or null"
}

fun main() {
    println(describeString("Hello"))
    println(describeString(null))
    println(describeString(""))

    println(describeStringElvis("Kotlin"))
    println(describeStringElvis(null))
    println(describeStringElvis(""))
}