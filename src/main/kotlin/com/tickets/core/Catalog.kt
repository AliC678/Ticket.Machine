package com.tickets.core

class Catalog(seed: Map<String, Station>) {
    private val map: MutableMap<String, Station> = linkedMapOf()
    init { seed.values.forEach { map[it.name.lowercase()] = it } }

    fun find(name: String?): Station? = name?.trim()?.lowercase()?.let { map[it] }
    fun all(): List<Station> = map.values.toList()
}
