package com.rambai.xocobus.views

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rambai.xocobus.VerdeProfundo
import com.rambai.xocobus.VerdeTeal
import com.rambai.xocobus.viewmodels.InicioSesionPasajeroViewModel

@Composable
fun PantallaIncioSesion(modifier: Modifier, navigateToRegistro: ()-> Unit, navigateToMapa: (Int, String, String)-> Unit, viewModel: InicioSesionPasajeroViewModel = androidx.lifecycle.viewmodel.compose.viewModel()){


    val context = LocalContext.current
    var correo by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }
    val mensaje by viewModel.mensaje.collectAsState()

    Scaffold() {paddingValues ->
        Column(modifier = Modifier.fillMaxSize().padding(paddingValues),
            horizontalAlignment = Alignment.CenterHorizontally){
            Row(
                Modifier.fillMaxWidth()
                    .height(150.dp)
                    .background(Color(VerdeProfundo.value)),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text("XocoBus",
                    fontSize = 50.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
            Column(Modifier.fillMaxSize(),
                Arrangement.Center,
                Alignment.CenterHorizontally) {
                CustomTextField(value = correo, {correo = it}, "Correo")
                Spacer(Modifier.padding(8.dp))
                CustomPasswordTextField(value = contrasena, {contrasena = it}, "Contraseña")
                Spacer(Modifier.padding(8.dp))

                LaunchedEffect(mensaje) {
                    if(mensaje == "El correo o la contraseña no coinciden"){
                        Toast.makeText(context, mensaje, Toast.LENGTH_SHORT).show()
                    }
                }
                Button(
                    onClick = {
                        Log.i("D", "hoa?")
                        if(correo.isNotBlank() && contrasena.isNotBlank()) {
                            viewModel.IniciarSesionPasajero(
                                correo = correo,
                                contrasena = contrasena,
                                onLoginExitoso = { id, nombre, correo ->
                                    navigateToMapa(id, correo, nombre)

                                }
                            )
                        }else{
                            Toast.makeText(context, "Campos necesarios", Toast.LENGTH_SHORT).show()
                        }

                    },
                    colors = ButtonDefaults.buttonColors(Color(VerdeTeal.value))
                ) {
                    Text("Iniciar sesion")
                }
                Spacer(Modifier.padding(8.dp))
                Text("Registrate",
                    color = Color.Black,
                    textDecoration = TextDecoration.Underline,
                    modifier = Modifier.clickable{
                        navigateToRegistro()
                    }
                    )



            }
        }
    }

}
