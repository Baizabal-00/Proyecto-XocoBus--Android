package com.rambai.xocobus.services

import com.rambai.xocobus.entities.LogInPasajeroRequest
import com.rambai.xocobus.entities.PasajeroRequest
import com.rambai.xocobus.entities.pasajeroResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface PasajeroApiService {

    @POST("Pasajero")
    suspend fun registrarPasajero(@Body pasajero: PasajeroRequest): Response<PasajeroRequest>

    @POST("Pasajero/LogIn")
    suspend fun iniciarSesionPasajero(@Body pasajero: LogInPasajeroRequest): Response<pasajeroResponse>
}