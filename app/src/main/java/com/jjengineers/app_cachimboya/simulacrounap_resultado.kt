package com.jjengineers.app_cachimboya

import android.os.Bundle
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class simulacrounap_resultado : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_simulacrounap_resultado)

        val correctAnswers = intent.getIntExtra("correctAnswers", 0)
        val incorrectAnswers = intent.getIntExtra("incorrectAnswers", 0)

        val correctMate = intent.getIntExtra("correctMate", 0)
        val totalMate = intent.getIntExtra("totalMate", 1)
        val correctVerbal = intent.getIntExtra("correctVerbal", 0)
        val totalVerbal = intent.getIntExtra("totalVerbal", 1)
        val correctConocimientos = intent.getIntExtra("correctConocimientos", 0)
        val totalConocimientos = intent.getIntExtra("totalConocimientos", 1)

        // Sistema de Calificación UNA
        val ptsPorCorrecta = 5.0
        val ptsPorIncorrecta = -0.5
        val puntajeReal = (correctAnswers * ptsPorCorrecta) + (incorrectAnswers * ptsPorIncorrecta)
        val puntajeFinal = if (puntajeReal < 0) 0.0 else puntajeReal

        // Vistas
        val tvPuntajeTotal: TextView = findViewById(R.id.tvPuntajeTotal)
        val tvCorrectas: TextView = findViewById(R.id.tvCorrectas)
        val tvIncorrectas: TextView = findViewById(R.id.tvIncorrectas)
        val tvRecomendacion: TextView = findViewById(R.id.tvRecomendacion)

        val pbMate: ProgressBar = findViewById(R.id.pbMate)
        val tvPorcentajeMate: TextView = findViewById(R.id.tvPorcentajeMate)
        val pbVerbal: ProgressBar = findViewById(R.id.pbVerbal)
        val tvPorcentajeVerbal: TextView = findViewById(R.id.tvPorcentajeVerbal)
        val pbConocimientos: ProgressBar = findViewById(R.id.pbConocimientos)
        val tvPorcentajeConocimientos: TextView = findViewById(R.id.tvPorcentajeConocimientos)
        val btnVolver: Button = findViewById(R.id.btnVolver)

        // Asignar Valores Globales
        tvPuntajeTotal.text = "%.2f".format(puntajeFinal)
        tvCorrectas.text = "✔️ $correctAnswers"
        tvIncorrectas.text = "❌ $incorrectAnswers"

        // Asignar Porcentajes por Área
        val percMate = ((correctMate.toDouble() / totalMate) * 100).toInt()
        val percVerbal = ((correctVerbal.toDouble() / totalVerbal) * 100).toInt()
        val percConocimientos = ((correctConocimientos.toDouble() / totalConocimientos) * 100).toInt()

        pbMate.progress = percMate
        tvPorcentajeMate.text = "$percMate%"
        pbVerbal.progress = percVerbal
        tvPorcentajeVerbal.text = "$percVerbal%"
        pbConocimientos.progress = percConocimientos
        tvPorcentajeConocimientos.text = "$percConocimientos%"

        // Recomendación Dinámica UNA
        val minScore = minOf(percMate, percVerbal, percConocimientos)
        when {
            puntajeFinal > 350 -> tvRecomendacion.text = "🔥 ¡Nivel Cachimbo UNA! Estás listo para luchar por los primeros puestos en el próximo examen."
            minScore == percMate -> tvRecomendacion.text = "💡 Tu debilidad es Razonamiento Matemático. Necesitas dominar esto para asegurar tu vacante en la UNA."
            minScore == percVerbal -> tvRecomendacion.text = "💡 Tienes que reforzar Razonamiento Verbal. La comprensión de textos es clave en el examen."
            minScore == percConocimientos -> tvRecomendacion.text = "💡 Debes mejorar en Conocimientos. Revisa el prospecto de la UNA y repasa letras y ciencias."
            else -> tvRecomendacion.text = "💡 Sigue practicando los simulacros."
        }

        btnVolver.setOnClickListener { finish() }
    }
}