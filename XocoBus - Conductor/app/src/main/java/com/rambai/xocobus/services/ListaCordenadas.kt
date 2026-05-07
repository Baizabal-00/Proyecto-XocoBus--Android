package com.rambai.xocobus.services


import com.rambai.xocobus.controllers.RetrofitClient
import com.rambai.xocobus.entities.PosicionConductorRequest

suspend fun cordenadasConductor(): List<PosicionConductorRequest> {

    return try {
        val cordenadasConductor = RetrofitClient.apiServicePosicionesConductor.obtenerPoscionesConductor()
        cordenadasConductor
    }catch (e: Exception){
        emptyList()
    }
}