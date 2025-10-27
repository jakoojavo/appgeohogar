package com.example.geohogarapi.data.model

import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize
import android.os.Parcelable

@Parcelize
data class ListaDeAmbientes(
    @SerializedName("data") val data: List<Ambientes>
): Parcelable

@Parcelize
data class AmbientesRespuesta(
    @SerializedName("data") val data: Ambientes
): Parcelable

@Parcelize
data class Ambientes(
    @SerializedName("ID_ambiente") val id: Int?,
    @SerializedName("ambientes") val ambientes: String,
    @SerializedName("estado") val estado: Boolean?
): Parcelable
