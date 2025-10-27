package com.example.geohogarapi

import android.content.Intent
import android.os.Bundle
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.geohogarapi.data.model.Ambientes
import com.example.geohogarapi.data.model.EstadoPropiedad
import com.example.geohogarapi.data.model.TipoInmueble
import com.example.geohogarapi.data.model.Zona
import com.example.geohogarapi.databinding.ActivityFilterBinding

class FilterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFilterBinding
    private val viewModel: FilterViewModel by viewModels()

    companion object {
        const val SEARCH_RESULTS_KEY = "SEARCH_RESULTS_KEY"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFilterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupSwitches()
        observeViewModel()
        setupSearchButton()
    }

    private fun setupSwitches() {
        // Set initial text
        binding.switchGarage.text = "Garage: No"
        binding.switchBalcon.text = "Balcón: No"
        binding.switchPatio.text = "Patio: No"
        binding.switchAceptaMascota.text = "Acepta Mascotas: No"

        // Add listeners
        binding.switchGarage.setOnCheckedChangeListener { _, isChecked ->
            binding.switchGarage.text = if (isChecked) "Garage: Sí" else "Garage: No"
        }
        binding.switchBalcon.setOnCheckedChangeListener { _, isChecked ->
            binding.switchBalcon.text = if (isChecked) "Balcón: Sí" else "Balcón: No"
        }
        binding.switchPatio.setOnCheckedChangeListener { _, isChecked ->
            binding.switchPatio.text = if (isChecked) "Patio: Sí" else "Patio: No"
        }
        binding.switchAceptaMascota.setOnCheckedChangeListener { _, isChecked ->
            binding.switchAceptaMascota.text = if (isChecked) "Acepta Mascotas: Sí" else "Acepta Mascotas: No"
        }
    }

    private fun observeViewModel() {
        viewModel.zonas.observe(this) { zonas ->
            addRadioButtonsToGroup(binding.radiogroupZona, zonas) { it.zona }
        }
        viewModel.tiposInmueble.observe(this) { tipos ->
            addRadioButtonsToGroup(binding.radiogroupTipoinmueble, tipos) { it.inmueble }
        }
        viewModel.ambientes.observe(this) { ambientes ->
            addRadioButtonsToGroup(binding.radiogroupAmbiente, ambientes) { it.ambientes }
        }
        viewModel.estadosPropiedad.observe(this) { estados ->
            addRadioButtonsToGroup(binding.radiogroupEstadopropiedad, estados) { it.estado_propiedad }
        }

        // Observe search results
        viewModel.searchResults.observe(this) { results ->
            if (results.isNullOrEmpty()) {
                Toast.makeText(this, "No se encontraron propiedades para los filtros seleccionados", Toast.LENGTH_LONG).show()
            } else {
                val intent = Intent(this, ResultsActivity::class.java).apply {
                    putParcelableArrayListExtra(SEARCH_RESULTS_KEY, ArrayList(results))
                }
                startActivity(intent)
            }
        }
    }

    private fun setupSearchButton() {
        binding.searchButton.setOnClickListener {
            val precioDesde = binding.priceFrom.text.toString().toDoubleOrNull()
            val precioHasta = binding.priceTo.text.toString().toDoubleOrNull()

            val zonaId = getSelectedIdFromRadioGroup(binding.radiogroupZona)
            val tipoInmuebleId = getSelectedIdFromRadioGroup(binding.radiogroupTipoinmueble)
            val ambienteId = getSelectedIdFromRadioGroup(binding.radiogroupAmbiente)
            val estadoPropiedadId = getSelectedIdFromRadioGroup(binding.radiogroupEstadopropiedad)

            viewModel.buscarPropiedades(
                precioDesde = precioDesde,
                precioHasta = precioHasta,
                zonaId = zonaId,
                tipoInmuebleId = tipoInmuebleId,
                ambienteId = ambienteId,
                estadoPropiedadId = estadoPropiedadId,
                garage = if (binding.switchGarage.isChecked) true else null,
                balcon = if (binding.switchBalcon.isChecked) true else null,
                patio = if (binding.switchPatio.isChecked) true else null,
                aceptaMascota = if (binding.switchAceptaMascota.isChecked) true else null
            )
        }
    }

    private fun getSelectedIdFromRadioGroup(radioGroup: RadioGroup): Int? {
        val selectedRadioButtonId = radioGroup.checkedRadioButtonId
        if (selectedRadioButtonId != -1) {
            val radioButton = radioGroup.findViewById<RadioButton>(selectedRadioButtonId)
            return when (val tag = radioButton.tag) {
                is Zona -> tag.id
                is Ambientes -> tag.id
                is TipoInmueble -> tag.id
                is EstadoPropiedad -> tag.id
                else -> null
            }
        }
        return null
    }

    private fun <T> addRadioButtonsToGroup(radioGroup: RadioGroup, items: List<T>?, nameSelector: (T) -> String) {
        radioGroup.removeAllViews() // Clear old buttons before adding new ones
        items?.forEach { item ->
            val radioButton = RadioButton(this)
            radioButton.text = nameSelector(item)
            radioButton.tag = item // Store the whole object in the tag
            radioGroup.addView(radioButton)
        }
    }
}
