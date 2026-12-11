fun main() {
    val attempts = listOf(1111, 4321, 9999)
    val correctPin = 4321

    var i = 0
    var unlocked = false

    while (i < attempts.size && !unlocked) {
        if (attempts[i] == correctPin) {
            unlocked = true
        } else {
            println("Wrong PIN: ${attempts[i]}")
        }

        i++
    }

    println(if (unlocked) "Card unlocked" else "Card locked")


}