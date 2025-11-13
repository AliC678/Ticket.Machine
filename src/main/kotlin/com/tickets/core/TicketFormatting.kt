package com.tickets.core

import java.text.DecimalFormat

private val df = DecimalFormat("0.00")

fun Ticket.printBlock(): String = """
***
[${origin}]
to
[${destination}]
Price: ${df.format(price)} [${if (type == TicketType.SINGLE) "Single" else "Return"}]
***
""".trimIndent()
