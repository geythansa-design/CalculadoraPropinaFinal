package com.example.calculadorapropina

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

//App de propinas
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            CalculadoraPropina()
        }
    }
}

@Composable
fun CalculadoraPropina() {
    var monto by remember { mutableStateOf("") }
    var porcentaje by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Calculadora de Propina")

        Spacer(modifier = Modifier.height(20.dp))

        //TextFields y botón agregados
        TextField(
            value = monto,
            onValueChange = { monto = it },
            label = { Text("Monto de la cuenta") }
        )

        Spacer(modifier = Modifier.height(12.dp))

        TextField(
            value = porcentaje,
            onValueChange = { porcentaje = it },
            label = { Text("Porcentaje de propina") }
        )
//Calculo de propina implementado
        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {
            val cuenta = monto.toDoubleOrNull()
            val propina = porcentaje.toDoubleOrNull()

            resultado = if (cuenta != null && propina != null) {
                val totalPropina = cuenta * propina / 100
                val totalPagar = cuenta + totalPropina
                "Propina: $${"%.2f".format(totalPropina)}\nTotal a pagar: $${"%.2f".format(totalPagar)}"
            } else {
                "Ingrese valores válidos"
            }
        }) {
            Text("Calcular")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(text = resultado)

        }
    }