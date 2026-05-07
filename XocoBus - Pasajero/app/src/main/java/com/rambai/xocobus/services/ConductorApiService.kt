package com.rambai.xocobus.services

import com.rambai.xocobus.entities.ConductorRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ConductorApiService {
    @POST("Conductor")
    suspend fun registrarConductor(@Body conductor: ConductorRequest): Response<ConductorRequest>
}
