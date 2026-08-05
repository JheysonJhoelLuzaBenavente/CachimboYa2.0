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

class simulacrounaj_preguntas : AppCompatActivity() {

    private lateinit var timerTextView: TextView
    private lateinit var questionImageView: ImageView
    private lateinit var questionTextView: TextView
    private lateinit var optionsRadioGroup: RadioGroup
    private lateinit var nextButton: Button
    private lateinit var countDownTimer: CountDownTimer

    // Base de datos transcrita íntegramente del examen "UNIVERSIDAD NACIONAL DE JULIACA (UNAJ) -
    // EXAMEN DE ADMISIÓN: 21-07-2013", a partir del PDF proporcionado (texto nítido, no fotos).
    // - "text" incluye el enunciado completo. Para las preguntas con gráfico (7, 27, 28, 29, 37, 41, 43)
    //   se agrega entre corchetes una descripción del dibujo, ya que el PDF trae la figura como imagen.
    // - "imageResId" queda en null salvo en esas preguntas, donde debes crear el drawable recortando
    //   la figura real del PDF (nombres sugeridos: unaj7, unaj27, unaj28, unaj29, unaj37, unaj41, unaj43)
    //   para mostrarla junto a la descripción.
    // - "correctAnswer" guarda el texto completo de la alternativa correcta (coincide exactamente con un
    //   elemento de "options"), así el checkAnswer() original no necesita cambios.
    // ⚠️ Pregunta 7: en el PDF hay un resaltado/apunte manuscrito ("5a²/2") pegado sobre las opciones,
    //   pero no marca con claridad ninguna alternativa como correcta. Placeholder = A) — VERIFICA con
    //   la imagen completa cuál alternativa está realmente marcada.
    // ⚠️ Pregunta 19: no se distingue ningún resaltado sobre las alternativas en el PDF. Placeholder = B)
    //   (CHANCAY) por ser la respuesta más consistente con el enunciado (estructura piramidal de
    //   180x140m de plataformas escalonadas). VERIFICA contra el original.
    // ⚠️ Pregunta 32: la configuración electrónica de la opción D salió con una notación extraña en la
    //   extracción del PDF ("[Ar]3s¹3d⁴"), probablemente deba decir "[Ar]3d⁶" o similar. VERIFICA.
    // ⚠️ Pregunta 40: la notación con los símbolos "[x]" y "(x)" como dos funciones distintas, y el
    //   "Calcule" final, se transcribió literal del PDF pero el símbolo compuesto exacto que se pide
    //   evaluar quedó ambiguo. VERIFICA la notación exacta contra el original.
    // ⚠️ Pregunta 41: es un criptograma/pirámide de multiplicación (U*N*A*J) que depende enteramente del
    //   gráfico; no se puede reconstruir la figura desde el texto. Se dejó solo el resultado resaltado
    //   (B=25). VERIFICA la figura completa antes de mostrarla sin imagen.
    // ⚠️ Pregunta 43: las alternativas están tapadas parcialmente por una marca de agua ("Colección...
    //   Likes") en el PDF; las opciones A y C quedaron idénticas en la extracción ("7h 21 3/11 min"), lo
    //   cual no puede ser correcto. Placeholder de la respuesta correcta = B). VERIFICA los 5 valores
    //   reales contra la imagen original antes de usar esta pregunta.
    private val questions = listOf(
        // ARITMÉTICA
        Question(
            text = "1) Después de cuánto tiempo un capital de S/. 2770 colocado al 5% trimestral produce una ganancia de S/. 5540?",
            imageResId = null,
            options = listOf("A) 13 años", "B) 11 años", "C) 10 años", "D) 15 años", "E) 12 años"),
            correctAnswer = "C) 10 años",
            subject = "Aritmética"
        ),
        Question(
            text = "2) De un salón de 50 alumnos se observa que la séptima parte de los varones usan lentes y la novena parte de las mujeres están con minifalda, ¿cuántos varones no usan lentes?",
            imageResId = null,
            options = listOf("A) 35", "B) 45", "C) 05", "D) 15", "E) 30"),
            correctAnswer = "A) 35",
            subject = "Aritmética"
        ),
        Question(
            text = "3) La cuarta parte de un cigarrillo corresponde a la colilla y Juan consume 1/64 de la parte fumable en cada pitada, ¿cuántas pitadas dio Juan si consumió 7/8 de la parte fumable?",
            imageResId = null,
            options = listOf("A) 84", "B) 21", "C) 32", "D) 56", "E) 65"),
            correctAnswer = "C) 32",
            subject = "Aritmética"
        ),
        // ÁLGEBRA
        Question(
            text = "4) Dada la función definida en los números reales por la ecuación f(x) = -3x² + 12x - 61, el rango de f es:",
            imageResId = null,
            options = listOf("A) ]-\u221e,+\u221e[", "B) ]49,+\u221e[", "C) [-49,+\u221e[", "D) ]-49,49[", "E) ]-\u221e,-49["),
            correctAnswer = "C) [-49,+\u221e[",
            subject = "Álgebra"
        ),
        Question(
            text = "5) Calcular \"n\", si la división: [(n-4)xⁿ + n(x²)] / (x-3) tiene como resto 2:",
            imageResId = null,
            options = listOf("A) 2", "B) 3", "C) 4", "D) 5", "E) 1"),
            correctAnswer = "B) 3",
            subject = "Álgebra"
        ),
        Question(
            text = "6) Carmen tenía cierto número de monedas de S/.1, cuadruplicó este número y le prestó a Luisa S/.200, quedándole menos de 104 monedas. Después le presta a Patty S/.50, quedándole más de S/.42. ¿Cuántas monedas tenía al inicio?",
            imageResId = null,
            options = listOf("A) 60", "B) 71", "C) 73", "D) 75", "E) 67"),
            correctAnswer = "C) 73",
            subject = "Aritmética"
        ),
        // GEOMETRÍA
        Question(
            text = "7) En la figura se tiene un cuadrado PQRS de lado 2a. Por Q se levanta QA ortogonal al cuadrado PQRS tal que QA=2a, SB=BR y C es el centro del cuadrado. Halle el área de la región triangular ABC. " +
                    "[Gráfico: cuadrado PQRS visto en perspectiva con QA perpendicular al plano del cuadrado; se traza el triángulo ABC dentro de la figura, con C en el centro del cuadrado y B sobre el lado SR.]",
            imageResId = R.drawable.unaj7,
            options = listOf("A) a\u00b2\u221a2/2", "B) a\u00b2/8", "C) a\u00b2\u221a5/2", "D) a\u00b2\u221a2/5", "E) 2a\u00b2"),
            correctAnswer = "A) a\u00b2\u221a2/2", // ⚠️ VERIFICAR: ver nota superior, sin resaltado claro
            subject = "Geometría"
        ),
        Question(
            text = "8) En un triángulo ABC, se traza la bisectriz CF y la ceviana BL. La bisectriz del ángulo ALB interseca a AB en E, tal que m<AEL = 2m<LBC = 8a. Determine la medida del ángulo a.",
            imageResId = null,
            options = listOf("A) 10°", "B) 20°", "C) 15°", "D) 25°", "E) 40°"),
            correctAnswer = "E) 40°",
            subject = "Geometría"
        ),
        Question(
            text = "9) En la diagonal BD de un cuadrado ABCD, se ubica el punto E y en la prolongación de ES, el punto F, si el triángulo FBE es equilátero; calcule AF/ED.",
            imageResId = null,
            options = listOf("A) 2", "B) 0.75", "C) 0.8", "D) 1.2", "E) 1"),
            correctAnswer = "A) 2",
            subject = "Geometría"
        ),
        // TRIGONOMETRÍA
        Question(
            text = "10) Halle el rango de la función f definida por: f(x) = 2cos x + cot x ; x \u2208 [\u03c0/4 ; 3\u03c0/4]",
            imageResId = null,
            options = listOf(
                "A) ]-1+\u221a3, 1+\u221a3[",
                "B) ]1-\u221a3, 1+\u221a3[",
                "C) ]-1+\u221a2, 1+\u221a2[",
                "D) ]-1-\u221a2, 1+\u221a2[",
                "E) ]-1-\u221a3, 1+\u221a3["
            ),
            correctAnswer = "C) ]-1+\u221a2, 1+\u221a2[",
            subject = "Trigonometría"
        ),
        Question(
            text = "11) En un triángulo rectángulo ABC (recto en B) se trazan las medianas BM y CN, de tal manera que dichos segmentos se intersecan formando un ángulo de 90°. Calcule el valor de tg del ángulo A. (a<c)",
            imageResId = null,
            options = listOf("A) 1/\u221a5", "B) 1/2", "C) -1/\u221a3", "D) -1/2", "E) 1/\u221a3"),
            correctAnswer = "E) 1/\u221a3",
            subject = "Trigonometría"
        ),
        Question(
            text = "12) Si x \u2208 [\u03c0; 2\u03c0] y sen\u00b2x = n/2 - 4. Halle el mayor valor de n.",
            imageResId = null,
            options = listOf("A) 10", "B) 8", "C) 6", "D) 4", "E) 2"),
            correctAnswer = "A) 10",
            subject = "Trigonometría"
        ),
        // LENGUAJE
        Question(
            text = "13) La madre le dice al niño: \"tienes que ir al colegio\"; el emisor y el código utilizados son:",
            imageResId = null,
            options = listOf(
                "A) Madre - lengua castellana.",
                "B) Niño - lengua castellana.",
                "C) Niño - ondas sonoras.",
                "D) Lengua castellana-ondas sonoras.",
                "E) Niño - madre."
            ),
            correctAnswer = "A) Madre - lengua castellana.",
            subject = "Lenguaje"
        ),
        Question(
            text = "14) Papá, es una palabra..........y la mayor fuerza de voz la tiene en la........sílaba",
            imageResId = null,
            options = listOf(
                "A) Sobreesdrújula - última.",
                "B) Grave -trasantepenúltima.",
                "C) Aguda - última.",
                "D) Grave - penúltima.",
                "E) Esdrújula - antepenúltima."
            ),
            correctAnswer = "C) Aguda - última.",
            subject = "Lenguaje"
        ),
        // LITERATURA
        Question(
            text = "15) La obra cuya historia gira alrededor de Simón Robles es... y su autor es... quien también escribió la Serpiente de Oro.",
            imageResId = null,
            options = listOf(
                "A) Los Cachorros - Mario Vargas Llosa.",
                "B) Los Heraldos Negros - César Vallejo.",
                "C) La Ciudad y los Perros - César Vallejo.",
                "D) Los Perros Hambrientos - Ciro Alegría.",
                "E) El Mundo es Ancho y Ajeno - Ciro Alegría."
            ),
            correctAnswer = "D) Los Perros Hambrientos - Ciro Alegría.",
            subject = "Literatura"
        ),
        // PERSONAL SOCIAL
        Question(
            text = "16) Etapa del desarrollo humano donde ocurre un rápido aumento de la talla y peso.",
            imageResId = null,
            options = listOf("A) Niñez.", "B) Infancia.", "C) Juventud.", "D) Adultez.", "E) Adolescencia."),
            correctAnswer = "E) Adolescencia.",
            subject = "Personal Social"
        ),
        // FORMACIÓN CIUDADANA Y CÍVICA
        Question(
            text = "17) De acuerdo con el Código Civil peruano de 1984, una de las siguientes no es una categoría del 'sujeto de derecho':",
            imageResId = null,
            options = listOf(
                "A) La persona natural.",
                "B) Las organizaciones de personas no inscritas.",
                "C) La persona jurídica.",
                "D) La persona natural viviente en el registro nacional OP.",
                "E) El concebido."
            ),
            correctAnswer = "E) El concebido.",
            subject = "Formación Ciudadana y Cívica"
        ),
        Question(
            text = "18) Tiene como función la dirección y la gestión de los servicios públicos y una de sus atribuciones es la de aprobar los decretos legislativos y los decretos de urgencia.",
            imageResId = null,
            options = listOf(
                "A) El Congreso de la República.",
                "B) La Presidencia de la República.",
                "C) El Tribunal Constitucional.",
                "D) El diario oficial 'El Peruano'.",
                "E) El Consejo de Ministros."
            ),
            correctAnswer = "E) El Consejo de Ministros.",
            subject = "Formación Ciudadana y Cívica"
        ),
        // HISTORIA DEL PERÚ
        Question(
            text = "19) El......es de estructura piramidal, con plataformas que configuran una estructura......de 180m de este a oeste, 140m de norte a sur y 15 m de alto.",
            imageResId = null,
            options = listOf(
                "A) WILLKAKALASAYA- chancay",
                "B) CHANCAY - pampa koami",
                "C) COLLASUYO - trapezoidal",
                "D) ANANSAYA - triangular",
                "E) AKAPAÑA - rectangular"
            ),
            correctAnswer = "B) CHANCAY - pampa koami", // ⚠️ VERIFICAR: ver nota superior, sin resaltado visible
            subject = "Historia del Perú"
        ),
        Question(
            text = "20) El último Virrey del Perú fue:",
            imageResId = null,
            options = listOf(
                "A) Tomás de Torrejón.",
                "B) Baltazar de Cueva.",
                "C) Joaquín de la Pezuela.",
                "D) José de la Serna.",
                "E) Antonio Elguera."
            ),
            correctAnswer = "D) José de la Serna.",
            subject = "Historia del Perú"
        ),
        // GEOGRAFÍA
        Question(
            text = "21) La rarefacción se desarrolla en el ecosistema que se encuentra ubicado entre los 4000 y los 4800 m.s.n.m., región de grandes alturas que se denomina:",
            imageResId = null,
            options = listOf("A) Puna.", "B) Suni.", "C) Quechua.", "D) Rupa Rupa.", "E) Janca."),
            correctAnswer = "A) Puna.",
            subject = "Geografía"
        ),
        Question(
            text = "22) El clima: \"Templado seco, considerado el mejor clima del Perú, por la sequedad del aire\", corresponde al piso altitudinal:",
            imageResId = null,
            options = listOf("A) Yunga.", "B) Quechua.", "C) Suni.", "D) Rupa Rupa.", "E) Chala."),
            correctAnswer = "B) Quechua.",
            subject = "Geografía"
        ),
        // FILOSOFÍA Y PSICOLOGÍA
        Question(
            text = "23) De las varias actividades que realiza el hombre obtiene bienes que precisa para satisfacer sus necesidades, que son denominados de:",
            imageResId = null,
            options = listOf("A) Distribución.", "B) Consumo.", "C) Producción.", "D) Inversión.", "E) Circulación"),
            correctAnswer = "B) Consumo.",
            subject = "Filosofía y Psicología"
        ),
        // ECONOMÍA
        Question(
            text = "24) Se considera que un mercado es oligopolio cuando:",
            imageResId = null,
            options = listOf(
                "A) Pocos ofertantes.",
                "B) Pocos Compradores",
                "C) Un solo vendedor",
                "D) Un solo comprador.",
                "E) Numerosos productos"
            ),
            correctAnswer = "A) Pocos ofertantes.",
            subject = "Economía"
        ),
        Question(
            text = "25) El índice de precios al consumidor (IPC), tiene como finalidad:",
            imageResId = null,
            options = listOf(
                "A) Medir el consumo de las familias.",
                "B) Indicar la variación de precios periodo a periodo.",
                "C) Medir el costo de adquisiciones de productos.",
                "D) Aumentar los salarios.",
                "E) Medir los cambios de costo de vida."
            ),
            correctAnswer = "A) Medir el consumo de las familias.",
            subject = "Economía"
        ),
        Question(
            text = "26) Las inversiones extranjeras en el Perú, en los últimos 40 años, estuvieron localizadas fundamentalmente en el sector",
            imageResId = null,
            options = listOf("A) Pesquería.", "B) Agricultura.", "C) Minería.", "D) Industria.", "E) Telecomunicaciones."),
            correctAnswer = "C) Minería.",
            subject = "Economía"
        ),
        // FÍSICA
        Question(
            text = "27) Del conjunto de vectores mostrados, halle el módulo del vector: R = D + 1/2 B - 2C - A " +
                    "[Gráfico: vectores A, B, C, D dibujados sobre una cuadrícula de 1m x 1m.]",
            imageResId = R.drawable.unaj27,
            options = listOf("A) 2 m", "B) 3 m", "C) 4 m", "D) 5 m", "E) 1 m"),
            correctAnswer = "A) 2 m",
            subject = "Física"
        ),
        Question(
            text = "28) Hallar la aceleración que adquiere el bloque debido a la fuerza F, si su peso es igual a 80 N. (g=10 m/s²) " +
                    "[Gráfico: bloque sobre superficie horizontal con fuerza F=100N aplicada a 37° sobre la horizontal, coeficiente de fricción \u03bc=0,4.]",
            imageResId = R.drawable.unaj28,
            options = listOf("A) 9 m/s²", "B) 10 m/s²", "C) 11 m/s²", "D) 12 m/s²", "E) 8 m/s²"),
            correctAnswer = "A) 9 m/s²",
            subject = "Física"
        ),
        Question(
            text = "29) Halle la densidad del bloque cúbico, sabiendo que se mantiene en equilibrio en la posición mostrada (P_aceite = 720 Kg/m³, P_agua = 1000 Kg/m³). " +
                    "[Gráfico: bloque cúbico parcialmente sumergido, con una capa de aceite de 3h sobre una capa de agua de 1h.]",
            imageResId = R.drawable.unaj29,
            options = listOf("A) 800 Kg/m³", "B) 760 Kg/m³", "C) 810 Kg/m³", "D) 840 Kg/m³", "E) 790 Kg/m³"),
            correctAnswer = "B) 760 Kg/m³",
            subject = "Física"
        ),
        Question(
            text = "30) Dos esferas conductoras muy pequeñas que poseen cargas de +16,5 uC y -8,5 uC se ponen en contacto, luego se separan hasta que su distancia entre ellas es 20 cm ¿cuál es la magnitud de la fuerza de interacción entre ellas? (K = 9x10\u2079 Nm\u00b2/C\u00b2)",
            imageResId = null,
            options = listOf("A) 2.7 N", "B) 3.6 N", "C) 2.4 N", "D) 9 N", "E) 1.8 N"),
            correctAnswer = "B) 3.6 N",
            subject = "Física"
        ),
        // QUÍMICA
        Question(
            text = "31) ¿Qué volumen en litros, ocuparán 800g de hidrógeno H2(g) a 27°C y 4,1 atmósferas? R = 0.082 (atm.L/mol.K)",
            imageResId = null,
            options = listOf("A) 2400", "B) 2100", "C) 2360", "D) 1600", "E) 1600"),
            correctAnswer = "C) 2360",
            subject = "Química"
        ),
        Question(
            text = "32) ¿Cuál de las siguientes configuraciones de iones monoatómicos es incorrecta?",
            imageResId = null,
            options = listOf(
                "A) 9F : 1s\u00b22s\u00b22p\u2076",
                "B) 23V\u00b3\u207a : [Ar]3d\u00b2",
                "C) 24Cr\u00b3\u207a : [Ar]3d\u2074",
                "D) 26Fe\u00b3\u207a : [Ar]3s\u00b93d\u2074",
                "E) 29Cu\u00b2\u207a : [Ar]4s\u20703d\u2079"
            ),
            correctAnswer = "B) 23V\u00b3\u207a : [Ar]3d\u00b2", // ⚠️ VERIFICAR: ver nota superior, opción D con notación dudosa del PDF
            subject = "Química"
        ),
        Question(
            text = "33) Efectúe el balance de la ecuación química siguiente y dé como respuesta el resultado de la relación E: Ag + HNO3 \u2192 AgNO3 + NO + H2O ; E = (Coef.oxidante) / (Coef.reductor)",
            imageResId = null,
            options = listOf("A) 2/3", "B) 4/3", "C) 3/2", "D) 5", "E) 3/4"),
            correctAnswer = "A) 2/3",
            subject = "Química"
        ),
        // BIOLOGÍA
        Question(
            text = "34) Los líquidos corporales contienen sustancias de desechos y excesos de agua, que son productos del metabolismo celular. Estas sustancias son eliminadas mediante:",
            imageResId = null,
            options = listOf(
                "A) Células endocrinas.",
                "B) Respiración celular.",
                "C) Células vasculares",
                "D) Células epidérmicas.",
                "E) Células excretoras u órganos excretorios."
            ),
            correctAnswer = "E) Células excretoras u órganos excretorios.",
            subject = "Biología"
        ),
        Question(
            text = "35) Es una célula primitiva que carece de núcleo y nucléolo, donde el material genético está libre en el citoplasma. Indique a qué célula corresponde:",
            imageResId = null,
            options = listOf("A) Células bacterianas.", "B) Hongos.", "C) Algas.", "D) Vegetales.", "E) Células eucariotas."),
            correctAnswer = "A) Células bacterianas.",
            subject = "Biología"
        ),
        Question(
            text = "36) Son las alteraciones del número total de cromosomas y pueden ser poliploidias o aneuploidias. En citogenética humana es conocida como:",
            imageResId = null,
            options = listOf(
                "A) Cromosomas homólogos.",
                "B) Cromosomas dominantes.",
                "C) Cromosomas recesivos.",
                "D) Alelos letales.",
                "E) Cariotipo anormal."
            ),
            correctAnswer = "E) Cariotipo anormal.",
            subject = "Biología"
        ),
        // HABILIDAD LÓGICO MATEMÁTICA
        Question(
            text = "37) Calcule el área de la región sombreada. " +
                    "[Gráfico: cuadrado ABCD con un rombo/círculo inscrito; se indica una medida de 4 en el centro de la figura.]",
            imageResId = R.drawable.unaj37,
            options = listOf("A) 3.(2\u03c0-1)", "B) 6(\u03c0-2)", "C) 4(\u03c0-2)", "D) \u03c0-4", "E) 2(\u03c0-4)"),
            correctAnswer = "C) 4(\u03c0-2)",
            subject = "Habilidad Lógica Matemática"
        ),
        Question(
            text = "38) Si la suma de dos números naturales es 1121, su cociente es 31 y el resto es el mayor posible; halle el dividendo.",
            imageResId = null,
            options = listOf("A) 1037", "B) 33", "C) 1090", "D) 1140", "E) 34"),
            correctAnswer = "B) 33", // ⚠️ VERIFICAR: "33" como dividendo luce inusual para este enunciado, revisar contra el original
            subject = "Habilidad Lógica Matemática"
        ),
        Question(
            text = "39) En un terreno rectangular de 90 metros de ancho se han colocado 80 estacas en todo su perímetro, si las estacas están distanciadas entre sí a cada 6 metros, ¿cuál era el largo del terreno?",
            imageResId = null,
            options = listOf("A) 152 m", "B) 148 m", "C) 150 m", "D) 120 m", "E) 154 m"),
            correctAnswer = "C) 150 m",
            subject = "Habilidad Lógica Matemática"
        ),
        Question(
            text = "40) Si: [x] = (x+1)/(x-1) y (x) = (x-1)/(x+1). Calcule: ([x]).",
            imageResId = null,
            options = listOf("A) x+1", "B) -x", "C) x-1", "D) (x+1)/(x-1)", "E) x"),
            correctAnswer = "C) x-1", // ⚠️ VERIFICAR: notación de la pregunta ambigua, ver nota superior
            subject = "Habilidad Lógica Matemática"
        ),
        Question(
            text = "41) Halle U+N+A+J, si: U*N*A*J es una pirámide de multiplicación (criptograma numérico). " +
                    "[Gráfico: pirámide/criptograma con las cifras U, N, A, J y resultados parciales distribuidos en filas triangulares; " +
                    "no se puede reconstruir la figura completa solo con el texto del PDF.]",
            imageResId = R.drawable.unaj41,
            options = listOf("A) 17", "B) 25", "C) 18", "D) 24", "E) 16"),
            correctAnswer = "B) 25",
            subject = "Habilidad Lógica Matemática"
        ),
        Question(
            text = "42) Hace 10 años tenía la mitad de la edad que tendrá dentro de 8 años. ¿Dentro de cuántos años tendrá el doble de la edad que tuvo hace 8 años?",
            imageResId = null,
            options = listOf("A) 10 años", "B) 13 años", "C) 12 años", "D) 14 años", "E) 11 años"),
            correctAnswer = "C) 12 años",
            subject = "Habilidad Lógica Matemática"
        ),
        Question(
            text = "43) Según el gráfico, ¿qué hora es exactamente? " +
                    "[Gráfico: reloj analógico con las manecillas en una posición específica.]",
            imageResId = R.drawable.unaj43,
            options = listOf(
                "A) 7h 21 3/11 min",
                "B) 7h 21 5/11 min",
                "C) 7h 21 7/11 min",
                "D) 7h 21 9/11 min",
                "E) 7h 21 13/11 min"
            ),
            correctAnswer = "B) 7h 21 5/11 min", // ⚠️ VERIFICAR: opciones tapadas por marca de agua en el PDF, ver nota superior
            subject = "Habilidad Lógica Matemática"
        ),
        Question(
            text = "44) Enrique gasta 1/3 de su sueldo en alimentos, 1/4 del resto en pasajes y 3/7 del nuevo resto en vestimenta; si aún le quedan S/. 180, ¿cuánto gastó?",
            imageResId = null,
            options = listOf("A) 470", "B) 450", "C) 320", "D) 420", "E) 510"),
            correctAnswer = "B) 450",
            subject = "Habilidad Lógica Matemática"
        ),
        Question(
            text = "45) Tres motores trabajando durante 15 días a razón de 10 horas diarias consumen en total 25 galones de petróleo, ¿cuántas horas diarias menos deben funcionar los motores, sabiendo que se utilizan 5 motores durante 32 días y solo se dispone de 16 galones de petróleo?",
            imageResId = null,
            options = listOf("A) 8.2 h", "B) 8,1 h", "C) 8.5 h", "D) 8.4 h", "E) 8.3 h"),
            correctAnswer = "A) 8.2 h",
            subject = "Habilidad Lógica Matemática"
        ),
        Question(
            text = "46) Indique el término que continúa en la siguiente sucesión: 1/12 ; 0,25 ; 2\u207b\u00b9 ; 5/6 ; 1 1/4 ; ?",
            imageResId = null,
            options = listOf("A) 1.75", "B) 1.80", "C) 1.65", "D) 1.50", "E) 1.70"),
            correctAnswer = "A) 1.75",
            subject = "Habilidad Lógica Matemática"
        ),
        Question(
            text = "47) Determine la cantidad de triángulos que hay en la figura " +
                    "[Gráfico: estrella de ocho puntas formada por dos cuadrados superpuestos y rotados, con líneas adicionales trazadas a mano dentro de la figura.]",
            imageResId = null,
            options = listOf("A) 30", "B) 32", "C) 34", "D) 40", "E) 28"),
            correctAnswer = "B) 32",
            subject = "Habilidad Lógica Matemática"
        ),
        Question(
            text = "48) ¿De cuántas maneras diferentes se pueden sentar 10 personas en una mesa redonda de 6 asientos, si 4 están en espera?",
            imageResId = null,
            options = listOf("A) 12000", "B) 25200", "C) 210", "D) 120", "E) 2520"),
            correctAnswer = "B) 25200",
            subject = "Habilidad Lógica Matemática"
        ),
        // HABILIDAD VERBAL — Texto 01
        Question(
            text = "49) [Texto 01 — Mitología griega, sobre el Destino y las Parcas] ¿Cuál es la función principal de las Parcas?",
            imageResId = null,
            options = listOf(
                "A) Elaborar tejidos de diferentes colores y de distintas cualidades.",
                "B) Ejecutar las diversas órdenes dadas por el dios Destino.",
                "C) Tejer o hilar constantemente a la luz de una débil lámpara.",
                "D) Evitar que las decisiones del dios Destino alcancen a los dioses.",
                "E) Inspeccionar el trabajo de hilado que desarrolla el dios Destino."
            ),
            correctAnswer = "B) Ejecutar las diversas órdenes dadas por el dios Destino.",
            subject = "Habilidad Verbal"
        ),
        Question(
            text = "50) [Texto 01] De acuerdo al contenido del texto;",
            imageResId = null,
            options = listOf(
                "A) El dios Destino perdió la visión por malvado.",
                "B) El destino de los hombres está definido por un Dios.",
                "C) Los hombres pueden rebelarse ante la decisión divina.",
                "D) Todos los hombres cumplen la función de las Parcas.",
                "E) Las tres Parcas son hijas del dios Destino."
            ),
            correctAnswer = "B) El destino de los hombres está definido por un Dios.",
            subject = "Habilidad Verbal"
        ),
        // HABILIDAD VERBAL — Texto 02
        Question(
            text = "51) [Texto 02 — sobre la lucha por la existencia y la ayuda mutua/simbiosis] De acuerdo al contenido del texto la ayuda mutua es:",
            imageResId = null,
            options = listOf(
                "A) Lo contrario de la lucha por la existencia.",
                "B) Una forma de lucha individual por la existencia.",
                "C) Una excepción de la lucha por la existencia.",
                "D) Una de las formas de la lucha por la existencia.",
                "E) La superación de la lucha por la existencia."
            ),
            correctAnswer = "C) Una excepción de la lucha por la existencia.",
            subject = "Habilidad Verbal"
        ),
        Question(
            text = "52) [Texto 02] Según el texto, la asociación de la actinia y el ermitaño:",
            imageResId = null,
            options = listOf(
                "A) Muestra que es mejor la cooperación que la lucha.",
                "B) Muestra que la lucha por la existencia es ficticia.",
                "C) Refuta la idea de la lucha por la existencia",
                "D) Es un ejemplo notable de simbiosis.",
                "E) Demuestra que la lucha por la existencia no es instintiva."
            ),
            correctAnswer = "D) Es un ejemplo notable de simbiosis.",
            subject = "Habilidad Verbal"
        ),
        Question(
            text = "53) Sinónimo de ABDICAR",
            imageResId = null,
            options = listOf("A) Imputar", "B) Renunciar", "C) Abolir", "D) Condenar", "E) Asumir"),
            correctAnswer = "B) Renunciar",
            subject = "Habilidad Verbal"
        ),
        Question(
            text = "54) Sinónimo de CUCHITRIL",
            imageResId = null,
            options = listOf("A) Alcurnia", "B) Olímpico", "C) Vernáculo", "D) Pocilga", "E) Alcázar"),
            correctAnswer = "D) Pocilga",
            subject = "Habilidad Verbal"
        ),
        Question(
            text = "55) Antónimo de LOZANO",
            imageResId = null,
            options = listOf("A) Árido", "B) Desértico", "C) Vital", "D) Dúctil", "E) Marchito"),
            correctAnswer = "E) Marchito",
            subject = "Habilidad Verbal"
        ),
        Question(
            text = "56) Antónimo de EVALUAR",
            imageResId = null,
            options = listOf("A) Debelar", "B) Amontonarse", "C) Desestimar", "D) Locuaz", "E) Festinar"),
            correctAnswer = "C) Desestimar",
            subject = "Habilidad Verbal"
        ),
        Question(
            text = "57) Complete: No es prudente el que no se...nunca, sino el que sabe...sus errores.",
            imageResId = null,
            options = listOf(
                "A) Olvida-olvidar",
                "B) Avergüenza - avergonzarse de",
                "C) Equivoca – corregir",
                "D) Mide - limitar",
                "E) Controla - superar"
            ),
            correctAnswer = "C) Equivoca – corregir",
            subject = "Habilidad Verbal"
        ),
        Question(
            text = "58) PLAN DE REDACCIÓN — LAS NEURONAS. I. El médico Santiago Ramón y Cajal descubre la neurona. II. Adicionalmente, plantea que las neuronas actúan de manera similar a un sistema electrónico. III. Es recompensado con el premio Nobel por todo lo descubierto y sustentado. IV. Sostiene que el sistema nervioso está constituido por tales unidades.",
            imageResId = null,
            options = listOf(
                "A) I, IV, II, III",
                "B) I, II, III, IV",
                "C) I, IV, III, II",
                "D) II, III, I, IV",
                "E) I, III, II, IV"
            ),
            correctAnswer = "A) I, IV, II, III",
            subject = "Habilidad Verbal"
        ),
        Question(
            text = "59) Analogía ONTO : SER ::",
            imageResId = null,
            options = listOf(
                "A) Psique : ánimo",
                "B) Onoma : voz",
                "C) Oniro : sueño",
                "D) Lingüe : palabra",
                "E) Gnomo : saber"
            ),
            correctAnswer = "C) Oniro : sueño",
            subject = "Habilidad Verbal"
        ),
        Question(
            text = "60) Término excluido de: BUFIDO",
            imageResId = null,
            options = listOf("A) Rugido", "B) Exclamación", "C) Balido", "D) Ululato", "E) Relincho"),
            correctAnswer = "D) Ululato",
            subject = "Habilidad Verbal"
        ),
    )

    private var currentQuestionIndex = 0
    private var correctAnswers = 0
    private var incorrectAnswers = 0

    // Conteo de aciertos por asignatura — esto es lo que la pantalla de resultados necesita
    // para calcular el puntaje ponderado oficial (obtenerPonderacionOficial).
    private val correctasPorAsignatura = HashMap<String, Int>()

    // Este examen de la UNAJ es único (no tiene variantes por área como INGENIERIAS/BIOMEDICAS/SOCIALES
    // de la UNA-Puno), pero se conserva el extra por si más adelante se agregan otros simulacros UNAJ.
    private var areaSeleccionada: String = "UNAJ"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_simulacrounaj_preguntas)

        areaSeleccionada = intent.getStringExtra("AREA_UNAJ") ?: "UNAJ"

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
// Recuerda que "imageResId" es nullable (Int?), así que Question.kt debe declararlo como
// `val imageResId: Int? = null` para que este archivo compile.