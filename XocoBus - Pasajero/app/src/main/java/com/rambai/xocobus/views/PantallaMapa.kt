package com.rambai.xocobus.views

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.maps.android.compose.GoogleMap
import com.rambai.xocobus.viewmodels.EnviarPosicionViewModel
import LocationHandler
import android.Manifest
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.geometry.Offset
import androidx.core.content.ContextCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.CameraPositionState
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.Polyline
import com.rambai.xocobus.cordinates.tapachulaMetapa
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalAccessibilityManager
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.google.maps.android.PolyUtil
import com.rambai.xocobus.R
import com.rambai.xocobus.cordinates.tapachulaPuertoMadero
import com.rambai.xocobus.entities.PosicionConductorDTO
import com.rambai.xocobus.viewmodels.UserViewModel

@Composable
fun MapaKezaExpress(ruta: String = "No seleccionada",
                    idPasajero: Int = 1,
                    nombrePasajero: String = "Dummy",
                    correoPasajero: String = "Dummy",
                    viewModel: EnviarPosicionViewModel = androidx.lifecycle.viewmodel.compose.viewModel(),
                    navigateToSettings: ()-> Unit) {



    val context = LocalContext.current
    val locationHandler = remember { LocationHandler(context) }
    val listaCoordenadas by viewModel.coordenadas.collectAsStateWithLifecycle()
    val userVM: UserViewModel = viewModel()
    val user = userVM.userState
    val accesibilityManager = LocalAccessibilityManager.current

    LaunchedEffect(Unit) {
        viewModel.cargarCoordenadas()
    }


    val permissionLauncher = rememberLauncherForActivityResult (
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val fineGranted = permissions[Manifest.permission.ACCESS_FINE_LOCATION] ?: false
        val coarseGranted = permissions[Manifest.permission.ACCESS_COARSE_LOCATION] ?: false

        if (fineGranted || coarseGranted) {
            locationHandler.obtenerUbicacionActual { coordenadas ->
                viewModel.EnviarMiPosicion(
                    idPasajero = 1,
                    direccion = ruta,
                    latitud = coordenadas.latitud,
                    longitud = coordenadas.longitud
                )
                Toast.makeText(context, "Posición enviada", Toast.LENGTH_SHORT).show()
            }
        } else {
            Toast.makeText(context, "Se necesitan permisos de ubicación", Toast.LENGTH_SHORT).show()
        }
    }

    Scaffold() {paddingValues ->
        Box(Modifier
            .padding(paddingValues)
            .fillMaxSize()) {
            GoogleMap(modifier = Modifier.fillMaxSize(),
                cameraPositionState = CameraPositionState(
                    position = CameraPosition(LatLng(14.9055, -92.2634), 10f, 1f, 1f)
                )
            ) {

                MarkersGenerator(listaCoordenadas = listaCoordenadas)

                if(user.ruta == "No seleccionada"){

                }else if (user.ruta == "Tapachula - Ciudad Hidalgo"){
                    Polyline(
                        points = tapachulaMetapa,
                        color = Color.Green,
                        width = 12f
                    )
                }else if(user.ruta == "Tapachula - Huixtla"){

                }else if(user.ruta == "Tapachula - Puerto Madero"){
                    Polyline(
                        points = tapachulaPuertoMadero,
                        color = Color.Green,
                        width = 12f
                    )
                }

            }
            Column(Modifier
                .fillMaxSize()
                .padding(vertical = 32.dp),
                Arrangement.SpaceBetween,
                Alignment.CenterHorizontally) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        Modifier.size(50.dp)
                            .clickable{
                                navigateToSettings()
                            },
                        color = Color.White,
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_settings),
                            contentDescription = "Configuraciones",
                            modifier = Modifier.size(32.dp)
                        )
                    }
                    Spacer(Modifier.padding(6.dp))
                    Surface(Modifier
                        .width(280.dp)
                        .height(100.dp),
                    shape = RoundedCornerShape(16.dp),
                    color = Color.White
                ) {
                    Row(Modifier, verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center) {
                        Icon(painterResource(R.drawable.cara_neutral_ic),
                            contentDescription = "Hola",
                            tint = Color.Unspecified,
                            modifier = Modifier.size(60.dp))

                        Row (Modifier
                            .height(95.dp)
                            .width(200.dp),
                            Arrangement.Center,
                            Alignment.CenterVertically) {
                            Column() {
                                Surface(Modifier
                                    .height(80.dp)
                                    .width(190.dp),
                                    color = Color.White) {
                                    Text("Hola ${user.correo}, bienvenido :)", Modifier.padding(top = 30.dp))}
                                Text("Ruta: ${user.ruta}", fontSize = 10.sp)
                            } }
                    }

                }}

                Button(
                    onClick = {
                        val hasFine = ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED
                        val hasCoarse = ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED

                        if(user.ruta != "No seleccionada"){
                            if (hasFine || hasCoarse) {
                                locationHandler.obtenerUbicacionActual { coordenadas ->
                                    val miUbicacion = LatLng(coordenadas.latitud, coordenadas.longitud)

                                    var puedeEnviar = true
                                    if (user.ruta == "Tapachula - Ciudad Hidalgo") {
                                        puedeEnviar = PolyUtil.isLocationOnPath(miUbicacion, tapachulaMetapa, true, 50.0)
                                    }

                                    if (puedeEnviar) {
                                        viewModel.EnviarMiPosicion(
                                            idPasajero = user.id.toInt(),
                                            direccion = user.ruta,
                                            latitud = coordenadas.latitud,
                                            longitud = coordenadas.longitud
                                        )
                                        viewModel.cargarCoordenadas()
                                        Toast.makeText(context, "Posición enviada y actualizando mapa...", Toast.LENGTH_SHORT).show()
                                    } else {
                                        Toast.makeText(context, "Estás muy lejos de la ruta seleccionada para compartir posición", Toast.LENGTH_LONG).show()
                                    }
                                }
                            } else {
                                permissionLauncher.launch(
                                    arrayOf(
                                        Manifest.permission.ACCESS_FINE_LOCATION,
                                        Manifest.permission.ACCESS_COARSE_LOCATION
                                    )
                                )
                            }
                        } else {
                            Toast.makeText(context, "Seleccione una ruta en las configuraciones", Toast.LENGTH_SHORT).show()
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White,
                        contentColor = Color.Black
                    )
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_share_position),
                        contentDescription = if(user.ruta != "Ruta no seleccinada") "Por favor seleccion una rutan en configuracion"
                        else "Boton para comparti tu posicion"

                    )

                } }
        }
    }
}

@Composable
fun MarkersGenerator(listaCoordenadas: List<PosicionConductorDTO>) {

    val context = LocalContext.current
    val ancho = 50
    val alto = 50

    val iconoAjustado = remember(context) {
        val bitmapOriginal = BitmapFactory.decodeResource(context.resources, R.drawable.marcador_pasajero)
        val bitmapRedimensionado = Bitmap.createScaledBitmap(bitmapOriginal, ancho, alto, false)
        BitmapDescriptorFactory.fromBitmap(bitmapRedimensionado)
    }

    listaCoordenadas.forEach { conductor ->
        Marker(
            state = MarkerState(
                position = LatLng(conductor.latitud, conductor.longitud)
            ),
            icon = iconoAjustado,
            anchor = Offset(0.5f, 0.5f),
            title = "Conductor ${conductor.idConductor}"
        )
    }

}