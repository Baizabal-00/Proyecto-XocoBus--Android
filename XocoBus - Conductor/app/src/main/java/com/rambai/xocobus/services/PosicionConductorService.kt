package com.rambai.xocobus.services

import com.rambai.xocobus.entities.PosicionConductorRequest
import com.rambai.xocobus.entities.PosicionPasajeroRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface PosicionConductorService {

    @POST("/PosicionConductor")
    suspend fun registrarPosicionConductor(@Body posicion: PosicionConductorRequest): Response<PosicionConductorRequest>

    @GET("/PosicionConductor")
    suspend fun obtenerPoscionesConductor(): List<PosicionConductorRequest>
}