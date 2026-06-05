package com.progra_movil.a01_jetpackcompose

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue  // <--- ¡Esta es la que te falta!
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import com.progra_movil.a01_jetpackcompose.ui.theme._01_JetPackComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
//            Saludar("                Matt")
            MensajeAlerta()
        }
    }
}

@Composable
fun MensajeAlerta()
{
    val contexto = LocalContext.current;
   Column() {
       Text(text = "espacios")
       Text(text = "espacios")

       Button(onClick = {
           Toast.makeText(contexto,"Buenas soy un toast en Compose", Toast.LENGTH_LONG).show()
       })
       {
           Text(text = "Aprietame soy un botón")
       }
   }
}

//@Composable
//fun Saludar(nombre: String){
//    Row() {
//
//    }
//    val contexto = LocalContext.current;
//    Button(onClick = {
//        Toast.makeText(contexto,"Buenas soy un toast en Compose", Toast.LENGTH_LONG).show()
//    })
//    {
//        Text(text = "Aprietame soy un botón")
//    }
//}