package com.tickets

import com.tickets.core.*
import com.tickets.machine.TicketMachine
import com.tickets.seed.SeedData
import java.math.BigDecimal

private const val ORIGIN = "Southampton Central"

fun main() {
    val catalog = Catalog(SeedData.stations())
    val calc = PriceCalculator()
    val machine = TicketMachine(catalog, calc, ORIGIN)
    val wallet = PaymentSession()

    println("Ticket Machine (Task A - Kotlin console)")
    while (true) {
        println("\n1) Search  2) Insert Money  3) Buy  4) List  0) Exit")
        print("> ")
        when (readLine()?.trim()) {
            "1" -> {
                print("Destination: "); val dest = readLine().orEmpty()
                print("Type (S/R): "); val t = readLine().orEmpty().trim().uppercase()
                val type = if (t.startsWith("S")) TicketType.SINGLE else if (t.startsWith("R")) TicketType.RETURN else {
                    println("Invalid type"); continue
                }
                val quote = machine.search(dest, type)
                if (quote == null) println("Destination not found.")
                else println("Quote: £${quote.price} ($type)")
            }
            "2" -> {
                print("Amount (e.g., 2.00): "); val s = readLine().orEmpty()
                try {
                    wallet.balance = wallet.balance.add(BigDecimal(s)).setScale(2)
                    println("Balance: £${wallet.balance}")
                } catch (_: Exception) { println("Invalid amount") }
            }
            "3" -> {
                print("Destination to buy: "); val dest = readLine().orEmpty()
                print("Type (S/R): "); val t = readLine().orEmpty().trim().uppercase()
                val type = if (t.startsWith("S")) TicketType.SINGLE else if (t.startsWith("R")) TicketType.RETURN else {
                    println("Invalid type"); continue
                }
                try {
                    val ticket = machine.buy(dest, type, wallet)
                    println(ticket)
                } catch (e: Exception) { println("Error: ${e.message}") }
            }
            "4" -> {
                println("Destinations:")
                catalog.all()
                    .filter { it.name != ORIGIN }
                    .forEach {
                        println("- ${it.name} (Single £${it.singlePrice}, Return £${it.returnPrice}, Takings £${it.takings})")
                    }
            }
            "0" -> return
            else -> println("Invalid choice")
        }
    }
}
