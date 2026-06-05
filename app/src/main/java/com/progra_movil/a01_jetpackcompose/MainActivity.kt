package com.progra_movil.a01_jetpackcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.progra_movil.a01_jetpackcompose.ui.theme._01_JetPackComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Saludar("                Matt")
        }
    }
}

@Composable
fun Saludar(nombre: String){
    Column() {
        Text(text = nombre)
        Text(text = "")
        Text(text = "Mensaje #2")
        Button(onClick = {}) {
            Text(text = "Hola Mundo")
        }
    }
}