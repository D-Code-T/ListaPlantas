package com.example.listaplantassansiveria

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.listaplantassansiveria.model.Planta
import java.util.Calendar

class NuevaPlantaActivity : AppCompatActivity() {

    private lateinit var etNombrePlanta: EditText
    private lateinit var etUbicacionPlanta: EditText
    private lateinit var etNotasPlanta: EditText
    private lateinit var btnFechaPlanta: Button
    private lateinit var btnHoraPlanta: Button
    private lateinit var btnGuardarPlanta: Button
    private lateinit var ivNuevaPlanta: ImageView

    private var fechaSeleccionada = ""
    private var horaSeleccionada = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_nueva_planta)

        etNombrePlanta = findViewById(R.id.etNombrePlanta)
        etUbicacionPlanta = findViewById(R.id.etUbicacionPlanta)
        etNotasPlanta = findViewById(R.id.etNotasPlanta)
        btnFechaPlanta = findViewById(R.id.btnFechaPlanta)
        btnHoraPlanta = findViewById(R.id.btnHoraPlanta)
        btnGuardarPlanta = findViewById(R.id.btnGuardarPlanta)
        ivNuevaPlanta = findViewById(R.id.ivNuevaPlanta)

        val calendar = Calendar.getInstance()

        btnFechaPlanta.setOnClickListener {
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            DatePickerDialog(this, { _, y, m, d ->
                fechaSeleccionada = String.format("%02d/%02d/%d", d, m + 1, y)
                btnFechaPlanta.text = fechaSeleccionada
            }, year, month, day).show()
        }

        btnHoraPlanta.setOnClickListener {
            val hour = calendar.get(Calendar.HOUR_OF_DAY)
            val minute = calendar.get(Calendar.MINUTE)

            TimePickerDialog(this, { _, h, min ->
                horaSeleccionada = String.format("%02d:%02d", h, min)
                btnHoraPlanta.text = horaSeleccionada
            }, hour, minute, true).show()
        }

        btnGuardarPlanta.setOnClickListener {
            val nombre = etNombrePlanta.text.toString().trim()
            val ubicacion = etUbicacionPlanta.text.toString().trim()
            val notas = etNotasPlanta.text.toString().trim()

            if (nombre.isEmpty() || ubicacion.isEmpty() || fechaSeleccionada.isEmpty() || horaSeleccionada.isEmpty()) {
                Toast.makeText(this, R.string.msg_campos_vacios, Toast.LENGTH_SHORT).show()
            } else {
                val nuevaPlanta = Planta(
                    id = System.currentTimeMillis().toInt(),
                    nombre = nombre,
                    ubicacion = ubicacion,
                    notas = notas,
                    fechaUltimoRiego = fechaSeleccionada,
                    horaUltimoRiego = horaSeleccionada,
                    estadoSalud = "Saludable",
                    imagenResId = R.mipmap.ic_launcher
                )

                val resultIntent = Intent().apply {
                    putExtra("nueva_planta", nuevaPlanta)
                }
                setResult(RESULT_OK, resultIntent)
                finish()
            }
        }
    }
}