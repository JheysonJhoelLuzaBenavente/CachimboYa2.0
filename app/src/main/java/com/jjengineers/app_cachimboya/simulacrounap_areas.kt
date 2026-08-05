package com.jjengineers.app_cachimboya

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity

class simulacrounap_areas : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_simulacrounap_areas)

        val btnVolverMenu: ImageButton = findViewById(R.id.btnVolverMenu)
        val btnIngenierias: Button = findViewById(R.id.btnIngenierias)
        val btnBiomedicas: Button = findViewById(R.id.btnBiomedicas)
        val btnSociales: Button = findViewById(R.id.btnSociales)

        // Botón para retroceder a la lista de universidades
        btnVolverMenu.setOnClickListener {
            finish()
        }

        // Lógica para cada área
        btnIngenierias.setOnClickListener {
            irAPantallaComenzar("INGENIERIAS")
        }

        btnBiomedicas.setOnClickListener {
            irAPantallaComenzar("BIOMEDICAS")
        }

        btnSociales.setOnClickListener {
            irAPantallaComenzar("SOCIALES")
        }
    }

    // Función que envía el área seleccionada a la pantalla de "Comenzar"
    private fun irAPantallaComenzar(areaSeleccionada: String) {
        // NOTA: Cambia "simulacrounap_inicio::class.java" por el nombre real
        // de la clase de tu pantalla azul que tiene el botón "Comenzar"
        val intent = Intent(this, simulacrounap_inicio::class.java)

        // Pasamos el área como un extra para usarlo más adelante
        intent.putExtra("AREA_UNA", areaSeleccionada)

        startActivity(intent)
    }
}