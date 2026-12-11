fun isPassing(score: Int): Boolean = score >= 60

fun main() {
    val scores = listOf(45, 60, 82, 59, 91, 60, 33)

    val passingScores = scores.filter {
        isPassing(it)
    }

    println(passingScores)
}