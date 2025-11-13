package com.tickets.core

import java.math.BigDecimal
import java.math.RoundingMode

fun Station.addTakings(amount: BigDecimal) {
    require(amount >= BigDecimal.ZERO) { "amount must be >= 0" }
    takings = takings.add(amount).setScale(2, RoundingMode.HALF_UP)
    salesCount += 1
}
