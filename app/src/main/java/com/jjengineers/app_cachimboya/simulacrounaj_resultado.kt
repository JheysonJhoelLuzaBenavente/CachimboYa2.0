package com.jjengineers.app_cachimboya

import android.os.Bundle
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class simulacrounaj_resultado : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_simulacrounaj_resultado)

        val correctAnswers = intent.getIntExtra("correctAnswers", 0)
        val incorrectAnswers = intent.getIntExtra("incorrectAnswers", 0)

        val correctMate = intent.getIntExtra("correctMate", 0)
        val totalMate = intent.getIntExtra("totalMate", 1)
        val correctVerbal = intent.getIntExtra("correctVerbal", 0)
        val totalVerbal = intent.getIntExtra("totalVerbal", 1)
        val correctConocimientos = intent.getIntExtra("correctConocimientos", 0)
        val totalConocimientos = intent.getIntExtra("totalConocimientos", 1)

        // Sistema de Calificación UNAJ (puedes ajustar los puntos según prospecto)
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

        // Recomendación Dinámica UNAJ
        val minScore = minOf(percMate, percVerbal, percConocimientos)
        when {
            puntajeFinal > 350 -> tvRecomendacion.text = "🔥 ¡Gozu! Tienes el nivel necesario para asegurar tu ingreso a la UNAJ."
            minScore == percMate -> tvRecomendacion.text = "💡 Recomendación: Refuerza tu Razonamiento Matemático. Las carreras de la UNAJ requieren buena base numérica."
            minScore == percVerbal -> tvRecomendacion.text = "💡 Tienes que mejorar en Razonamiento Verbal. ¡No pierdas puntos fáciles en comprensión!"
            minScore == percConocimientos -> tvRecomendacion.text = "💡 Las áreas de Conocimientos están bajas. Revisa el prospecto específico de la UNAJ y dale duro a esos temas."
            else -> tvRecomendacion.text = "💡 A seguir estudiando. Analiza en qué te equivocaste para la próxima."
        }

        btnVolver.setOnClickListener { finish() }
    }
}