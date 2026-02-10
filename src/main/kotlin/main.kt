fun main() {
    val basicDiscount = 100
    val discount = 0.05
    val additionalDiscount = 0.01

    val amount = 15000

    val isRegular = true


    var result = if (amount in 1001..10000) {
        amount - basicDiscount
    } else if (amount > 10000) {
        amount - (amount * discount).toInt()
    } else {
        amount
    }

    if (isRegular) {
        result -= (result * additionalDiscount).toInt()
    }

    print("Стоимость: $result")
}