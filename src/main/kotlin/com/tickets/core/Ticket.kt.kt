package com.tickets.core

import java.math.BigDecimal

data class Ticket(
    val origin: String,
    val destination: String,
    val type: TicketType,
    val price: BigDecimal
)
