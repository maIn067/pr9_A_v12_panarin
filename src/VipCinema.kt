class VipCinema: Cinema {
    var vipPrice: Double = 0.0
    var vipService: String = ""

    constructor()
    constructor(name: String, session: String, price: Double, vipService: String, vipPrice: Double): super(name, session, price){
        this.vipService = vipService
        this.vipPrice = vipPrice
    }

    override fun PrintInfo() {
        println("VIP-Фильм: $name, сеанс: $session")
        println("Билет: $price руб, VIP Сервис: $vipService - $vipPrice руб.")

    }

    override fun Revenue(viewers: Int): Double {
        return super.Revenue(viewers) + vipPrice * viewers
    }

    //Функция для показа полной стоимости с ВИП-услугами
    fun totalVipPrice(): Double{
        return price + vipPrice
    }

    //Функция для проверки ВИП'ов
    fun isVIPAvaible(vipSeats: Int, viewers: Int): Boolean{
        return vipSeats >= viewers
    }

    //Функция для подсчета дохода с випов
    fun vipRevenue(viewers: Int): Double{
        return vipPrice * viewers
    }
}