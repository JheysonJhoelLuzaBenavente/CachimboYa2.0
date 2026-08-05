package com.jjengineers.app_cachimboya

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class simulacrounaj_resultado : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_simulacrounaj_resultado)

        // 1. Recibir los datos del Intent (enviados desde simulacrounaj_preguntas)
        @Suppress("UNCHECKED_CAST")
        val correctasMap = intent.getSerializableExtra("correctasPorAsignatura") as? java.util.HashMap<String, Int> ?: hashMapOf()
        val incorrectAnswers = intent.getIntExtra("incorrectasTotales", 0)
        val areaSeleccionada = intent.getStringExtra("AREA_UNA") ?: "SOCIALES"

        val correctAnswers = correctasMap.values.sum()

        // 2. Sistema de Calificación (Se conservan los puntajes y pesos)
        var puntajeReal = 0.0

        for ((asignatura, cantidad) in correctasMap) {
            val ponderacion = obtenerPonderacionOficial(asignatura, areaSeleccionada)
            puntajeReal += (10.0 * ponderacion * cantidad)
        }

        // Restamos 0.5 puntos por cada respuesta incorrecta
        val ptsPorIncorrecta = 0.5
        puntajeReal -= (incorrectAnswers * ptsPorIncorrecta)
        val puntajeFinal = if (puntajeReal < 0) 0.0 else puntajeReal

        // 3. Enlazar Vistas Principales
        val tvPuntajeTotal: TextView = findViewById(R.id.tvPuntajeTotal)
        val tvCorrectas: TextView = findViewById(R.id.tvCorrectas)
        val tvIncorrectas: TextView = findViewById(R.id.tvIncorrectas)
        val tvRecomendacion: TextView = findViewById(R.id.tvRecomendacion)
        val tvReporteDetallado: TextView = findViewById(R.id.tvReporteDetallado)

        val pbMate: ProgressBar = findViewById(R.id.pbMate)
        val tvPorcentajeMate: TextView = findViewById(R.id.tvPorcentajeMate)
        val pbVerbal: ProgressBar = findViewById(R.id.pbVerbal)
        val tvPorcentajeVerbal: TextView = findViewById(R.id.tvPorcentajeVerbal)
        val pbConocimientos: ProgressBar = findViewById(R.id.pbConocimientos)
        val tvPorcentajeConocimientos: TextView = findViewById(R.id.tvPorcentajeConocimientos)
        val btnVolver: Button = findViewById(R.id.btnVolver) // Asegúrate de que el ID en XML sea este

        // 4. Asignar Valores Globales
        tvPuntajeTotal.text = "%.2f".format(puntajeFinal)
        tvCorrectas.text = "✔️ Correctas: $correctAnswers"
        tvIncorrectas.text = "❌ Incorrectas: $incorrectAnswers"

        // 5. Agrupar datos para las Barras de Progreso
        val correctMate = correctasMap["Razonamiento Matemático"] ?: 0
        val correctVerbal = (correctasMap["Comunicación"] ?: 0) + (correctasMap["Razonamiento Verbal"] ?: 0)
        val correctConocimientos = correctAnswers - correctMate - correctVerbal

        // Ajusta estos totales según cuántas preguntas vengan realmente en el examen UNAJ
        val totalMate = 12
        val totalVerbal = 12
        val totalConocimientos = 36

        val percMate = if (totalMate > 0) ((correctMate.toDouble() / totalMate) * 100).toInt() else 0
        val percVerbal = if (totalVerbal > 0) ((correctVerbal.toDouble() / totalVerbal) * 100).toInt() else 0
        val percConocimientos = if (totalConocimientos > 0) ((correctConocimientos.toDouble() / totalConocimientos) * 100).toInt() else 0

        pbMate.progress = percMate
        tvPorcentajeMate.text = "$percMate%"
        pbVerbal.progress = percVerbal
        tvPorcentajeVerbal.text = "$percVerbal%"
        pbConocimientos.progress = percConocimientos
        tvPorcentajeConocimientos.text = "$percConocimientos%"

        // 6. Recomendación Básica (Adaptada a UNAJ)
        val minScore = minOf(percMate, percVerbal, percConocimientos)
        when {
            puntajeFinal > 2100.0 -> tvRecomendacion.text = "🔥 ¡Nivel Cachimbo UNAJ! Estás listo para luchar por los primeros puestos."
            minScore == percMate -> tvRecomendacion.text = "💡 Tu debilidad es Razonamiento Matemático. Necesitas dominar esto para asegurar tu vacante."
            minScore == percVerbal -> tvRecomendacion.text = "💡 Tienes que reforzar Letras/Comunicación. La comprensión de textos es clave."
            minScore == percConocimientos -> tvRecomendacion.text = "💡 Debes mejorar en Conocimientos. Repasa letras y ciencias."
            else -> tvRecomendacion.text = "💡 Sigue practicando los simulacros."
        }

        // 7. LÓGICA DEL DASHBOARD ANALÍTICO DETALLADO
        val rankingCursos = mutableListOf<Triple<String, Int, Double>>()

        for ((asignatura, cantidad) in correctasMap) {
            val ponderacion = obtenerPonderacionOficial(asignatura, areaSeleccionada)
            val puntajeAportado = (10.0 * ponderacion * cantidad)
            if (cantidad > 0) {
                rankingCursos.add(Triple(asignatura, cantidad, puntajeAportado))
            }
        }

        rankingCursos.sortByDescending { it.third }
        val reporte = StringBuilder()

        if (rankingCursos.isNotEmpty()) {
            reporte.append("🏆 TUS FORTALEZAS (Donde más sumas puntos):\n")
            rankingCursos.take(2).forEach { (curso, correctas, pts) ->
                reporte.append("🟢 $curso: $correctas aciertos (+${"%.1f".format(pts)} pts)\n")
            }

            reporte.append("\n⚠️ ALERTA DE MEJORA (Cursos críticos por repasar):\n")
            val cursosCriticos = mutableListOf<Pair<String, Double>>()

            // Cursos clave adaptados a UNAJ (Ingenierías y Sociales)
            val cursosClave = when (areaSeleccionada) {
                "INGENIERIAS" -> listOf("Razonamiento Matemático", "Física", "Aritmética", "Álgebra")
                "SOCIALES" -> listOf("Razonamiento Verbal", "Historia", "Economía", "Comunicación")
                else -> listOf()
            }

            for (curso in cursosClave) {
                val aciertos = correctasMap[curso] ?: 0
                if (aciertos <= 2) { // Si tiene 2 o menos aciertos en un curso vital
                    val pesoPerdido = obtenerPonderacionOficial(curso, areaSeleccionada)
                    cursosCriticos.add(Pair(curso, pesoPerdido))
                }
            }

            cursosCriticos.sortByDescending { it.second }

            if (cursosCriticos.isNotEmpty()) {
                cursosCriticos.take(3).forEach { (curso, _) ->
                    reporte.append("🔴 $curso (Tiene mucho peso en $areaSeleccionada)\n")
                }
            } else {
                reporte.append("✅ ¡Excelente balance en tus cursos de mayor peso!\n")
            }

        } else {
            reporte.append("❌ No registraste respuestas correctas válidas. ¡Revisa el temario y vuelve a intentarlo!\n")
        }

        reporte.append("\n💡 PLAN DE ACCIÓN:\n")
        if (puntajeFinal > 2100) {
            reporte.append("Mantén tu ritmo. Enfócate en asegurar las preguntas fáciles para no regalar puntos en contra.")
        } else if (puntajeFinal in 1200.0..2100.0) {
            reporte.append("Estás a medio camino. Revisa la teoría de tus áreas en 🔴 rojo antes de hacer otro simulacro.")
        } else {
            reporte.append("Necesitamos un reseteo estratégico. Construye una base sólida en Razonamiento Matemático y Verbal primero.")
        }

        tvReporteDetallado.text = reporte.toString()

        // 8. Botón para salir al menú principal (Limpia el historial)
        btnVolver.setOnClickListener {
            val intent = Intent(this, menuprincipal::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }

    // Se mantiene exactamente igual a tu modelo UNAP para respetar los puntajes
    private fun obtenerPonderacionOficial(asignatura: String, area: String): Double {
        return when (area) {
            "SOCIALES" -> when (asignatura) {
                "Razonamiento Matemático" -> 4.417
                "Comunicación", "Razonamiento Verbal" -> 7.603
                "Aritmética" -> 3.331
                "Álgebra" -> 3.185
                "Geometría" -> 3.120
                "Trigonometría" -> 3.120
                "Historia" -> 5.805
                "Geografía" -> 5.500
                "Educación Cívica" -> 5.500
                "Economía" -> 5.500
                "Psicología y Filosofía" -> 4.500
                "Literatura" -> 4.500
                "Física" -> 2.500
                "Química" -> 2.500
                "Biología y Anatomía" -> 2.500
                else -> 0.0
            }
            "INGENIERIAS" -> when (asignatura) {
                "Razonamiento Matemático" -> 7.603
                "Comunicación", "Razonamiento Verbal" -> 4.417
                "Aritmética" -> 5.201
                "Física" -> 5.905
                "Química" -> 5.500
                else -> 2.0
            }
            "BIOMEDICAS" -> when (asignatura) {
                "Razonamiento Matemático" -> 5.500
                "Biología y Anatomía" -> 7.816
                "Química" -> 6.623
                else -> 2.0
            }
            else -> 0.0
        }
    }
}