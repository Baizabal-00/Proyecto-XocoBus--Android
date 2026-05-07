package com.rambai.xocobus.services


import com.rambai.xocobus.controllers.RetrofitClient
import com.rambai.xocobus.entities.PosicionConductorDTO

suspend fun cordenadas(): List<PosicionConductorDTO> {

    return try {
        val cordenadasConductor = RetrofitClient.apiServicePosicionesConductor.obtenerPoscionesConductor()
        cordenadasConductor
    }catch (e: Exception){
        emptyList()
    }
}