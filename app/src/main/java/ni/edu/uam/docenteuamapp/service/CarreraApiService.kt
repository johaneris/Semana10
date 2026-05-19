package ni.edu.uam.docenteuamapp.service

import ni.edu.uam.docenteuamapp.model.Carrera
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface CarreraApiService {

    @GET("api/carreras")
    suspend fun obtenerCarreras(): List<Carrera>

    @POST("api/carreras")
    suspend fun crearCarrera(@Body carrera: Carrera): Carrera
}