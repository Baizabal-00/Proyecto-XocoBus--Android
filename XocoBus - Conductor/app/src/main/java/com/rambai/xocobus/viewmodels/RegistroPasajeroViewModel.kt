/*
package com.rambai.xocobus.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rambai.xocobus.controllers.RetrofitClient
import com.rambai.xocobus.entities.PasajeroRequest
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class RegistroPasajeroViewModel: ViewModel() {

    private val _mensaje = MutableStateFlow("")
    val mensaje: StateFlow<String> = _mensaje

    fun registrarNuevoPasajero(nombre: String, apellidos: String, correo: String, contrasena: String){

        val nuevoPasajero = PasajeroRequest(nombre,apellidos,correo, contrasena)

        viewModelScope.launch {
            try {
                val response = withContext(Dispatchers.IO){
                    RetrofitClient.apiServicePasajero.registrarPasajero(nuevoPasajero)
                }

                if (response.isSuccessful) {
                    _mensaje.value = "¡Conductor registrado con éxito en la base de datos!"
                } else {
                    _mensaje.value = "Error al registrar: Código ${response.code()}"
                }
            }catch (e: Exception){

            }
        }

    }
}*/
