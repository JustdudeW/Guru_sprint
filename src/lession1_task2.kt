fun main() {
    var applePrice: Double = 120.0
    var applesAmount: Int = 5
    var totalPrice = applePrice * applesAmount
    totalPrice += totalPrice * 0.05
    println("Общая стоимость с учётом налога 5%: $totalPrice руб.")
}