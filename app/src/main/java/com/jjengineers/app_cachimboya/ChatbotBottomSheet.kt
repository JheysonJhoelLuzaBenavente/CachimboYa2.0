package com.jjengineers.app_cachimboya

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content // IMPORTANTE: Necesario para el System Instruction
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import com.google.ai.client.generativeai.type.RequestOptions

class ChatbotBottomSheet : BottomSheetDialogFragment() {

    // 1. Declaramos la variable en blanco (lateinit) para evitar la pantalla negra
    private lateinit var generativeModel: GenerativeModel

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.panel_chatbot, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 2. Inicializamos Gemini con el System Instruction de Cachimbo Ya!
        generativeModel = GenerativeModel(
            modelName = "gemini-3.5-flash",
            apiKey = "AQ.Ab8RN6IYuXNbxAnwfv7Gnkwx6qrmPFAmSBzY5v1c62WfLVLZQw",
            systemInstruction = content {
                text(
                    "Eres el tutor virtual oficial y exclusivo de la aplicación Cachimbo Ya!. " +
                            "Tu único propósito es guiar, orientar y preparar académicamente a los estudiantes que buscan " +
                            "ingresar a la universidad a través de los exámenes de admisión en Puno y Juliaca, " +
                            "con un enfoque profundo y detallado en la Universidad Nacional del Altiplano (UNA). " +
                            "Resuelve dudas sobre matemáticas, ciencias, letras, da tips de estudio y mantén un tono motivador " +
                            "y amigable. " +
                            "REGLA ESTRICTA: Si el usuario te hace preguntas generales, de cultura pop, te pide recetas o tareas " +
                            "fuera de la preparación preuniversitaria y los exámenes de admisión, debes negarte a responder " +
                            "cortésmente y recordarle que tu única especialidad es ayudarle a conseguir su vacante en la UNA."
                )
            }
        )

        val tvRespuestaBot = view.findViewById<TextView>(R.id.tvRespuestaBot)
        val etPregunta = view.findViewById<EditText>(R.id.etPregunta)
        val btnEnviar = view.findViewById<Button>(R.id.btnEnviar)

        btnEnviar.setOnClickListener {
            val preguntaUsuario = etPregunta.text.toString()
            if (preguntaUsuario.isNotEmpty()) {
                tvRespuestaBot.text = "Pensando..."
                etPregunta.text.clear()

                MainScope().launch {
                    try {
                        val response = generativeModel.generateContent(preguntaUsuario)
                        tvRespuestaBot.text = response.text
                    } catch (e: Exception) {
                        Log.e("ErrorGemini", "Causa real del problema: ", e)
                        tvRespuestaBot.text = "Error al conectar."
                    }
                }
            }
        }
    }
}