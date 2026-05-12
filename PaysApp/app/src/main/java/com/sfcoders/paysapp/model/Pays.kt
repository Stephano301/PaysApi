package com.sfcoders.paysapp.model

data class Pays(
    val id: Int = 0,
    val nom: String = "",
    val capitale: String = "",
    val population: Long = 0,
    val superficie_km2: Double = 0.0,
    val continent: String = ""
)