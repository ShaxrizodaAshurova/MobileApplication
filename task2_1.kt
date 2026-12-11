fun main() {
    val customer = "Diyor"
    val total = 145000

    println("Hi $customer, your order of $total sum is confirmed.")

    println("Free delivery: ${if (total >= 100000) "Yes" else "No"}")
}
