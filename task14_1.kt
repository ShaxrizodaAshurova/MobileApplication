object AppConfig {

    val appName = "GradeBook"
    var isDebug = false

    fun toggleDebug() {
        isDebug = !isDebug
    }
}

fun main() {
    println(AppConfig.appName)

    AppConfig.toggleDebug()

    println(AppConfig.isDebug)
}