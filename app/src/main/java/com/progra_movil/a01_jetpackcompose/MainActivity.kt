package com.progra_movil.a01_jetpackcompose

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background
            ) {
                Column(
                    modifier = Modifier
                        .safeDrawingPadding()
                        .padding(16.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    val context = LocalContext.current
                    primeraFuncion()
                    greetings()
                    Formulario()
                    
                    Button(
                        onClick = {
                            val intent = Intent(context, RegisterStudentActivity::class.java)
                            context.startActivity(intent)
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Ir a Registro de Estudiante")
                    }
                }
            }
        }
    }
}

@Composable
fun primeraFuncion() {
    Text(text = "Esta es la primera función", style = MaterialTheme.typography.headlineSmall)
}

@Composable
fun greetings() {
    Text(text = "Hello World", style = MaterialTheme.typography.bodyLarge)
}

@Composable
fun Formulario() {
    var nombre by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var genero by remember { mutableStateOf("Masculino") }
    var aceptoTerminos by remember { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(text = "Registro de Usuario", style = MaterialTheme.typography.titleLarge)

        // Filled TextField
        TextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre Completo (Filled)") },
            modifier = Modifier.fillMaxWidth()
        )

        // Outlined TextField
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Correo Electrónico (Outlined)") },
            modifier = Modifier.fillMaxWidth()
        )

        Text(text = "Género:")
        Row(verticalAlignment = Alignment.CenterVertically) {
            RadioButton(
                selected = genero == "Masculino",
                onClick = { genero = "Masculino" }
            )
            Text(text = "Masculino")
            Spacer(modifier = Modifier.width(16.dp))
            RadioButton(
                selected = genero == "Femenino",
                onClick = { genero = "Femenino" }
            )
            Text(text = "Femenino")
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = aceptoTerminos,
                onCheckedChange = { aceptoTerminos = it }
            )
            Text(text = "Acepto los términos y condiciones")
        }

        Button(
            onClick = { /* Acción de guardar */ },
            modifier = Modifier.align(Alignment.End)
        ) {
            Text("Guardar")
        }
    }
}
