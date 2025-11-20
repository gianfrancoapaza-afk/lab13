package com.example.lab13.ui.lab13

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun Exercise3_SizePosition(onBack: () -> Unit) {

    var moved by remember { mutableStateOf(false) }

    // Tamaño animado
    val animatedSize by animateDpAsState(
        targetValue = if (moved) 180.dp else 100.dp,
        animationSpec = tween(500),
        label = "sizeAnim"
    )

    // Posición animada (offset)
    val animatedOffset by animateDpAsState(
        targetValue = if (moved) 120.dp else 0.dp,
        animationSpec = tween(500),
        label = "offsetAnim"
    )

    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = { moved = !moved }) {
                Text("Mover / Cambiar tamaño")
            }
            Button(onClick = onBack) {
                Text("Volver")
            }
        }

        Box(
            modifier = Modifier
                .offset(x = animatedOffset, y = animatedOffset)      // posición
                .size(animatedSize)                                 // tamaño
                .background(Color(0xFFD81B60))                      // color
        )
    }
}
