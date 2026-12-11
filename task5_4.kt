fun main() {
    for (n in 1..30) {

        val output = when {
            n % 15 == 0 -> "FizzBuzz"
            n % 3 == 0 -> "Fizz"
            n % 5 == 0 -> "Buzz"
            else -> n.toString()
        }

        println(output)
    }
}