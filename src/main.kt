fun main(){

    val prokat = mutableListOf<kino>()
    for (i in 1..3) {
        println("Название")
        val name = readln()
        println("Цена билетов:")
        val price = readln().toDouble()
        println("Кол-во фильмов:")
        val film = readln().toInt()
        prokat.add(kino(name,price,film))
    }

    println("\n==== Инофрмация о Кинотеатрах ====")
    for (kino in prokat){
        println()
        kino.showInfo()
    }
println("\n тест функций")
    prokat[0].showInfo()
    prokat[0].priseup(10)
    prokat[0].addfilm()
    prokat[0].showInfo()
}