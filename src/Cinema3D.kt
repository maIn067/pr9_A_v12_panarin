class Cinema3D: Cinema {
    var glassPrice: Double = 0.0

    constructor()

    constructor(name: String, session: String, price: Double, glassPrice: Double): super(name, session, price){
       this.glassPrice = glassPrice
    }

    override fun PrintInfo() {
        println("3D Фильм: $name, Сеанс: $session, Цена билета: $price руб.")
        println("Цена очков: $glassPrice руб.")
    }

    override fun Revenue(viewers: Int): Double {
        return super.Revenue(viewers) + glassPrice * viewers
    }

    //Функция для скидки с очками
    fun glassDiscount(percent: Double): Double{
        return  glassPrice * (1 - percent / 100)
    }

    //Функция для проверки наличия очков
    fun hasGlasses(available: Int, viewers: Int): Boolean{
        return available >= viewers
    }

    //Общая цена со всеми скидками/наценками
    fun totalWithDiscount(viewers: Int, percent: Double): Double{
        return Revenue(viewers) * (1 - percent / 100)
    }
}