package com.rambai.xocobus.views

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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rambai.xocobus.R
import com.rambai.xocobus.VerdeClaro
import com.rambai.xocobus.VerdeMedio
import com.rambai.xocobus.VerdeProfundo
import com.rambai.xocobus.VerdeTeal
import com.rambai.xocobus.viewmodels.RegistroPasajeroViewModel




@Composable
fun RegistroPasajero(modifier: Modifier, viewModel: RegistroPasajeroViewModel = androidx.lifecycle.viewmodel.compose.viewModel(), backNavigation: ()->Unit){

    val context = LocalContext.current
    var nombre by remember { mutableStateOf("") }
    var apellidos by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }

    Column(modifier.background(Color.White), ) {
        Row(Modifier.fillMaxWidth().height(100.dp).background(Color(VerdeProfundo.value)), verticalAlignment = Alignment.CenterVertically){
            Column(
                Modifier.clickable{
                    backNavigation()
                }) {
                Icon(
                    painterResource(R.drawable.ic_flecha_regreso), contentDescription = "Regresar",
                    Modifier.size(45.dp),
                    tint = Color.White
                )
            }
            Text("Sing Up", Modifier.weight(2f).padding(16.dp),
                color = Color.White,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Justify,
                fontSize = 32.sp
            )
        }
        // 1. Crea el estado del scroll
        val scrollState = rememberScrollState()

        Column(

            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = modifier
                .fillMaxWidth()
                .verticalScroll(scrollState),
        ) {
            CustomTextField(value = nombre, { nombre = it }, label = "Nombre")
            Spacer(Modifier.padding(6.dp))
            CustomTextField(value = apellidos, { apellidos = it }, label = "Apellidos")
            Spacer(Modifier.padding(6.dp))
            CustomTextField(value = correo,  { correo = it }, label = "Correo")
            Spacer(Modifier.padding(6.dp))
            CustomPasswordTextField(value = contrasena, { contrasena = it }, label = "Contraseña")
            Spacer(Modifier.padding(6.dp))

            Button(
                onClick = {
                    if(nombre.isNotBlank() && apellidos.isNotBlank() && correo.isNotBlank() && contrasena.isNotBlank()) {
                        viewModel.registrarNuevoPasajero(nombre, apellidos, correo, contrasena)
                        nombre = ""
                        apellidos = ""
                        correo = ""
                        contrasena = ""
                        Toast.makeText(context, "Usuario registrado.", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(context, "Todos los campos son requeridos.", Toast.LENGTH_SHORT).show()
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(VerdeTeal.value))
            ) {
                Text("Registrame")
            }
        }
    }
}

@Composable
fun CustomTextField(value: String, onValueChange: (String) -> Unit = {}, label: String){
    TextField(
        value = value,
        onValueChange = {onValueChange(it)},
        label = {Text(label)},
        maxLines = 1,
        shape = RoundedCornerShape(24.dp),
        singleLine = true,
        colors = TextFieldDefaults.colors(
            unfocusedContainerColor = Color(VerdeClaro.value),
            focusedContainerColor = Color(VerdeMedio.value),
            unfocusedIndicatorColor = Color.Transparent,
            focusedIndicatorColor = Color.Transparent,
            focusedTextColor = Color.Black,
            focusedLabelColor = Color.Black,
            focusedLeadingIconColor = Color.Black
        )
    )
}

@Composable
fun CustomPasswordTextField(value: String, onNombreChange: (String) -> Unit = {}, label: String){

    var passworHiden: Boolean by remember { mutableStateOf(true) }
    TextField(
        value = value,
        onValueChange = {onNombreChange(it)},
        label = {Text(label)},
        maxLines = 1,
        singleLine = true,
        visualTransformation = if(passworHiden) PasswordVisualTransformation() else VisualTransformation.None,
        shape = RoundedCornerShape(24.dp),
        colors = TextFieldDefaults.colors(
            unfocusedContainerColor = Color(VerdeClaro.value),
            focusedContainerColor = Color(VerdeMedio.value),
            unfocusedIndicatorColor = Color.Transparent,
            focusedIndicatorColor = Color.Transparent,
            focusedTextColor = Color.Black,
            focusedLabelColor = Color.Black,
            focusedLeadingIconColor = Color.Black
        ),
        trailingIcon = {
            Row(Modifier.clickable{passworHiden = !passworHiden}) {
                Icon(
                    painterResource(if(passworHiden)R.drawable.ic_visible else R.drawable.ic_invisible),
                    contentDescription = "Ocultar / Mostrar Contraseña"
                )
            }

        }
    )

}

@Preview(showBackground = true)
@Composable
fun RegistroPasajeroPreview(){
    RegistroPasajero(Modifier.fillMaxSize(), backNavigation = {})
}