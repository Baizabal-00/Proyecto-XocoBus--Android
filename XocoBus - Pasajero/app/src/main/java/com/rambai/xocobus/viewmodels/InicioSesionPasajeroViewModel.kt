package com.rambai.xocobus.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rambai.xocobus.controllers.RetrofitClient
import com.rambai.xocobus.entities.LogInPasajeroRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class InicioSesionPasajeroViewModel: ViewModel() {
    private val _mensaje = MutableStateFlow("")
    val mensaje: StateFlow<String> = _mensaje
    fun IniciarSesionPasajero(correo: String, contrasena: String, onLoginExitoso: (Int, String, String) -> Unit){

        val peticionLogin = LogInPasajeroRequest(correo, contrasena)

        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiServicePasajero.iniciarSesionPasajero(peticionLogin)

                if (response.isSuccessful && response.body() != null) {
                    val pasajeroRecuperado = response.body()!!
                    _mensaje.value = "¡Inicio de sesión exitoso!"
                    onLoginExitoso(pasajeroRecuperado.idPasajero, pasajeroRecuperado.nombrePasajero, pasajeroRecuperado.correoPasajero)
                } else {
                    _mensaje.value = "El correo o la contraseña no coinciden"
                }
            } catch (e: Exception){
                _mensaje.value = "Error de conexión con el servidor"
            }
        }
    }
}