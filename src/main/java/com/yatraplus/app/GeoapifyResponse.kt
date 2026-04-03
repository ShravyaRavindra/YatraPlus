package com.yatraplus.app

data class GeoapifyResponse(
    val features: List<Feature>
)

data class Feature(
    val properties: Properties
)

data class Properties(
    val name: String?,
    val formatted: String?,
    val address_line1: String?,
    val address_line2: String?,
    val distance: Double?,
    val lon: Double?,
    val lat: Double?,
    val categories: List<String>?
)
