package com.rambai.xocobus.entities

data class LogInConductorRequest (
    val correoConductor: String,
    val contrasenaConductor: String
)

data class conductorResponse(
    val idConductor: Int,
    val nombreConductor: String,
    val correoConductor: String,
)