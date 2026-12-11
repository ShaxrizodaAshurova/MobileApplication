fun notify(message: String, channel: String = "Email"): String {
    return "[$channel] $message"
}

fun main() {
    println(notify("Server restarted"))

    println(notify("Server restarted", "SMS"))

    println(notify(channel = "Push", message = "Server restarted"))
}