typealias SimpleCinema = Cinema
typealias ThreeDCinema = Cinema3D
typealias VIPCinema = VipCinema

fun main() {
    try {
        println("Сколько объектов?")
        val count = readln().toInt()
        val cinemas = arrayOfNulls<Cinema>(count)

        for (i in 0 until count) {
            println("\nОбъект ${i + 1}: 1-обычный 2-3D 3-VIP")
            when (readln().toInt()) {
                1 -> {
                    println("Название:")
                    val name = readln()
                    println("Сеанс:")
                    val session = readln()
                    println("Цена:")
                    val price = readln().toDouble()
                    cinemas[i] = Cinema(name, session, price)
                }
                2 -> {
                    println("Название:")
                    val name = readln()
                    println("Сеанс:")
                    val session = readln()
                    println("Цена:")
                    val price = readln().toDouble()
                    println("Цена очков:")
                    val glass = readln().toDouble()
                    cinemas[i] = Cinema3D(name, session, price, glass)
                }
                3 -> {
                    println("Название:")
                    val name = readln()
                    println("Сеанс:")
                    val session = readln()
                    println("Цена:")
                    val price = readln().toDouble()
                    println("VIP услуга:")
                    val service = readln()
                    println("Цена VIP:")
                    val vipPrice = readln().toDouble()
                    cinemas[i] = VipCinema(name, session, price, service, vipPrice)
                }
                else -> {
                    println("Неверно")

                }
            }
        }

        println("\nрезультат:")
        for (c in cinemas) {
            if (c != null) {
                println()
                c.PrintInfo()

                if (c is Cinema3D) {
                    println("Скидка на очки 10%: ${"%.2f".format(c.glassDiscount(10.0))}")
                    println("Есть 50 очков на 30 чел? ${if (c.hasGlasses(50, 30)) "Да" else "Нет"}")
                    println("Выручка 30 чел: ${"%.2f".format(c.Revenue(30))}")
                } else if (c is VipCinema) {
                    println("Полная VIP цена: ${"%.2f".format(c.totalVipPrice())}")
                    println("VIP выручка 20 чел: ${"%.2f".format(c.vipRevenue(20))}")
                    println("VIP места доступны? ${if (c.isVIPAvaible(20, 15)) "Да" else "Нет"}")
                } else {
                    println("Скидка 10%: ${"%.2f".format(c.discount(10.0))}")
                    println("Выручка 50 чел: ${"%.2f".format(c.Revenue(50))}")
                }
            }
        }

    } catch (e: NumberFormatException) {
        println("Введен не тот тип данных, который ожидался")
    }
}