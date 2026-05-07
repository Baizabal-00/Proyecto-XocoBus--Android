package com.rambai.xocobus.viewmodels

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rambai.xocobus.controllers.RetrofitClient
import com.rambai.xocobus.entities.PosicionConductorRequest
import com.rambai.xocobus.entities.PosicionPasajeroRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class EnviarPosicionViewModel: ViewModel() {

    private val _mensaje = MutableStateFlow("")
    val mensaje: StateFlow<String> = _mensaje

    fun EnviarMiPosicion(idPasajero: Int, direccion: String, latitud: Double, longitud: Double){

        val nuevaPosicion = PosicionConductorRequest(idConductor = idPasajero, direccion = direccion, latitud = latitud, longitud = longitud)

        viewModelScope.launch {
            Log.i("latitud?", "${nuevaPosicion.longitud}")
            try {
                val response = RetrofitClient.apiServicePosicionesConductor.registrarPosicionConductor(nuevaPosicion)

                if (response.isSuccessful) {
                    _mensaje.value = "Se envio su posicion"
                } else {
                    _mensaje.value = "Hubo un problema y nos se pudo enviar su posicion"
                }
            } catch (e: Exception){
                _mensaje.value = "Error de conexión con el servidor"
            }
        }
    }

    private val _coordenadas = MutableStateFlow<List<PosicionPasajeroRequest>>(emptyList())
    val coordenadas: StateFlow<List<PosicionPasajeroRequest>> = _coordenadas.asStateFlow()

    private val _cargando = MutableStateFlow(false)
    val cargando: StateFlow<Boolean> = _cargando.asStateFlow()

    fun cargarCoordenadas() {
        viewModelScope.launch {
            _cargando.value = true

            try {
                val respuesta = RetrofitClient.apiServicePosicionesPasajero.obtenerPoscionesPasajero()

                _coordenadas.value = respuesta

            } catch (e: Exception) {
                println("ERROR_API: ${e.message}")
            } finally {
                _cargando.value = false
            }
        }
    }
}