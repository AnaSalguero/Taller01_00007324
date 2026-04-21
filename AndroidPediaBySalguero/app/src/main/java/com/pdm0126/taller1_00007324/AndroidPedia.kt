package com.pdm0126.taller1_00007324

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.pdm0126.taller1_00007324.ui.theme.AndroidPediaBySalgueroTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.pdm0126.taller1_00007324.R
import java.text.NumberFormat
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
data class Pregunta(
    val id: Int,
    val pregunta: String,
    val opciones: List<String>,
    val respuesta: String,
    val datoCurioso: String
)

val preguntaQuiz = listOf(
    Pregunta(
        id=1,
        pregunta = "¿Quién creó el logo de Android?",
        opciones = listOf(
            "Andy Rubin",
            "Irina Blok",
            "Steve Jobs",
            "Bill Gates"
        ),
        respuesta = "Irina Blok",
        datoCurioso = "Está inspirado en los símbolos de baños públicos"
    ),
    Pregunta(
        id=2,
        pregunta = "¿En qué año comenzó el desarrollo de Android?",
        opciones = listOf(
            "2001",
            "2005",
            "2008",
            "2003"
        ),
        respuesta = "2003",
        datoCurioso = "En un inicio estaba pensado para cámaras digitales"
    ),
    Pregunta(
        id=3,
        pregunta = "¿Qué característica hacía distintivo al HTC Dream?",
        opciones = listOf(
            "Solo tenía teclado virtual",
            "Tenía pantalla pequeña",
            "Tenía pantalla tactil y teclado físico deslizable",
            "No tenía acceso a internet"
        ),
        respuesta = "Tenía pantalla tactil y teclado físico deslizable",
        datoCurioso = "El HTC Dream marcó el inicio del ecosistema Android"
    )
)

@Composable
fun androidPedia(modifier:Modifier = Modifier){
    var pantalla by rememberSaveable { mutableStateOf("inicio") }
    var puntaje by rememberSaveable { mutableStateOf(0) }
    when (pantalla) {

        "inicio" -> inicio(
            empezarQuiz = { pantalla = "quiz" }
        )

        "quiz" -> quiz(
            terminarQuiz = { resultado ->
                puntaje = resultado
                pantalla = "resultado"
            }
        )

        "resultado" -> resultadoFinal(
            puntaje = puntaje,
            reiniciar = {
                pantalla = "quiz"
                puntaje = 0
            }
        )
    }
}

@Composable
fun inicio(modifier:Modifier = Modifier, empezarQuiz: () -> Unit) {
    Column(modifier=modifier.fillMaxSize().
            verticalScroll(rememberScrollState()))
    {
        topBar()
        Column(
            modifier = modifier.fillMaxWidth().fillMaxHeight()
                .padding(horizontal = 20.dp),

            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            Text(
                text = stringResource(R.string.subtitulo),
                modifier = Modifier
                    .padding(bottom = 16.dp, top = 16.dp)
                    .align(alignment = Alignment.Start)
            )
            Text(
                text = stringResource(R.string.nombre),
                modifier = Modifier
                    .padding(bottom = 5.dp, top = 16.dp)
                    .align(alignment = Alignment.Start)
            )
            Text(
                text = stringResource(R.string.carnet),
                modifier = Modifier
                    .padding(bottom = 20.dp)
                    .align(alignment = Alignment.Start)
            )
            Column(
                modifier = Modifier.fillMaxSize().padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Button(
                    onClick = {
                        empezarQuiz()
                    }
                ) {
                    Text(text = "Comenzar quiz")
                }
            }
        }
    }
}

@Composable
fun quiz(modifier: Modifier= Modifier,terminarQuiz: (Int) -> Unit) {

    var indiceActual by rememberSaveable { mutableStateOf(0)}
    val preguntaActual=preguntaQuiz[indiceActual]
    var opcionSeleccionada by rememberSaveable {mutableStateOf<String?>(null)}
    var puntaje by rememberSaveable {mutableStateOf(0)}

    //esto nos permitira manejar el onclick del boton
    fun siguientePregunta() {
        if (indiceActual == 2) {
            terminarQuiz(puntaje)
        } else {
            indiceActual++
            opcionSeleccionada = null
        }
    }

    Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())){
        topBar()

        Column(
            modifier = Modifier.fillMaxSize().padding(15.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ){
            Text("Pregunta " + (indiceActual+1) + " de 3")

            Spacer(modifier = Modifier.height(24.dp))
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = preguntaActual.pregunta)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            preguntaActual.opciones.forEach { opcion ->
                val colorBoton = when {
                    opcionSeleccionada == null -> Color.Gray
                    opcion == preguntaActual.respuesta -> Color.Green
                    opcion == opcionSeleccionada -> Color.Red
                    else -> Color.Gray
                }
                Button(
                    onClick = {
                        if (opcionSeleccionada == null) {
                            opcionSeleccionada = opcion
                            if (opcion == preguntaActual.respuesta) {
                                puntaje++
                            }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = colorBoton),
                    modifier = Modifier.fillMaxWidth()
                ){
                    Text(opcion)
                }
            }

            Spacer(modifier = Modifier.height(15.dp))

            Text("Puntaje $puntaje de 3")

            Spacer(modifier = Modifier.height(15.dp))

            if (opcionSeleccionada != null) {

                Text("Dato curioso: " + preguntaActual.datoCurioso)
                Spacer(modifier = Modifier.height(15.dp))
                Button(
                    onClick = {
                        siguientePregunta()
                    }
                ) {
                    if(indiceActual==2){
                        Text("Ver resultado")
                    }else{
                        Text("Siguiente")
                    }
                }
            }
        }
    }
}


@Composable
fun resultadoFinal(modifier:Modifier = Modifier,puntaje: Int,reiniciar: () -> Unit){
    Column(modifier = modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        topBar()
        Column(
            modifier = modifier.fillMaxWidth().fillMaxHeight()
                .padding(horizontal = 20.dp),

            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            val mensaje = when (puntaje) {
                3 -> "Lo hiciste super"
                2 -> "Vas muy bien"
                1, 0 -> "Hay que mejorar"
                else -> "Resultado inválido"
            }
            Text(
                mensaje,
                modifier = Modifier
                    .padding(bottom = 16.dp, top = 16.dp)
                    .align(alignment = Alignment.CenterHorizontally)
            )
            Text(
                text = "Obtuviste $puntaje de 3",
                modifier = Modifier
                    .padding(bottom = 16.dp, top = 16.dp)
                    .align(alignment = Alignment.CenterHorizontally)
            )
            Button(
                onClick = {
                    reiniciar()
                }
            ) {
                Text(text = "Reiniciar quiz")
            }
        }
    }
}

@Composable
fun topBar(modifier:Modifier = Modifier){
    Column(
        modifier = modifier.fillMaxWidth().height(100.dp)
            .padding(horizontal = 20.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = stringResource(R.string.app_name),
            modifier = Modifier
                .padding(bottom = 20.dp, top = 35.dp)
                .align(alignment = Alignment.CenterHorizontally)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun AndroidPediaPreview() {
    AndroidPediaBySalgueroTheme {
        androidPedia()
    }
}