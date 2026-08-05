package com.jjengineers.app_cachimboya

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button

class simulacrounap_inicio : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_simulacrounap_inicio)

        // 1. Capturamos el área que el usuario eligió en la pantalla anterior
        // (Si por algún motivo llega vacío, le ponemos "INGENIERIAS" por defecto)
        val areaSeleccionada = intent.getStringExtra("AREA_UNA") ?: "INGENIERIAS"

        val startButton: Button = findViewById(R.id.startButton)
        startButton.setOnClickListener {
            val intent = Intent(this, simulacrounap_preguntas::class.java)

            // 2. Enviamos el área seleccionada a la pantalla del examen real
            intent.putExtra("AREA_UNA", areaSeleccionada)

            startActivity(intent)

            // TIP: Es buena práctica poner finish() aquí para que cuando el usuario
            // termine el examen y presione "atrás", no vuelva a ver el botón "Comenzar"
            finish()
        }
    }
}