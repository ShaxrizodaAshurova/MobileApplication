fun Int.isPrime(): Boolean {
    if (this < 2) return false

    for (divisor in 2 until this) {
        if (this % divisor == 0) {
            return false
        }
    }

    return true
}

fun main() {
    for (n in 2..20) {
        if (n.isPrime()) {
            println(n)
        }
    }
}