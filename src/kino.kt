class kino (val name: String,var price: Double, var film: Int)
{
    fun priseup(percent:Int){
    price += price * percent /100
    println("Цена повышена до $price")
    }
    fun addfilm(){
        film++
        println("Добавлен фильм!,Теперь их $film")
    }
    fun showInfo(){
        println("""
            Кинотеатр: $name
            Цена билета:$price руб
            Фильмов: $film
        """.trimIndent())
    }
}














