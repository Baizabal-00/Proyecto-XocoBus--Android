package com.rambai.xocobus.entities

data class PosicionConductorRequest (
    val idConductor: Int,
    val direccion: String,
    val latitud: Double,
    val longitud: Double
)