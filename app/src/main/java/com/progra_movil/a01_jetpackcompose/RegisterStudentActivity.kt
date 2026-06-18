package com.progra_movil.a01_jetpackcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class RegisterStudentActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background
            ) {
                RegistrationForm()
            }
        }
    }
}

@Composable
fun RegistrationForm() {
    var studentName by remember { mutableStateOf("") }
    var studentId by remember { mutableStateOf("") }
    var career by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .safeDrawingPadding()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(text = "Registro de Estudiante", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            value = studentName,
            onValueChange = { studentName = it },
            label = { Text("Nombre del Estudiante") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = studentId,
            onValueChange = { studentId = it },
            label = { Text("Matrícula / ID") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = career,
            onValueChange = { career = it },
            label = { Text("Carrera") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = { /* Lógica para guardar */ },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Registrar Estudiante")
        }
    }
}
