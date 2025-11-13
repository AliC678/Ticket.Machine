package com.tickets.seed

import com.tickets.core.Station
import com.tickets.core.bd

object SeedData {
    fun stations() = linkedMapOf(
        "Southampton Central" to Station("Southampton Central", bd(0.00), bd(0.00)), // origin context
        "Winchester"          to Station("Winchester",          bd(4.20), bd(7.20)),
        "Portsmouth Harbour"  to Station("Portsmouth Harbour",  bd(5.10), bd(8.80)),
        "Bournemouth"         to Station("Bournemouth",         bd(6.40), bd(11.00)),
        "Eastleigh"           to Station("Eastleigh",           bd(3.10), bd(5.40)),
    )
}
