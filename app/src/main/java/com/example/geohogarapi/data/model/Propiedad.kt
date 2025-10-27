package com.example.geohogarapi.data.model


import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize
import android.os.Parcelable


@Parcelize
data class Listadepropiedades(
    @SerializedName("data") val data: List<Propiedad>
): Parcelable

@Parcelize
data class Propiedadrespuesta(
    @SerializedName("data") val data: Propiedad
): Parcelable


@Parcelize
data class Propiedad(
    @SerializedName("ID_propiedades") val id: Int,
    @SerializedName("direccion") val direccion: String,
    @SerializedName("precio") val precio: String,
    @SerializedName("descripcion") val descripcion: String,
    @SerializedName("latitud") val latitud: String,
    @SerializedName("longitud") val longitud: String,
    @SerializedName("estado")val estado: Boolean,
    @SerializedName("garage") val garage: Boolean,
    @SerializedName("balcon")val balcon: Boolean,
    @SerializedName("patio") val patio: Boolean,
    @SerializedName("acepta_mascota")val acepta_mascota: Boolean,
    @SerializedName("Mascota") val mascota: Mascota?,
    @SerializedName("imagenes") val imagenes: List<Imagen>?,
    @SerializedName("agenteinmobiliario") val agenteinmobiliario: AgenteInmobiliario,
    @SerializedName("zona") val zona: Zona,
    @SerializedName("tipoinmueble")val tipoinmueble: TipoInmueble,
    @SerializedName("estadopropiedad") val estadopropiedad: EstadoPropiedad,
    @SerializedName("ambientes")val ambientes: Ambientes,
    @SerializedName("createdAt") val createdAt: String,
    @SerializedName("updatedAt") val updatedAt: String
    ): Parcelable

@Parcelize
data class Imagen(
    @SerializedName("ID_imagen") val idImagen: Int,
    @SerializedName("URL") val url: String,
    @SerializedName("estado") val estado: Boolean
): Parcelable

@Parcelize
data class AgenteInmobiliario(
    @SerializedName("nombre") val nombre: String,
    @SerializedName("matricula") val matricula: String
): Parcelable
