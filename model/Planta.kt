package com.example.listaplantassansiveria.model

import java.io.Serializable

data class Planta(
    val id: Int,
    var nombre: String,
    var ubicacion: String,
    var notas: String,
    var fechaUltimoRiego: String,
    var horaUltimoRiego: String,
    var estadoSalud: String,
    val imagenResId: Int
) : Serializable