import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rambai.xocobus.controllers.RetrofitClient
import com.rambai.xocobus.entities.ConductorRequest
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class RegistroViewModel : ViewModel() {

    // Esto nos servirá para mostrarle mensajes al usuario en la pantalla
    private val _mensaje = MutableStateFlow("")
    val mensaje: StateFlow<String> = _mensaje

    // Esta función recibe los textos que el usuario escribió en la pantalla
    fun registrarNuevoConductor(nombre: String, apellidos: String, correo: String, contrasena: String) {

        // Creamos el paquetito de datos
        val nuevoConductor = ConductorRequest(nombre, apellidos, correo, contrasena)

        // Iniciamos la corrutina
        viewModelScope.launch {
            try {
                // Cambiamos al hilo de fondo (IO) para ir a la red
                val response = withContext(Dispatchers.IO) {
                    RetrofitClient.apiServiceConductor.registrarConductor(nuevoConductor)
                }

                // Si Spring Boot responde con HttpStatus.CREATED (201)
                if (response.isSuccessful) {
                    _mensaje.value = "¡Conductor registrado con éxito en la base de datos!"
                } else {
                    _mensaje.value = "Error al registrar: Código ${response.code()}"
                }

            } catch (e: Exception) {
                // Si el celular no alcanza a la computadora (por ejemplo, el Firewall bloquea el puerto)
                _mensaje.value = "Error de conexión: Verifica tu IP o el Firewall. (${e.message})"
            }
        }
    }
}