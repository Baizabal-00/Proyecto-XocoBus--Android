package com.rambai.xocobus.services

import com.rambai.xocobus.entities.PosicionConductorRequest
import com.rambai.xocobus.entities.PosicionPasajeroRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface PosicionPasajeroApiService {

    @POST("/PosicionPasajero")
    suspend fun registrarPosicionPasajero(@Body posicion: PosicionPasajeroRequest): Response<PosicionPasajeroRequest>

    @GET("/PosicionPasajero")
    suspend fun obtenerPoscionesPasajero(): List<PosicionPasajeroRequest>
}