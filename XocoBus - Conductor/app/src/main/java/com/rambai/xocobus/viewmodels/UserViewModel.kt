package com.rambai.xocobus.viewmodels

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.rambai.xocobus.entities.User
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

class UserViewModel : ViewModel() {
    var userState by mutableStateOf(User(id = "", nombre = "", correo = "", ruta = ""))
        private set

    fun updateUser(newId: String, newNom: String, newCor: String, newRuta: String) {
        userState = User(newId, newNom, newCor, newRuta)
    }
}