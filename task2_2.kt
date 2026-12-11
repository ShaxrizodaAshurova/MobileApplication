fun printReceipt(item: String, price: Int) {
    val receipt = """
        Item: "$item"
        Price: $$price
        Thank you for your purchase!
    """.trimIndent()

    println(receipt)
}

fun main() {
    printReceipt("Kotlin Mug", 12)
    printReceipt("Kotlin Sticker Pack", 5)
}
