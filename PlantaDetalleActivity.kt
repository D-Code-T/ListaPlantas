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

