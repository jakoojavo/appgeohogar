package com.example.geohogarapi

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.geohogarapi.data.model.Propiedad
import com.example.geohogarapi.databinding.ItemPropiedadBinding
// If you use an image loading library like Glide or Coil, add the import here

class PropiedadAdapter(private var propiedades: List<Propiedad>) : RecyclerView.Adapter<PropiedadAdapter.PropiedadViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PropiedadViewHolder {
        val binding = ItemPropiedadBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PropiedadViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PropiedadViewHolder, position: Int) {
        holder.bind(propiedades[position])
    }

    override fun getItemCount(): Int = propiedades.size

    class PropiedadViewHolder(private val binding: ItemPropiedadBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(propiedad: Propiedad) {
            binding.propiedadDireccion.text = propiedad.direccion
            binding.propiedadPrecio.text = "$${propiedad.precio}"
            binding.propiedadDescripcion.text = propiedad.descripcion

            // For image loading, you would use a library like Glide or Coil
            // For example, with Glide:
            // Glide.with(binding.root.context)
            //     .load(propiedad.imagenes?.firstOrNull()?.url) // Assuming the full URL is provided by the API
            //     .centerCrop()
            //     .into(binding.propiedadImage)
        }
    }
}