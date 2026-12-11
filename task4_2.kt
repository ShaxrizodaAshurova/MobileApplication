fun main() {
    val menu = mapOf(
        "Burger" to 35000,
        "Pizza" to 60000,
        "Coffee" to 15000,
        "Salad" to 25000
    )

    for ((name, price) in menu) {
        println("$name costs $price sum")
    }


    val total = menu.values.sum()
    println("Total menu value: $total sum")

    val cheapest = menu.minBy { it.value }
    val mostExpensive = menu.maxBy { it.value }

    println("Cheapest item: ${cheapest.key} - ${cheapest.value} sum")
    println("Most expensive item: ${mostExpensive.key} - ${mostExpensive.value} sum")
}