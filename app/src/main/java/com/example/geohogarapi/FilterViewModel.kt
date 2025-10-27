package com.example.geohogarapi

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.geohogarapi.data.RetrofitClient
import com.example.geohogarapi.data.model.*
import kotlinx.coroutines.launch

class FilterViewModel : ViewModel() {

    // LiveData for filter options
    private val _zonas = MutableLiveData<List<Zona>>()
    val zonas: LiveData<List<Zona>> = _zonas

    private val _tiposInmueble = MutableLiveData<List<TipoInmueble>>()
    val tiposInmueble: LiveData<List<TipoInmueble>> = _tiposInmueble

    private val _ambientes = MutableLiveData<List<Ambientes>>()
    val ambientes: LiveData<List<Ambientes>> = _ambientes

    private val _estadosPropiedad = MutableLiveData<List<EstadoPropiedad>>()
    val estadosPropiedad: LiveData<List<EstadoPropiedad>> = _estadosPropiedad

    // LiveData for search results
    private val _searchResults = MutableLiveData<List<Propiedad>>()
    val searchResults: LiveData<List<Propiedad>> = _searchResults

    init {
        fetchAllFilters()
    }

    fun buscarPropiedades(
        precioDesde: Double?, precioHasta: Double?, zonaId: Int?, tipoInmuebleId: Int?,
        ambienteId: Int?, estadoPropiedadId: Int?, garage: Boolean?, balcon: Boolean?,
        patio: Boolean?, aceptaMascota: Boolean?
    ) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.instance.filtrarPropiedades(
                    precioDesde, precioHasta, zonaId, tipoInmuebleId, ambienteId,
                    estadoPropiedadId, garage, balcon, patio, aceptaMascota
                )
                if (response.isSuccessful) {
                    _searchResults.postValue(response.body()?.data)
                }
            } catch (e: Exception) {
                // Handle exceptions
            }
        }
    }

    private fun fetchAllFilters() {
        viewModelScope.launch {
            try {
                val zonaResponse = RetrofitClient.instance.getZonas()
                if (zonaResponse.isSuccessful) {
                    _zonas.postValue(zonaResponse.body()?.data)
                }

                val tipoInmuebleResponse = RetrofitClient.instance.getTiposInmueble()
                if (tipoInmuebleResponse.isSuccessful) {
                    _tiposInmueble.postValue(tipoInmuebleResponse.body()?.data)
                }

                val ambienteResponse = RetrofitClient.instance.getAmbientes()
                if (ambienteResponse.isSuccessful) {
                    _ambientes.postValue(ambienteResponse.body()?.data)
                }

                val estadoPropiedadResponse = RetrofitClient.instance.getEstadosPropiedad()
                if (estadoPropiedadResponse.isSuccessful) {
                    _estadosPropiedad.postValue(estadoPropiedadResponse.body()?.data)
                }

            } catch (e: Exception) {
                // Handle exceptions, e.g., network errors
            }
        }
    }
}