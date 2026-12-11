open class Vehicle(
    val make: String,
    val model: String
) {

    open fun honk(): String {
        return "Beep!"
    }
}

class Car(
    make: String,
    model: String,
    val numberOfDoors: Int
) : Vehicle(make, model) {

    override fun honk(): String {
        return "Honk honk!"
    }
}

fun main() {
    val car = Car("Chevrolet", "Cobalt", 4)

    println("${car.make} ${car.model}: ${car.honk()}")
}