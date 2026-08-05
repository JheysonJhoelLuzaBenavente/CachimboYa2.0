package com.jjengineers.app_cachimboya

import android.content.Intent
import android.widget.ImageButton
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class simulacrosdeadmision : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_simulacrosdeadmision)

        val btn1: ImageButton = findViewById(R.id.buttonsimulacrounap)
        btn1.setOnClickListener {
            // ¡AQUÍ ESTÁ EL CAMBIO!
            // Ahora llama a la nueva pantalla de selección de áreas
            val intent = Intent(this, simulacrounap_areas::class.java)
            startActivity(intent)
        }

        val btn2: ImageButton = findViewById(R.id.buttonsimulacrounaj)
        btn2.setOnClickListener {
            // Este se mantiene igual (va directo al inicio de UNAJ)
            val intent = Intent(this, simulacrounaj_areas::class.java)
            startActivity(intent)
        }

        val btn3: ImageButton = findViewById(R.id.ButtonFL1)
        btn3.setOnClickListener {
            // Botón de retroceder al menú principal
            val intent = Intent(this, menuprincipal::class.java)
            startActivity(intent)
        }
    }
}