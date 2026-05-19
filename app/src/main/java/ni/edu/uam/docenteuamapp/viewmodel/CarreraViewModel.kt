package ni.edu.uam.docenteuamapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import ni.edu.uam.docenteuamapp.model.Carrera
import ni.edu.uam.docenteuamapp.service.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CarreraViewModel : ViewModel() {

    private val _carreras = MutableStateFlow<List<Carrera>>(emptyList())
    val carreras: StateFlow<List<Carrera>> = _carreras

    private val _mensaje = MutableStateFlow("")
    val mensaje: StateFlow<String> = _mensaje

    fun obtenerCarreras() {
        viewModelScope.launch {
            try {
                _carreras.value = RetrofitClient.carreraApiService.obtenerCarreras()
                _mensaje.value = ""
            } catch (e: Exception) {
                _mensaje.value = "Error al obtener carreras: ${e.message}"
            }
        }
    }

    fun crearCarrera(nombre: String, descripcion: String) {
        viewModelScope.launch {
            try {
                val nuevaCarrera = Carrera(
                    nombre = nombre,
                    descripcion = descripcion
                )

                RetrofitClient.carreraApiService.crearCarrera(nuevaCarrera)
                obtenerCarreras()

                _mensaje.value = "Carrera registrada correctamente"
            } catch (e: Exception) {
                _mensaje.value = "Error al crear carrera: ${e.message}"
            }
        }
    }
}