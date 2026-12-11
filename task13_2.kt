interface Shape {

    fun area(): Double

    fun describe(): String {
        return "This shape has an area of ${area()}"
    }
}

class Circle(val radius: Double) : Shape {

    override fun area(): Double {
        return Math.PI * radius * radius
    }
}

class Rectangle(
    val width: Double,
    val height: Double
) : Shape {

    override fun area(): Double {
        return width * height
    }
}

fun main() {
    val circle = Circle(2.0)
    val rectangle = Rectangle(3.0, 4.0)

    println(circle.describe())
    println(rectangle.describe())
}

// Lost: an interface cannot have a constructor or hold its own state.
// Gained: a class can implement multiple interfaces.