
fun main(){
    take()
}

fun take() {

    println("Enter Your Valo Name : ")
//Elvis Operator in Kotlin Use under the line ?:
    val input = readLine()  ?: "________BLANK LINE __"

    val uppercase = input.uppercase()
    val lowercaser = input.lowercase()

    println("tomer Upper caser ta holo : $uppercase")
   println("TOmer lowcase ta holo : $lowercaser")

}
