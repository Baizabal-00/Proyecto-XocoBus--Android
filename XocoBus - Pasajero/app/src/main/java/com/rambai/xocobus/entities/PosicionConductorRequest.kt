package com.rambai.xocobus.entities

data class PosicionConductorDTO (
    val idPosicionConductor: Int? = null,
    val idConductor: Int,
    val direccion: String,
    val latitud: Double,
    val longitud: Double
)