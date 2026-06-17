package com.progra_movil.a01_jetpackcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ListItemDefaults.containerColor
import androidx.compose.material3.ListItemDefaults.contentColor
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MonotonicFrameClock
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onVisibilityChangedNode
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
//            saludos()
            Contador()
        }
    }
}

@Composable
fun Contador() {
    var contador by remember { mutableStateOf(0) }
    Column(Modifier
        .safeDrawingPadding()
        .fillMaxWidth() .fillMaxHeight()
        , horizontalAlignment = Alignment.CenterHorizontally
        , verticalArrangement = Arrangement.Center
    )
    {
        Text("Contador: $contador ")
        Button(onClick = {contador++},
            Modifier .padding(16.dp),
            contentPadding = PaddingValues(horizontal = 30.dp, vertical = 30.dp)
        ){ Text("Incrementar contador +1:") }
    }
}

@Composable
fun preguntarNombre()
{
    Column(Modifier
        .safeDrawingPadding()
//        .background(Color.Black)
        .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    )
    {
        Text(text = "Ingresa tu nombre:")

        TextField(value = "", onValueChange = {}, Modifier )

        Button(onClick = {}, Modifier
            .padding(16.dp) ,
            colors = ButtonDefaults.buttonColors(
            containerColor = Color.Black,       // Cambia el fondo (ej: Rojo)
            contentColor = Color.White        // Cambia el color del texto/iconos internos (ej: Blanco)
             )
        )
        {
            Text(text = "Soy un Botón")
        }
    }
}


