import android.annotation.SuppressLint
import android.content.Context
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.rambai.xocobus.entities.CordenadasPasajero

class LocationHandler(private val context: Context) {

    private val fusedLocationClient: FusedLocationProviderClient =
        LocationServices.getFusedLocationProviderClient(context)
    @SuppressLint("MissingPermission")
    fun obtenerUbicacionActual(onResult: (CordenadasPasajero) -> Unit) {
        fusedLocationClient.lastLocation.addOnSuccessListener { location ->
            if (location != null) {
                onResult(CordenadasPasajero(location.latitude, location.longitude))
            } else {
                onResult(CordenadasPasajero(0.0, 0.0))
            }
        }.addOnFailureListener {
            onResult(CordenadasPasajero(0.0, 0.0))
        }
    }
}