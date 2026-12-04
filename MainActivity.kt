package com.example.listaplantassansiveria

import android.content.Intent
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.example.listaplantassansiveria.adapter.PlantaAdapter
import com.example.listaplantassansiveria.model.Planta
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var swipeRefreshLayout: SwipeRefreshLayout
    private lateinit var fabAgregarPlanta: FloatingActionButton
    private lateinit var plantaAdapter: PlantaAdapter

    private val listaPlantas = mutableListOf(
        Planta(
            id = 1,
            nombre = "Ficus",
            ubicacion = "Recibidor",
            notas = "Evitar corrientes de aire frío.",
            fechaUltimoRiego = "2026-11-29",
            horaUltimoRiego = "08:45",
            estadoSalud = "SALUDABLE",
            imagenResId = R.drawable.planta_ficus
        ),
        Planta(
            id = 2,
            nombre = "Monstera",
            ubicacion = "Salón",
            notas = "Regar cuando la tierra esté seca al tacto.",
            fechaUltimoRiego = "2026-11-28",
            horaUltimoRiego = "09:30",
            estadoSalud = "SALUDABLE",
            imagenResId = R.drawable.planta_monstera
        ),
        Planta(
            id = 3,
            nombre = "Sansevieria",
            ubicacion = "Dormitorio",
            notas = "Riego escaso, tolera bien la sombra.",
            fechaUltimoRiego = "2026-11-26",
            horaUltimoRiego = "18:15",
            estadoSalud = "SALUDABLE",
            imagenResId = R.drawable.planta_sansevieria
        ),
        Planta(
            id = 4,
            nombre = "Pothos",
            ubicacion = "Balcón",
            notas = "Hojas amarillas: revisar drenaje y luz.",
            fechaUltimoRiego = "2026-11-22",
            horaUltimoRiego = "10:00",
            estadoSalud = "NECESITA_ATENCION",
            imagenResId = R.drawable.planta_pothos
        ),
        Planta(
            id = 5,
            nombre = "Cactus",
            ubicacion = "Estantería",
            notas = "Muy poca agua en invierno.",
            fechaUltimoRiego = "2026-11-27",
            horaUltimoRiego = "12:00",
            estadoSalud = "SALUDABLE",
            imagenResId = R.drawable.planta_cactus
        )
    )

    private val agregarPlantaLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val nuevaPlanta = result.data?.getSerializableExtra("nueva_planta") as? Planta
            if (nuevaPlanta != null) {
                listaPlantas.add(nuevaPlanta)
                plantaAdapter.submitList(listaPlantas.toList())
            }
        }
    }

    private val detallePlantaLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val plantaActualizada = result.data?.getSerializableExtra("planta_actualizada") as? Planta
            if (plantaActualizada != null) {
                val index = listaPlantas.indexOfFirst { it.id == plantaActualizada.id }
                if (index != -1) {
                    listaPlantas[index] = plantaActualizada
                    plantaAdapter.submitList(listaPlantas.toList())
                }
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        swipeRefreshLayout = findViewById(R.id.swipeRefreshLayout)
        fabAgregarPlanta = findViewById(R.id.fabAgregarPlanta)

        configurarRecyclerView()

        swipeRefreshLayout.setOnRefreshListener {
            plantaAdapter.submitList(listaPlantas.toList())
            swipeRefreshLayout.isRefreshing = false
        }

        fabAgregarPlanta.setOnClickListener {
            val intent = Intent(this, NuevaPlantaActivity::class.java)
            agregarPlantaLauncher.launch(intent)
        }
    }

    private fun configurarRecyclerView() {
        plantaAdapter = PlantaAdapter { planta ->
            val intent = Intent(this, PlantaDetalleActivity::class.java).apply {
                putExtra("planta", planta)
            }
            detallePlantaLauncher.launch(intent)
        }

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = plantaAdapter
        plantaAdapter.submitList(listaPlantas.toList())
    }
}