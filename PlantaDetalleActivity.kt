package com.example.listaplantassansiveria

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.listaplantassansiveria.model.Planta

class PlantaDetalleActivity : AppCompatActivity() {

    private lateinit var ivDetallePlanta: ImageView
    private lateinit var tvDetalleNombre: TextView
    private lateinit var tvDetalleUbicacion: TextView
    private lateinit var tvDetalleNotas: TextView
    private lateinit var tvDetalleRiego: TextView
    private lateinit var tvDetalleSalud: TextView
    private lateinit var btnCambiarEstadoDetalle: Button

    private lateinit var planta: Planta

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_planta_detalle)

        ivDetallePlanta = findViewById(R.id.ivDetallePlanta)
        tvDetalleNombre = findViewById(R.id.tvDetalleNombre)
        tvDetalleUbicacion = findViewById(R.id.tvDetalleUbicacion)
        tvDetalleNotas = findViewById(R.id.tvDetalleNotas)
        tvDetalleRiego = findViewById(R.id.tvDetalleRiego)
        tvDetalleSalud = findViewById(R.id.tvDetalleSalud)
        btnCambiarEstadoDetalle = findViewById(R.id.btnCambiarEstadoDetalle)

        val extraPlanta = intent.getSerializableExtra("planta")
        if (extraPlanta != null && extraPlanta is Planta) {
            planta = extraPlanta
            mostrarDatos()
        }

        btnCambiarEstadoDetalle.setOnClickListener {
            if (planta.estadoSalud == "Saludable") {
                planta.estadoSalud = "Necesita atención"
            } else {
                planta.estadoSalud = "Saludable"
            }
            mostrarDatos()
        }
    }

    private fun mostrarDatos() {
        tvDetalleNombre.text = planta.nombre
        tvDetalleUbicacion.text = getString(R.string.etiqueta_ubicacion, planta.ubicacion)
        tvDetalleNotas.text = "Notas: ${planta.notas}"
        tvDetalleRiego.text = getString(R.string.etiqueta_riego, planta.fechaUltimoRiego, planta.horaUltimoRiego)
        tvDetalleSalud.text = "Estado: ${planta.estadoSalud}"
        ivDetallePlanta.setImageResource(planta.imagenResId)
    }

    override fun onSupportNavigateUp(): Boolean {
        devolverPlantaYSalir()
        return true
    }

    private fun devolverPlantaYSalir() {
        val intent = Intent().apply {
            putExtra("planta_actualizada", planta)
        }
        setResult(RESULT_OK, intent)
        finish()
    }
}