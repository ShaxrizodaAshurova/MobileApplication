import kotlinx.coroutines.*
fun main()=runBlocking{
    launch{
        delay(200)
        println("A is done")
    }
    launch{
        delay(100)
        println("B is done")
    }
    println("Start")
}
import kotlinx.coroutines.*
fun main()=runBlocking{
    launch{
        delay(200)
        println("A is done")
    }
    launch{
        delay(100)
        println("B is done")
    }
    println("Start")
}
