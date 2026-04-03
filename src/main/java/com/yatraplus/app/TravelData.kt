package com.yatraplus.app

data class Destination(
    val name: String,
    val category: String,
    val description: String
)

val destinations = listOf(
    Destination("Coorg", "Nature", "Hill station with waterfalls"),
    Destination("Hampi", "History", "Ancient temples and monuments"),
    Destination("Gokarna", "Beach", "Beautiful beaches and temples"),
    Destination("Mysore Palace", "Heritage", "Royal historical landmark"),
    Destination("Jog Falls", "Nature", "India's second-highest waterfall"),
    Destination("Chikmagalur", "Nature", "Coffee estates and hills"),
    Destination("Udupi", "Temple", "Famous Krishna temple and beaches"),
    Destination("Badami", "History", "Rock-cut cave temples")
)
