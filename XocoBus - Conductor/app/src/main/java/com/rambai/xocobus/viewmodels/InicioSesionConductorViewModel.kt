package com.rambai.xocobus.viewmodels

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rambai.xocobus.controllers.RetrofitClient
import com.rambai.xocobus.entities.LogInConductorRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class InicioSesionConductorViewModel: ViewModel() {
    private val _mensaje = MutableStateFlow("")
    val mensaje: StateFlow<String> = _mensaje
    fun IniciarSesionConductor(correo: String, contrasena: String, onLoginExitoso: (Int, String, String) -> Unit){

        val peticionLogin = LogInConductorRequest(correo, contrasena)

        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiServiceConductor.iniciarSesionConductor(peticionLogin)

                if (response.isSuccessful && response.body() != null) {
                    val conductorRecuperado = response.body()!!
                    _mensaje.value = "¡Inicio de sesión exitoso!"
                    onLoginExitoso(conductorRecuperado.idConductor, conductorRecuperado.nombreConductor, conductorRecuperado.correoConductor)
                } else {
                    _mensaje.value = "El correo o la contraseña no coinciden"
                }
            } catch (e: Exception){
                _mensaje.value = "Error de conexión con el servidor"
            }
        }
    }
}