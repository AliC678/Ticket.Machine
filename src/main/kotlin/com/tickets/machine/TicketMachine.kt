package com.tickets.machine

import com.tickets.core.*
import java.math.BigDecimal
import java.math.RoundingMode

class TicketMachine(
    private val catalog: Catalog,
    private val calculator: PriceCalculator,
    private val origin: String
) {
    fun search(destination: String, type: TicketType): Ticket? {
        val st = catalog.find(destination) ?: return null
        val price = calculator.priceFor(st, type)
        return Ticket(origin, st.name, type, price)
    }

    fun buy(destination: String, type: TicketType, wallet: PaymentSession): String {
        val st = catalog.find(destination) ?: error("Destination not found")
        val price = calculator.priceFor(st, type)
        if (wallet.balance < price) error("Insufficient funds. Need £$price, have £${wallet.balance}")
        st.addTakings(price)
        wallet.balance = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP)
        return Ticket(origin, st.name, type, price).printBlock()
    }
}
