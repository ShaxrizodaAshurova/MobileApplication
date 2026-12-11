class User private constructor(val name: String) {

    companion object {

        fun create(name: String): User {
            return User(name)
        }
    }
}

fun main() {
    val user = User.create("Amin")

    println(user.name)
}