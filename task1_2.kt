
fun main() {
    val price = 3000
    var stock = 10
    var totalCollected = 0

    stock -= 1
    totalCollected += price
    println("Stock: $stock, Total collected: $totalCollected")


    stock -= 1
    totalCollected += price
    println("Stock: $stock, Total collected: $totalCollected")

    stock -= 1
    totalCollected += price
    println("Stock: $stock, Total collected: $totalCollected")

    println("Grand total collected: $totalCollected")
}
