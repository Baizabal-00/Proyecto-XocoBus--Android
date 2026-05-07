package com.rambai.xocobus.controllers

import com.rambai.xocobus.services.ConductorApiService
import com.rambai.xocobus.services.PosicionConductorService
import com.rambai.xocobus.services.PosicionPasajeroApiService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    private const val BASE_URL = "http://10.34.223.36:8080/"

    val apiServiceConductor: ConductorApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ConductorApiService::class.java)
    }

    val apiServicePosicionesPasajero: PosicionPasajeroApiService by lazy{
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(PosicionPasajeroApiService::class.java)
    }

    val apiServicePosicionesConductor: PosicionConductorService by lazy{
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(PosicionConductorService::class.java)
    }

}