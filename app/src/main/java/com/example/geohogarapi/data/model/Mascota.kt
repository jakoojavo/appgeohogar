package com.example.geohogarapi.data.model

import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize
import android.os.Parcelable

@Parcelize
data class ListaDeMascotas(
    @SerializedName("data") val data: List<Mascota>
): Parcelable

@Parcelize
data class MascotaRespuesta(
    @SerializedName("data") val data: Mascota
): Parcelable

@Parcelize
data class Mascota(
    @SerializedName("ID_Mascota") val id: Int?,
    @SerializedName("Mascota") val mascota: String,
    @SerializedName("estado") val estado: Boolean?
): Parcelable
