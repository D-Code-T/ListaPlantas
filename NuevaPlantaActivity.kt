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

