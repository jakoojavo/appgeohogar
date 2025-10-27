package com.example.geohogarapi.data.model

import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize
import android.os.Parcelable

@Parcelize
data class ListaDeZonas(
    @SerializedName("data") val data: List<Zona>
): Parcelable

@Parcelize
data class ZonaRespuesta(
    @SerializedName("data") val data: Zona
): Parcelable

@Parcelize
data class Zona(
    @SerializedName("ID_zona") val id: Int?,
    @SerializedName("zona") val zona: String,
    @SerializedName("estado") val estado: Boolean?
): Parcelable
