package com.example.geohogarapi

import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.geohogarapi.data.model.Propiedad
import com.example.geohogarapi.databinding.ActivityResultsBinding

class ResultsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResultsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val searchResults = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableArrayListExtra(FilterActivity.SEARCH_RESULTS_KEY, Propiedad::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableArrayListExtra(FilterActivity.SEARCH_RESULTS_KEY)
        }

        if (searchResults != null) {
            setupRecyclerView(searchResults)
        }
    }

    private fun setupRecyclerView(propiedades: List<Propiedad>) {
        binding.recyclerviewResults.apply {
            layoutManager = LinearLayoutManager(this@ResultsActivity)
            adapter = PropiedadAdapter(propiedades)
        }
    }
}
