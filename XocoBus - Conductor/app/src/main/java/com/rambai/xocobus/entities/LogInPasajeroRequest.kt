package com.rambai.xocobus.entities

data class LogInPasajeroRequest (
    val correoPasajero: String,
    val contrasemaPasajero: String
)

data class pasajeroResponse(
    val idPasajero: Int,
    val nombrePasajero: String,
    val correoPasajero: String,
)