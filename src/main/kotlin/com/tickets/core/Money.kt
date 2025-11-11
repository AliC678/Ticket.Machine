package com.tickets.core
import java.math.BigDecimal
import java.math.RoundingMode

fun bd(s: String)  = BigDecimal(s).setScale(2, RoundingMode.HALF_UP)
fun bd(d: Double)  = BigDecimal.valueOf(d).setScale(2, RoundingMode.HALF_UP)
