package com.rambai.xocobus.entities

data class PosicionPasajeroRequest (
    val idPasajero: Int,
    val direccion: String,
    val latitud: Double,
    val longitud: Double
)