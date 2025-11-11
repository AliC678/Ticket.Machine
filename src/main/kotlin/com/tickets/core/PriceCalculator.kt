package com.tickets.core

import java.math.BigDecimal

class PriceCalculator {
    fun priceFor(station: Station, type: TicketType): BigDecimal =
        if (type == TicketType.SINGLE) station.singlePrice else station.returnPrice
}
