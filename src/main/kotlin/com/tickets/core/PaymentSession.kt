package com.tickets.core

import java.math.BigDecimal
import java.math.RoundingMode

data class PaymentSession(var balance: BigDecimal = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP))
