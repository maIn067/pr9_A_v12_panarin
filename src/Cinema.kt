open class Cinema {
    var name: String = ""
    var session: String = ""
    var price: Double = 0.0
    constructor()

    constructor(name: String, session: String, price: Double){
        this.name = name
        this.session = session
        this.price = price
    }

    //Функция, выводящая базовую информацию о фильме
    open fun PrintInfo(){
        println("Фильм: $name, Сеанс: $session, Цена: $price руб.")
    }

    //Функция для расчета выручки
    open fun Revenue(viewers: Int): Double{
        return price * viewers
    }

    //Расчет цены со скидкой
    open fun discount(percent: Double): Double{
        return price * (1 - percent / 100)
    }
}