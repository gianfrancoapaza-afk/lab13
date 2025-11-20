package com.example.lab13.ui.lab13

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun LabMenu(onSelect: (Int)->Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Laboratorio 13 - Animaciones", style = MaterialTheme.typography.titleLarge)
        Button(onClick = { onSelect(1) }) { Text("Ejercicio 1 - AnimatedVisibility") }
        Button(onClick = { onSelect(2) }) { Text("Ejercicio 2 - AnimateColor") }
        Button(onClick = { onSelect(3) }) { Text("Ejercicio 3 - Size/Position") }
        Button(onClick = { onSelect(4) }) { Text("Ejercicio 4 - AnimatedContent") }
        Button(onClick = { onSelect(5) }) { Text("Ejercicio Final - Combinadas") }
    }
}
