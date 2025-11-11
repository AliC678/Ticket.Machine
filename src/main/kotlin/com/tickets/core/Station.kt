package com.tickets.core
import java.math.BigDecimal

data class Station(
    var name: String,
    var singlePrice: BigDecimal,
    var returnPrice: BigDecimal,
    var salesCount: Int = 0,
    var takings: BigDecimal = BigDecimal.ZERO.setScale(2)
)
