package com.rambai.xocobus.services

import com.rambai.xocobus.entities.ConductorRequest
import com.rambai.xocobus.entities.LogInConductorRequest
import com.rambai.xocobus.entities.conductorResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST
import javax.security.auth.login.LoginException

interface ConductorApiService {
    @POST("Conductor")
    suspend fun registrarConductor(@Body conductor: ConductorRequest): Response<ConductorRequest>

    @POST("Conductor/LogIn")
    suspend fun iniciarSesionConductor(@Body conductor: LogInConductorRequest): Response<conductorResponse>
}

