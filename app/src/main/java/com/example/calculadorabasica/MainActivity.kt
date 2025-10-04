package com.example.calculadorabasica

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CalculadoraSimple()
        }
    }
}

@Composable
fun CalculadoraSimple() {
    var numero1 by remember { mutableStateOf("") }
    var numero2 by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf<String>("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Campo 1
        OutlinedTextField(
            value = numero1,
            onValueChange = { numero1 = it },
            label = { Text("Número 1") },
            modifier = Modifier.fillMaxWidth()
        )

        // Campo 2
        OutlinedTextField(
            value = numero2,
            onValueChange = { numero2 = it },
            label = { Text("Número 2") },
            modifier = Modifier.fillMaxWidth()
        )

        // Fila de botones de operaciones
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Button(
                onClick = {
                    val n1 = numero1.toDoubleOrNull() ?: 0.0
                    val n2 = numero2.toDoubleOrNull() ?: 0.0
                    resultado = (n1 + n2).toString()
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("+")
            }

            Button(
                onClick = {
                    val n1 = numero1.toDoubleOrNull() ?: 0.0
                    val n2 = numero2.toDoubleOrNull() ?: 0.0
                    resultado = (n1 - n2).toString()
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("-")
            }

            Button(
                onClick = {
                    val n1 = numero1.toDoubleOrNull() ?: 0.0
                    val n2 = numero2.toDoubleOrNull() ?: 0.0
                    resultado = (n1 * n2).toString()
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("×")
            }

            Button(
                onClick = {
                    val n1 = numero1.toDoubleOrNull() ?: 0.0
                    val n2 = numero2.toDoubleOrNull()
                    resultado = if (n2 != null && n2 != 0.0) {
                        (n1 / n2).toString()
                    } else {
                        "Error (÷0)"
                    }
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("÷")
            }
        }

        // Mostrar resultado
        Text(
            text = "Resultado: $resultado",
            fontSize = 24.sp
        )
    }
}
