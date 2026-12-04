package com.example.listaplantassansiveria.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.listaplantassansiveria.R
import com.example.listaplantassansiveria.model.Planta

class PlantaAdapter(private val onPlantaClick: (Planta) -> Unit) :
    ListAdapter<Planta, PlantaAdapter.PlantaViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PlantaViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_planta, parent, false)
        return PlantaViewHolder(view)
    }

    override fun onBindViewHolder(holder: PlantaViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class PlantaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val ivPlanta: ImageView = itemView.findViewById(R.id.ivPlanta)
        private val tvNombrePlanta: TextView = itemView.findViewById(R.id.tvNombrePlanta)
        private val tvUbicacion: TextView = itemView.findViewById(R.id.tvUbicacion)
        private val tvUltimoRiego: TextView = itemView.findViewById(R.id.tvUltimoRiego)
        private val tvEstadoSalud: TextView = itemView.findViewById(R.id.tvEstadoSalud)

        fun bind(planta: Planta) {
            tvNombrePlanta.text = planta.nombre
            tvUbicacion.text = itemView.context.getString(R.string.etiqueta_ubicacion, planta.ubicacion)
            tvUltimoRiego.text = itemView.context.getString(R.string.etiqueta_riego, planta.fechaUltimoRiego, planta.horaUltimoRiego)
            tvEstadoSalud.text = planta.estadoSalud
            ivPlanta.setImageResource(planta.imagenResId)

            itemView.setOnClickListener {
                onPlantaClick(planta)
            }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<Planta>() {
        override fun areItemsTheSame(oldItem: Planta, newItem: Planta): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Planta, newItem: Planta): Boolean {
            return oldItem == newItem
        }
    }
}