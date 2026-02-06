package ru.mrtk

fun main() {
    val amount = 500000L
    val commission = calculateCommission(amount)
    println(commission)
}

fun calculateCommission(amount: Long): Long {
    val commissionPercentage = 0.75
    val minCommission = 3500L

    val percentageCommission = (amount * commissionPercentage / 100).toLong()
    return if (percentageCommission > minCommission) percentageCommission else minCommission
}