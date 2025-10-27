package com.example.geohogarapi.data.model

import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize
import android.os.Parcelable

@Parcelize
data class ListaDeEstadoPropiedad(
    @SerializedName("data") val data: List<EstadoPropiedad>
): Parcelable

@Parcelize
data class EstadoPropiedadRespuesta(
    @SerializedName("data") val data: EstadoPropiedad
): Parcelable

@Parcelize
data class EstadoPropiedad(
    @SerializedName("ID_estadopropiedad") val id: Int?,
    @SerializedName("estado_propiedad") val estado_propiedad: String,
    @SerializedName("estado") val estado: Boolean?
): Parcelable
