package com.rambai.xocobus.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.rambai.xocobus.viewmodels.UserViewModel
import com.rambai.xocobus.views.MapaKezaExpress
import com.rambai.xocobus.views.PantallaConfiguracion
import com.rambai.xocobus.views.PantallaIncioSesion
//import com.rambai.xocobus.views.RegistroPasajero


@Composable
fun NavigationWrapper(){
    val backStack = rememberNavBackStack(Routes.InicioSesion)
    val userVM: UserViewModel = viewModel()

    NavDisplay(
        backStack = backStack,
        onBack = {backStack.removeLastOrNull()},
        entryProvider = entryProvider {
            entry<Routes.InicioSesion> {
                PantallaIncioSesion(Modifier.fillMaxSize(),{
                    backStack.add(Routes.RegistroPasajero)
                },
                    {id, nombre, correo ->
                        userVM.updateUser(id.toString(), nombre, correo, "No seleccionada")
                        backStack.add(Routes.MapaKeza)
                    })
            }

            /*entry<Routes.RegistroPasajero> {
                RegistroPasajero(Modifier.fillMaxSize()){
                    backStack.removeLastOrNull()
                }
            }*/

            entry<Routes.MapaKeza> {
                val user = userVM.userState
                MapaKezaExpress(
                    ruta = "No seleccionada",
                    user.id.toInt(),
                    user.nombre,
                    user.correo,
                    navigateToSettings = {
                        backStack.add(Routes.Configuracion)
                    }
                )
            }

            entry<Routes.Configuracion> {
                val user = userVM.userState
                PantallaConfiguracion(
                    user.id.toInt(),
                    user.nombre,
                    user.correo,
                    navigateToMapa = {idP, nomPa, corPa, ruta ->
                        userVM.updateUser(idP.toString(), nomPa, corPa, ruta)
                        backStack.removeLastOrNull()
                    }
                )
            }
        }
    )

}