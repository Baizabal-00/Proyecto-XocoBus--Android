package com.rambai.xocobus.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed class Routes: NavKey {

    @Serializable
    data object InicioSesion: Routes()

    @Serializable
    data object RegistroPasajero: Routes()

    @Serializable
    data object MapaKeza: Routes()

    @Serializable
    data object Configuracion: Routes()



}