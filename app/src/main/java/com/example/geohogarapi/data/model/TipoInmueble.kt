package com.example.geohogarapi.data.model

import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize
import android.os.Parcelable

@Parcelize
data class ListaDeTipoInmueble(
    @SerializedName("data") val data: List<TipoInmueble>
): Parcelable

@Parcelize
data class TipoInmuebleRespuesta(
    @SerializedName("data") val data: TipoInmueble
): Parcelable

@Parcelize
data class TipoInmueble(
    @SerializedName("ID_tipoinmueble") val id: Int?,
    @SerializedName("inmueble") val inmueble: String,
    @SerializedName("estado") val estado: Boolean?
): Parcelable
