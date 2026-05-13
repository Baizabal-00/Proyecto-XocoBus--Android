package com.rambai.xocobus.views

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rambai.xocobus.VerdeProfundo

@Composable
fun PantallaConfiguracion(
    idPasajero: Int = 1,
    nombrePasajero: String ="kevin",
    correoPasajero: String ="baizabal",
    navigateToMapa: (Int, String, String, String) -> Unit
    ){

    val opciones = listOf("Tapachula - Ciudad Hidalgo")

    Scaffold() {paddingValues ->
        Column(Modifier.padding(paddingValues),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally) {
            Row(
                Modifier.fillMaxWidth()
                    .height(150.dp)
                    .background(Color(VerdeProfundo.value)),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
            ) {
                Text("Configuracion",
                    fontSize = 50.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Spacer(Modifier.padding(vertical = 8.dp))
            CamposDeUsuario(nombrePasajero)
            Spacer(Modifier.padding(vertical = 8.dp))
            var selected = DropDown()
            Spacer(Modifier.padding(vertical = 8.dp))

            Button(onClick = {
                navigateToMapa(idPasajero, nombrePasajero, correoPasajero, selected)
                Log.i("hola",selected)
            },
                colors = ButtonDefaults.buttonColors(Color(VerdeProfundo.value))) {
                Text("Guardar")
            }

        }

    }

}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun DropDown(): String {
    val list = listOf("Tapachula - Ciudad Hidalgo", "Tapachula - Huixtla", "Tapachula - Puerto Madero")
    var selected by remember { mutableStateOf("Seleccion la ruta") }
    var isExpanded by remember { mutableStateOf(false) }

        ExposedDropdownMenuBox(
            expanded = isExpanded,
            onExpandedChange = { isExpanded = !isExpanded }
        ) {
            TextField(
                value = selected,
                onValueChange = {},
                readOnly = true,
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = isExpanded) },
                colors = ExposedDropdownMenuDefaults.textFieldColors(),
                modifier = Modifier.menuAnchor()
            )

            ExposedDropdownMenu(
                expanded = isExpanded,
                onDismissRequest = { isExpanded = false }
            ) {
                list.forEach { item ->
                    DropdownMenuItem(
                        text = { Text(text = item) },
                        onClick = {
                            selected = item
                            isExpanded = false
                        }
                    )
                }
            }
        }
    return selected
    }

@Preview(showBackground = true)
@Composable
fun CamposDeUsuario(value: String = "Hola"){
    Text(
        "Hola " + value,
        fontSize = 18.sp
    )
}