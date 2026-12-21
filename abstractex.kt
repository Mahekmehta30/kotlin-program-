abstract class demo
{
    abstract fun a()

    fun d()
    {
        println("kotlin here")
    }
}
class demo1 : demo()
{
    override fun a() {
        println("This is my kotlin programming language")
    }
}
fun main()
{
    val b = demo1()
    b.d()
    b.a()
}