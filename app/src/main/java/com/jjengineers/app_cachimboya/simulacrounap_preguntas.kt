package com.jjengineers.app_cachimboya

import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.widget.Button
import android.widget.ImageView
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import java.util.concurrent.TimeUnit

class simulacrounap_preguntas : AppCompatActivity() {

    private lateinit var timerTextView: TextView
    private lateinit var questionImageView: ImageView
    private lateinit var questionTextView: TextView
    private lateinit var optionsRadioGroup: RadioGroup
    private lateinit var nextButton: Button
    private lateinit var countDownTimer: CountDownTimer

    // Base de datos transcrita íntegramente del examen "ÁREA: SOCIALES / TIPO DE PRUEBA R" (UNAP-UNA Puno).
    // - "text" incluye el enunciado completo. Para las preguntas con gráfico (5, 6, 8, 40, 41) se agrega
    //   entre corchetes una descripción del dibujo, ya que el PDF trae la figura como imagen, no como texto.
    // - "imageResId" queda en null salvo en esas 5 preguntas, donde debes crear el drawable recortando
    //   la figura real del PDF (nombres sugeridos: ps5_sociales, ps6_sociales, ps8_sociales, ps40_sociales,
    //   ps41_sociales) para mostrarla junto a la descripción.
    // - "correctAnswer" guarda el texto completo de la alternativa correcta (coincide exactamente con un
    //   elemento de "options"), así el checkAnswer() original no necesita cambios.
    // ⚠️ Pregunta 8: con el texto/figura que pude extraer del PDF (tgα=5/8, bases "2x" y "x+2") no alcanza
    //   para determinar x de forma unívoca. Placeholder = A) — VERIFICA con la imagen completa.
    // ⚠️ Pregunta 41: cuadro mágico, solo se distinguen 5 de 9 celdas (9, x, 20, 21). Insuficiente para
    //   resolver "x" con certeza. Placeholder = C) — VERIFICA contra la imagen completa.
    // ⚠️ Pregunta 36: "Cuentos de circunstancias" y "Los hijos del sol" son ambos atribuibles a Abraham
    //   Valdelomar; se dejó B) por ser la más citada en bancos de preguntas equivalentes. VERIFICA.
    // ⚠️ Pregunta 47: el conector solicitado admite más de una lectura razonable; se dejó B) "por ello".
    // ⚠️ Preguntas 49-60: ítems de autopercepción vocacional (escala de acuerdo/desacuerdo), sin alternativa
    //   objetivamente correcta. Placeholder C) "ni de acuerdo ni desacuerdo". Si tu app solo debe mostrarlas
    //   sin calificar, sácalas del conteo de aciertos (correctAnswers / questions.size).
    private val questions = listOf(
        Question(
            text = "1) ¿Qué tanto por ciento de 700 es 245?",
            imageResId = null,
            options = listOf("A) 25%", "B) 30%", "C) 55%", "D) 40%", "E) 35%"),
            correctAnswer = "E) 35%",
            subject = "Aritmética"
        ),
        Question(
            text = "2) Si el precio de un artículo subió de S/.16 a S/.28. ¿En qué porcentaje subió?",
            imageResId = null,
            options = listOf("A) 80 %", "B) 90 %", "C) 75 %", "D) 25 %", "E) 45 %"),
            correctAnswer = "C) 75 %",
            subject = "Aritmética"
        ),
        Question(
            text = "3) El ingreso de cierta empresa está dado por: I(x) = -x² + 80x + 650. Según ello, calcule el máximo ingreso.",
            imageResId = null,
            options = listOf("A) 2250", "B) 2350", "C) 2025", "D) 1850", "E) 3200"),
            correctAnswer = "A) 2250",
            subject = "Álgebra"
        ),
        Question(
            text = "4) Calcule la solución entera positiva de: 2x² + 3x = 44",
            imageResId = null,
            options = listOf("A) 3", "B) 4", "C) 2", "D) 8", "E) 11"),
            correctAnswer = "B) 4",
            subject = "Álgebra"
        ),
        Question(
            text = "5) Del gráfico, AEFD es un cuadrado, ABCD es un rectángulo, M es punto medio y AM = 1. " +
                    "Calcule el área de la región EBCF. " +
                    "[Gráfico: rectángulo ABCD; A arriba-izquierda, E arriba-centro, B arriba-derecha; " +
                    "M es el punto medio del lado AD; D abajo-izquierda, F abajo-centro, C abajo-derecha; " +
                    "se traza el segmento FB, cuya longitud es 2√5.]",
            imageResId = R.drawable.ps5_sociales,
            options = listOf("A) 4u²", "B) 6u²", "C) 9u²", "D) 10u²", "E) 8u²"),
            correctAnswer = "E) 8u²",
            subject = "Geometría"
        ),
        Question(
            text = "6) Un terreno tiene la forma de un trapecio donde AB y BC miden 50 y 40 metros. " +
                    "Calcula el área del terreno en m². " +
                    "[Gráfico: trapecio ABCD; B y C forman el lado paralelo superior (BC = 40 m); " +
                    "AB = 50 m es el lado izquierdo; el ángulo en A mide 53° y el ángulo en D mide 45°.]",
            imageResId = R.drawable.ps6_sociales,
            options = listOf("A) 3200", "B) 2800", "C) 3000", "D) 3400", "E) 2600"),
            correctAnswer = "C) 3000",
            subject = "Geometría"
        ),
        Question(
            text = "7) Si: cosx·ctgx = 3, determina cscx – senx.",
            imageResId = null,
            options = listOf("A) 1", "B) 2", "C) 6", "D) 4", "E) 3"),
            correctAnswer = "E) 3",
            subject = "Trigonometría"
        ),
        Question(
            text = "8) Del gráfico mostrado, hallar tgθ, si tgα = 5/8. " +
                    "[Gráfico: triángulo con vértice superior (ápice); el ángulo α está en el vértice " +
                    "izquierdo de la base, sobre un tramo horizontal marcado \"2x\"; el ángulo θ está en un " +
                    "punto intermedio de la base, sobre el tramo siguiente marcado \"x+2\"; en el extremo " +
                    "derecho, donde cae la altura desde el ápice, hay un ángulo recto marcado.]",
            imageResId = R.drawable.ps8_sociales,
            options = listOf("A) 5/4", "B) 5/2", "C) 3/2", "D) 5/3", "E) 4/5"),
            correctAnswer = "A) 5/4",
            subject = "Trigonometría"
        ),
        Question(
            text = "9) ¿Cuál de las siguientes alternativas es una magnitud vectorial?",
            imageResId = null,
            options = listOf("A) Masa", "B) Velocidad", "C) Tiempo", "D) Energía", "E) Intensidad de Corriente"),
            correctAnswer = "B) Velocidad",
            subject = "Física"
        ),
        Question(
            text = "10) El enunciado: \"Todo cuerpo sobre el que no actúa ninguna fuerza permanece en reposo " +
                    "o moviéndose con movimiento rectilíneo y uniforme\", corresponde a:",
            imageResId = null,
            options = listOf(
                "A) Principio de acción y reacción",
                "B) Principio de Arquímedes",
                "C) Principio de Inercia",
                "D) Ley de la gravedad",
                "E) Ley de movimiento"
            ),
            correctAnswer = "C) Principio de Inercia",
            subject = "Física"
        ),
        Question(
            text = "11) De las siguientes magnitudes, una de ellas no es escalar.",
            imageResId = null,
            options = listOf("A) Volumen", "B) Temperatura", "C) Fuerza", "D) Tiempo", "E) Energía"),
            correctAnswer = "C) Fuerza",
            subject = "Física"
        ),
        Question(
            text = "12) Ernest Rutherford describe el átomo como si fuera",
            imageResId = null,
            options = listOf(
                "A) una esfera compacta.",
                "B) un budín de pasas.",
                "C) un sistema solar.",
                "D) un sistema esférico con niveles estacionario.",
                "E) una nube esférica."
            ),
            correctAnswer = "C) un sistema solar.",
            subject = "Química"
        ),
        Question(
            text = "13) Señale cuál de las siguientes opciones no es una mezcla.",
            imageResId = null,
            options = listOf("A) aire", "B) agua de mesa", "C) nube", "D) mayonesa", "E) ozono"),
            correctAnswer = "E) ozono",
            subject = "Química"
        ),
        Question(
            text = "14) Determine el período y el grupo al cual pertenece un átomo cuyo número atómico es 6.",
            imageResId = null,
            options = listOf("A) 2, (VIII A)", "B) 2, (IV A)", "C) 3, (III A)", "D) 3, (IV B)", "E) 2, (II A)"),
            correctAnswer = "B) 2, (IV A)",
            subject = "Química"
        ),
        Question(
            text = "15) El músculo esternocleidomastoideo está ubicado en",
            imageResId = null,
            options = listOf("A) Cabeza", "B) Cuello", "C) Espalda", "D) Tórax", "E) Brazo"),
            correctAnswer = "B) Cuello",
            subject = "Biología y Anatomía"
        ),
        Question(
            text = "16) Los aminoácidos son con respecto a las proteínas, lo que ... son con respecto a...",
            imageResId = null,
            options = listOf(
                "A) las grasas – los lípidos",
                "B) los carbohidratos – las enzimas",
                "C) los azúcares – las proteínas",
                "D) los nucleótidos – los ácidos nucleicos",
                "E) los polisacáridos – los azúcares"
            ),
            correctAnswer = "D) los nucleótidos – los ácidos nucleicos",
            subject = "Biología y Anatomía"
        ),
        Question(
            text = "17) Autor que plantea la teoría del condicionamiento vicario",
            imageResId = null,
            options = listOf("A) Thorndike", "B) Jean Piaget", "C) Albert Bandura", "D) B.F. Skinner", "E) Juan Pavlov"),
            correctAnswer = "C) Albert Bandura",
            subject = "Psicología y Filosofía"
        ),
        Question(
            text = "18) Señale cómo se denomina el proceso psíquico que almacena de modo activo la información " +
                    "de la experiencia vivida y es capaz de evocarla:",
            imageResId = null,
            options = listOf("A) Cognitivo", "B) Percepción", "C) Memoria", "D) Imaginación", "E) Inteligencia"),
            correctAnswer = "C) Memoria",
            subject = "Psicología y Filosofía"
        ),
        Question(
            text = "19) La posición del agnóstico es:",
            imageResId = null,
            options = listOf(
                "A) rechazar todo lo religioso.",
                "B) dudar de todo.",
                "C) creer sólo en lo material.",
                "D) pensar que Dios es incognoscible.",
                "E) negar a Dios."
            ),
            correctAnswer = "D) pensar que Dios es incognoscible.",
            subject = "Psicología y Filosofía"
        ),
        Question(
            text = "20) No es una disciplina filosófica:",
            imageResId = null,
            options = listOf("A) Estética", "B) Epistemología", "C) Ontología.", "D) Axiología", "E) Biología"),
            correctAnswer = "E) Biología",
            subject = "Psicología y Filosofía"
        ),
        Question(
            text = "21) ¿Qué departamento del país tiene solo región costa?",
            imageResId = null,
            options = listOf("A) Tacna.", "B) La Libertad.", "C) Lambayeque.", "D) Tumbes.", "E) Ica"),
            correctAnswer = "D) Tumbes.",
            subject = "Geografía"
        ),
        Question(
            text = "22) Según el geógrafo Javier Pulgar, la región Costa o Chala va desde:",
            imageResId = null,
            options = listOf(
                "A) 0 - 500 m.s.n.m.",
                "B) 500 - 2500 m.s.n.m.",
                "C) 2500 - 3500 m.s.n.m.",
                "D) 3500 - 4000 m.s.n.m.",
                "E) 4500 - 5000 m.s.n.m."
            ),
            correctAnswer = "A) 0 - 500 m.s.n.m.",
            subject = "Geografía"
        ),
        Question(
            text = "23) Marque la alternativa que no corresponde a los factores que determinan la gran " +
                    "variedad de climas del Perú:",
            imageResId = null,
            options = listOf(
                "A) Cordillera de los Andes.",
                "B) Las corrientes de Humboldt y el Niño.",
                "C) El anticiclón del Pacífico Sur.",
                "D) El cinturón de fuego del Pacífico.",
                "E) La gravedad Lunar"
            ),
            correctAnswer = "E) La gravedad Lunar",
            subject = "Geografía"
        ),
        Question(
            text = "24) El último continente en descubrirse fue:",
            imageResId = null,
            options = listOf("A) América", "B) Ártico", "C) Oceanía", "D) Antártida", "E) Atlántida"),
            correctAnswer = "D) Antártida",
            subject = "Geografía"
        ),
        Question(
            text = "25) Es un periodo histórico de la Cultura Romana",
            imageResId = null,
            options = listOf("A) Arcaico", "B) Helenístico", "C) De la República", "D) Tebano", "E) Mediático"),
            correctAnswer = "C) De la República",
            subject = "Historia"
        ),
        Question(
            text = "26) Señale la alternativa que completa la proposición. Uno de los grandes cambios que se " +
                    "dio como característica de la Segunda Revolución Industrial, fue el uso de " +
                    "............... como fuente de energía.",
            imageResId = null,
            options = listOf("A) carbón", "B) energía geotérmica", "C) leña", "D) petróleo", "E) vapor de agua"),
            correctAnswer = "D) petróleo",
            subject = "Historia"
        ),
        Question(
            text = "27) Está encargada de hacer cumplir las leyes y la administración del estado:",
            imageResId = null,
            options = listOf(
                "A) Corte Suprema.",
                "B) Corte Superior.",
                "C) Poder Ejecutivo.",
                "D) Poder legislativo.",
                "E) Poder Judicial."
            ),
            correctAnswer = "C) Poder Ejecutivo.",
            subject = "Educación Cívica"
        ),
        Question(
            text = "28) Se refieren a las potestades de la persona humana sobre su condición física, " +
                    "psicológica, espiritual y propiedad privada, que le permiten lograr una vida digna, " +
                    "con la garantía del Estado y la sociedad.",
            imageResId = null,
            options = listOf(
                "A) Derechos humanos",
                "B) Constitución política",
                "C) Estado de derecho",
                "D) Patria potestad",
                "E) Derecho de Sucesorios"
            ),
            correctAnswer = "A) Derechos humanos",
            subject = "Educación Cívica"
        ),
        Question(
            text = "29) El Estado peruano es la nación jurídica y políticamente organizada, cuyos gobernantes " +
                    "son designados mediante elecciones democráticas y sufragio universal. Por ello, " +
                    "afirmamos que su gobierno es",
            imageResId = null,
            options = listOf(
                "A) descentralizado",
                "B) autoritario",
                "C) representativo",
                "D) autónomo",
                "E) totalitario"
            ),
            correctAnswer = "C) representativo",
            subject = "Educación Cívica"
        ),
        Question(
            text = "30) Hay derechos de primera, segunda y tercera generación, entre los primeros se " +
                    "considera el derecho a la:",
            imageResId = null,
            options = listOf("A) Educación.", "B) Vida.", "C) Vivienda digna.", "D) Paz.", "E) Guerra"),
            correctAnswer = "B) Vida.",
            subject = "Educación Cívica"
        ),
        Question(
            text = "31) El precio de un producto determinado por la correspondencia entre la oferta y la " +
                    "demanda se denomina:",
            imageResId = null,
            options = listOf(
                "A) precio de competencia.",
                "B) precio de equilibrio",
                "C) precio de producción.",
                "D) precio real.",
                "E) precio nominal."
            ),
            correctAnswer = "B) precio de equilibrio",
            subject = "Economía"
        ),
        Question(
            text = "32) Se denomina así a toda aportación que impone el Estado a personas que residen en " +
                    "países a través de las leyes pertinentes:",
            imageResId = null,
            options = listOf("A) Minka", "B) Planillas", "C) Contrabando", "D) Defraudación", "E) Tributos"),
            correctAnswer = "E) Tributos",
            subject = "Economía"
        ),
        Question(
            text = "33) Las palabras \"dieciséis\" y \"santiguáis\" son a la vez:",
            imageResId = null,
            options = listOf(
                "A) polisílabas y agudas.",
                "B) tetrasílabas y graves.",
                "C) trisílabas y agudas.",
                "D) trisílabas y graves.",
                "E) tetrasílabas y agudas"
            ),
            correctAnswer = "C) trisílabas y agudas.",
            subject = "Comunicación"
        ),
        Question(
            text = "34) La lingüística es una ciencia que tiene por propósito el estudio de:",
            imageResId = null,
            options = listOf(
                "A) La forma de hablar de cada persona.",
                "B) El estilo de cada uno de los escritores.",
                "C) La estructura y funcionamiento del lenguaje.",
                "D) Las lenguas europeas.",
                "E) La lengua castellana."
            ),
            correctAnswer = "C) La estructura y funcionamiento del lenguaje.",
            subject = "Comunicación"
        ),
        Question(
            text = "35) En el Lazarillo de Tormes, el ciego se dio cuenta que Lázaro comía las uvas de tres " +
                    "en tres:",
            imageResId = null,
            options = listOf(
                "A) por el ruido que Lázaro hacía al masticarlas",
                "B) porque el racimo se acabó demasiado pronto",
                "C) porque el ciego las comía de dos en dos y Lázaro no protestaba",
                "D) porque un tercer personaje se lo dijo al oído.",
                "E) porque otras veces Lázaro había hecho lo mismo"
            ),
            correctAnswer = "A) por el ruido que Lázaro hacía al masticarlas",
            subject = "Literatura"
        ),
        Question(
            text = "36) Abraham Valdelomar es autor de uno solo de estos libros. ¿Cuál es?",
            imageResId = null,
            options = listOf(
                "A) Cuentos malévolos",
                "B) Cuentos de circunstancias",
                "C) La venganza del cóndor",
                "D) Los hijos del sol",
                "E) Plantel de inválidos"
            ),
            correctAnswer = "B) Cuentos de circunstancias", // VERIFICAR: ver nota superior
            subject = "Literatura"
        ),
        Question(
            text = "37) Dos obreros trabajan juntos ganando diariamente, uno de ellos 2 soles más que el " +
                    "otro. Después de igual número de días de trabajo reciben 240 y 210 soles respectivamente. " +
                    "¿Cuánto gana diariamente el que recibe mayor suma de dinero?",
            imageResId = null,
            options = listOf("A) S/ 12", "B) S/ 14", "C) S/ 20", "D) S/ 16", "E) S/18"),
            correctAnswer = "D) S/ 16",
            subject = "Razonamiento Matemático"
        ),
        Question(
            text = "38) Una persona sube una escalera de tal manera que por cada 8 gradas que sube, baja 3. " +
                    "Si recorrió en total 173 gradas, ¿cuántas gradas en total descendió?",
            imageResId = null,
            options = listOf("A) 34", "B) 38", "C) 45", "D) 48", "E) 50"),
            correctAnswer = "C) 45",
            subject = "Razonamiento Matemático"
        ),
        Question(
            text = "39) Calcule el valor de A = 3 + 24 + 81 + 192 + ⋯ + 5184",
            imageResId = null,
            options = listOf("A) 14 754", "B) 18 252", "C) 19 172", "D) 19 456", "E) 18 145"),
            correctAnswer = "B) 18 252",
            subject = "Razonamiento Matemático"
        ),
        Question(
            text = "40) En la figura se observan cuatro semicircunferencias y AB = 8 cm. Calcule el perímetro " +
                    "de la región sombreada. " +
                    "[Gráfico: una semicircunferencia grande apoyada sobre todo el segmento AB, y tres " +
                    "semicircunferencias más pequeñas, alternadas hacia abajo, cuyos diámetros en conjunto " +
                    "también suman AB; la región sombreada es el área entre ambos contornos.]",
            imageResId = R.drawable.ps40_sociales,
            options = listOf("A) 10π cm", "B) 6π cm", "C) 16π cm", "D) 12π cm", "E) 8π cm"),
            correctAnswer = "E) 8π cm",
            subject = "Razonamiento Matemático"
        ),
        Question(
            text = "41) En un cuadrado mágico, la suma de los números de cada fila, columna o diagonal es " +
                    "siempre la misma. En el cuadrado mágico siguiente, halle la suma de cifras del valor de x: " +
                    "[Gráfico: cuadrícula 3x3; celda superior-izquierda = 9, superior-centro = x; celda " +
                    "inferior-izquierda = 20, inferior-derecha = 21; el resto de las celdas no se distingue " +
                    "en el PDF.]",
            imageResId = R.drawable.ps41_sociales,
            options = listOf("A) 4", "B) 6", "C) 8", "D) 5", "E) 7"),
            correctAnswer = "C) 8", // VERIFICAR: ver nota superior, faltan celdas
            subject = "Razonamiento Matemático"
        ),
        Question(
            text = "42) Halle la suma de cifras del resultado al operar: 27 × (10101…10101, número de 59 cifras)",
            imageResId = null,
            options = listOf("A) 270", "B) 274", "C) 272", "D) 266", "E) 268"),
            correctAnswer = "A) 270",
            subject = "Razonamiento Matemático"
        ),
        Question(
            text = "43) Sinónimo: SOCARRÓN",
            imageResId = null,
            options = listOf("A) Erudito", "B) Burlón", "C) Belicoso", "D) Bienhechor", "E) Rústico"),
            correctAnswer = "B) Burlón",
            subject = "Comunicación"
        ),
        Question(
            text = "44) TABACO : CIGARRO",
            imageResId = null,
            options = listOf(
                "A) Arcilla : ladrillo",
                "B) Papel : árbol",
                "C) Carpa : circo",
                "D) Profesores : escuela",
                "E) Artista : cuadro"
            ),
            correctAnswer = "A) Arcilla : ladrillo",
            subject = "Comunicación"
        ),
        Question(
            text = "45) El ............. de las aves enternecía el ................... de los enamorados, sus " +
                    "latidos se fundían en una sinfonía.",
            imageResId = null,
            options = listOf(
                "A) Murmullo - amor",
                "B) Chillido - corazón",
                "C) Canto - corazón",
                "D) Canto - amor",
                "E) fraude – tonto."
            ),
            correctAnswer = "C) Canto - corazón",
            subject = "Comunicación"
        ),
        Question(
            text = "46) Indique la palabra que no corresponde a: TRAZAR",
            imageResId = null,
            options = listOf("A) Decorar.", "B) Bosquejar.", "C) Diseñar.", "D) Dibujar.", "E) N.A."),
            correctAnswer = "A) Decorar.",
            subject = "Comunicación"
        ),
        Question(
            text = "47) Investigó, es posible …… que hará un buen trabajo.",
            imageResId = null,
            options = listOf("A) también", "B) por ello", "C) para", "D) es decir", "E) así que"),
            correctAnswer = "B) por ello", // VERIFICAR: ver nota superior
            subject = "Comunicación"
        ),
        Question(
            text = "48) Ordene correctamente las oraciones relacionadas con el tema del título. EL CARNAVAL. " +
                    "I. Pormenores del carnaval de Río. II. Actividad festiva donde reina la alegría. " +
                    "III. Carnaval de Río en Brasil. IV. Origen de la palabra carnaval.",
            imageResId = null,
            options = listOf(
                "A) IV – II - III - I",
                "B) II - IV – I - III",
                "C) III – I – II - IV",
                "D) IV – III – I - II",
                "E) I, II, III, IV"
            ),
            correctAnswer = "A) IV – II - III - I",
            subject = "Comunicación"
        ),
        // 49-60: ítems vocacionales sin respuesta objetivamente correcta.
        Question(
            text = "49) Me gustaría estudiar la evolución del hombre desde la antigüedad:",
            imageResId = null,
            options = listOf(
                "A) totalmente de acuerdo.", "B) de acuerdo.", "C) ni de acuerdo ni desacuerdo.",
                "D) desacuerdo.", "E) totalmente en desacuerdo"
            ),
            correctAnswer = "C) ni de acuerdo ni desacuerdo.",
            subject = "Orientación Vocacional"
        ),
        Question(
            text = "50) Me gustaría innovar en el conocimiento de programas informáticos.",
            imageResId = null,
            options = listOf(
                "A) totalmente de acuerdo.", "B) de acuerdo.", "C) ni de acuerdo ni desacuerdo.",
                "D) desacuerdo.", "E) totalmente en desacuerdo"
            ),
            correctAnswer = "C) ni de acuerdo ni desacuerdo.",
            subject = "Orientación Vocacional"
        ),
        Question(
            text = "51) Me gustaría trabajar en el ambiente industrial.",
            imageResId = null,
            options = listOf(
                "A) totalmente de acuerdo.", "B) de acuerdo.", "C) ni de acuerdo ni desacuerdo.",
                "D) desacuerdo.", "E) totalmente en desacuerdo"
            ),
            correctAnswer = "C) ni de acuerdo ni desacuerdo.",
            subject = "Orientación Vocacional"
        ),
        Question(
            text = "52) Me interesa el estudio de géneros literarios:",
            imageResId = null,
            options = listOf(
                "A) totalmente de acuerdo.", "B) de acuerdo.", "C) ni de acuerdo ni desacuerdo.",
                "D) desacuerdo.", "E) totalmente en desacuerdo"
            ),
            correctAnswer = "C) ni de acuerdo ni desacuerdo.",
            subject = "Orientación Vocacional"
        ),
        Question(
            text = "53) Me apasiona el estudio de la contaminación industrial en el mundo:",
            imageResId = null,
            options = listOf(
                "A) totalmente de acuerdo.", "B) de acuerdo.", "C) ni de acuerdo ni desacuerdo.",
                "D) desacuerdo.", "E) totalmente en desacuerdo"
            ),
            correctAnswer = "C) ni de acuerdo ni desacuerdo.",
            subject = "Orientación Vocacional"
        ),
        Question(
            text = "54) Me apasiona el estudio de las funciones geometrías trigonométricas",
            imageResId = null,
            options = listOf(
                "A) totalmente de acuerdo.", "B) de acuerdo.", "C) ni de acuerdo ni desacuerdo.",
                "D) desacuerdo.", "E) totalmente en desacuerdo"
            ),
            correctAnswer = "C) ni de acuerdo ni desacuerdo.",
            subject = "Orientación Vocacional"
        ),
        Question(
            text = "55) Me interesa el estudio del campo eléctrico y su funcionamiento.",
            imageResId = null,
            options = listOf(
                "A) totalmente de acuerdo.", "B) de acuerdo.", "C) ni de acuerdo ni desacuerdo.",
                "D) desacuerdo.", "E) totalmente en desacuerdo"
            ),
            correctAnswer = "C) ni de acuerdo ni desacuerdo.",
            subject = "Orientación Vocacional"
        ),
        Question(
            text = "56) Me apasiona trabajar en el diagnóstico nutricional de los animales pequeños.",
            imageResId = null,
            options = listOf(
                "A) totalmente de acuerdo.", "B) de acuerdo.", "C) ni de acuerdo ni desacuerdo.",
                "D) desacuerdo.", "E) totalmente en desacuerdo"
            ),
            correctAnswer = "C) ni de acuerdo ni desacuerdo.",
            subject = "Orientación Vocacional"
        ),
        Question(
            text = "57) Me interesa el asesoramiento hacia las familias según su inteligencia emocional.",
            imageResId = null,
            options = listOf(
                "A) totalmente de acuerdo.", "B) de acuerdo.", "C) ni de acuerdo ni desacuerdo.",
                "D) desacuerdo.", "E) totalmente en desacuerdo"
            ),
            correctAnswer = "C) ni de acuerdo ni desacuerdo.",
            subject = "Orientación Vocacional"
        ),
        Question(
            text = "58) Tengo interés en el estudio de las células, tanto animal como vegetal.",
            imageResId = null,
            options = listOf(
                "A) totalmente de acuerdo.", "B) de acuerdo.", "C) ni de acuerdo ni desacuerdo.",
                "D) desacuerdo.", "E) totalmente en desacuerdo"
            ),
            correctAnswer = "C) ni de acuerdo ni desacuerdo.",
            subject = "Orientación Vocacional"
        ),
        Question(
            text = "59) Me interesa el estudio del suelo en el altiplano.",
            imageResId = null,
            options = listOf(
                "A) totalmente de acuerdo.", "B) de acuerdo.", "C) ni de acuerdo ni desacuerdo.",
                "D) desacuerdo.", "E) totalmente en desacuerdo"
            ),
            correctAnswer = "C) ni de acuerdo ni desacuerdo.",
            subject = "Orientación Vocacional"
        ),
        Question(
            text = "60) Me gusta estudiar el proceso de poblamiento en América.",
            imageResId = null,
            options = listOf(
                "A) totalmente de acuerdo.", "B) de acuerdo.", "C) ni de acuerdo ni desacuerdo.",
                "D) desacuerdo.", "E) totalmente en desacuerdo"
            ),
            correctAnswer = "C) ni de acuerdo ni desacuerdo.",
            subject = "Orientación Vocacional"
        ),
    )

    private var currentQuestionIndex = 0
    private var correctAnswers = 0
    private var incorrectAnswers = 0

    // Conteo de aciertos por asignatura — esto es lo que la pantalla de resultados necesita
    // para calcular el puntaje ponderado oficial (obtenerPonderacionOficial).
    private val correctasPorAsignatura = HashMap<String, Int>()

    // Área seleccionada por el usuario antes de iniciar el simulacro (INGENIERIAS / BIOMEDICAS / SOCIALES).
    // Se recibe como extra al entrar a esta actividad; si no llega ninguna, se usa "SOCIALES" por defecto.
    private var areaSeleccionada: String = "SOCIALES"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_simulacrounap_preguntas)

        areaSeleccionada = intent.getStringExtra("AREA_UNA") ?: "SOCIALES"

        timerTextView = findViewById(R.id.timerTextView)
        questionImageView = findViewById(R.id.questionImageView)
        questionTextView = findViewById(R.id.questionTextView)
        optionsRadioGroup = findViewById(R.id.optionsRadioGroup)
        nextButton = findViewById(R.id.nextButton)

        startTimer()
        loadQuestion()

        nextButton.setOnClickListener {
            checkAnswer()
            currentQuestionIndex++
            if (currentQuestionIndex < questions.size) {
                loadQuestion()
            } else {
                countDownTimer.cancel()
                goToResultados()
            }
        }
    }

    private fun startTimer() {
        val totalTime = TimeUnit.HOURS.toMillis(2)

        countDownTimer = object : CountDownTimer(totalTime, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                val hms = String.format("%02d:%02d:%02d", TimeUnit.MILLISECONDS.toHours(millisUntilFinished),
                    TimeUnit.MILLISECONDS.toMinutes(millisUntilFinished) % TimeUnit.HOURS.toMinutes(1),
                    TimeUnit.MILLISECONDS.toSeconds(millisUntilFinished) % TimeUnit.MINUTES.toSeconds(1))
                timerTextView.text = hms
            }

            override fun onFinish() {
                timerTextView.text = "00:00:00"
                // Si el tiempo se acaba con una respuesta seleccionada en la pregunta actual
                // sin haber pulsado "Siguiente", igual la contamos antes de salir.
                if (optionsRadioGroup.checkedRadioButtonId != -1) {
                    checkAnswer()
                }
                goToResultados()
            }
        }

        countDownTimer.start()
    }

    private fun loadQuestion() {
        val question = questions[currentQuestionIndex]
        // Mostrar la imagen solo si la pregunta tiene gráfico; el resto del tiempo queda oculta
        // (evita el hueco vacío que dejaba antes con altura fija).
        if (question.imageResId != null) {
            questionImageView.setImageResource(question.imageResId)
            questionImageView.visibility = View.VISIBLE
        } else {
            questionImageView.visibility = View.GONE
        }
        questionTextView.text = question.text
        // Limpiar selección previa para que no quede marcada la respuesta de la pregunta anterior.
        optionsRadioGroup.clearCheck()
        // Cargar opciones (texto completo, no solo la letra)
        (optionsRadioGroup.getChildAt(0) as RadioButton).text = question.options[0]
        (optionsRadioGroup.getChildAt(1) as RadioButton).text = question.options[1]
        (optionsRadioGroup.getChildAt(2) as RadioButton).text = question.options[2]
        (optionsRadioGroup.getChildAt(3) as RadioButton).text = question.options[3]
        (optionsRadioGroup.getChildAt(4) as RadioButton).text = question.options[4]
    }

    private fun checkAnswer() {
        val selectedOptionId = optionsRadioGroup.checkedRadioButtonId
        if (selectedOptionId == -1) {
            // No marcó ninguna alternativa: cuenta como incorrecta, no como acierto de ninguna asignatura.
            incorrectAnswers++
            return
        }
        val selectedOption = findViewById<RadioButton>(selectedOptionId).text.toString()
        val question = questions[currentQuestionIndex]
        if (selectedOption == question.correctAnswer) {
            correctAnswers++
            correctasPorAsignatura[question.subject] = (correctasPorAsignatura[question.subject] ?: 0) + 1
        } else {
            incorrectAnswers++
        }
    }

    private fun goToResultados() {
        val intent = Intent(this, simulacrounap_resultado::class.java)
        // Estas son EXACTAMENTE las claves que simulacrounap_resultado espera leer.
        intent.putExtra("correctasPorAsignatura", correctasPorAsignatura)
        intent.putExtra("incorrectasTotales", incorrectAnswers)
        intent.putExtra("AREA_UNA", areaSeleccionada)
        startActivity(intent)
        finish()
    }
}
// La data class Question vive en Question.kt — no se redeclara aquí.
// Recuerda que "imageResId" ahora es nullable (Int?), así que Question.kt debe declararlo como
// `val imageResId: Int? = null` para que este archivo compile.