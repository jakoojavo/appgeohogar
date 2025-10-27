package com.example.geohogarapi.data

import com.example.geohogarapi.data.model.*
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface RetrofitService {

    // Propiedades
    @GET("api/propiedades/{id}")
    suspend fun getPropiedadById(@Path("id") id: Int): Response<Propiedadrespuesta>

    @GET("api/propiedades/filtrar")
    suspend fun filtrarPropiedades(
        @Query("precio_desde") precioDesde: Double?,
        @Query("precio_hasta") precioHasta: Double?,
        @Query("ID_zona") zonaId: Int?,
        @Query("ID_tipoinmueble") tipoInmuebleId: Int?,
        @Query("ID_ambiente") ambienteId: Int?,
        @Query("ID_estadopropiedad") estadoPropiedadId: Int?,
        @Query("garage") garage: Boolean?,
        @Query("balcon") balcon: Boolean?,
        @Query("patio") patio: Boolean?,
        @Query("acepta_mascota") aceptaMascota: Boolean?
    ): Response<Listadepropiedades>

    // Zonas
    @GET("api/zona")
    suspend fun getZonas(): Response<ListaDeZonas>

    @GET("api/zona/{id}")
    suspend fun getZonaById(@Path("id") id: Int): Response<ZonaRespuesta>

    // Ambientes
    @GET("api/ambientes")
    suspend fun getAmbientes(): Response<ListaDeAmbientes>

    @GET("api/ambientes/{id}")
    suspend fun getAmbienteById(@Path("id") id: Int): Response<AmbientesRespuesta>

    // Tipos de Inmueble
    @GET("api/tipoinmueble")
    suspend fun getTiposInmueble(): Response<ListaDeTipoInmueble>

    @GET("api/tipoinmueble/{id}")
    suspend fun getTipoInmuebleById(@Path("id") id: Int): Response<TipoInmuebleRespuesta>

    // Estados de Propiedad
    @GET("api/estadopropiedad")
    suspend fun getEstadosPropiedad(): Response<ListaDeEstadoPropiedad>

    @GET("api/estadopropiedad/{id}")
    suspend fun getEstadoPropiedadById(@Path("id") id: Int): Response<EstadoPropiedadRespuesta>

    // Mascotas
    @GET("api/mascota")
    suspend fun getMascotas(): Response<ListaDeMascotas>

    @GET("api/mascota/{id}")
    suspend fun getMascotaById(@Path("id") id: Int): Response<MascotaRespuesta>
}