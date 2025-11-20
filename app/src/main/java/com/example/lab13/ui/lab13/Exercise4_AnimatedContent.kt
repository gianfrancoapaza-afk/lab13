package com.example.lab13.ui.lab13

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

enum class ScreenState { Loading, Content, Error }

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun Exercise4_AnimatedContent(onBack: () -> Unit) {
    var state by remember { mutableStateOf(ScreenState.Loading) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = { state = ScreenState.Loading }) { Text("Cargando") }
            Button(onClick = { state = ScreenState.Content }) { Text("Contenido") }
            Button(onClick = { state = ScreenState.Error }) { Text("Error") }
            Button(onClick = onBack) { Text("Volver") }
        }

        Box(modifier = Modifier.fillMaxWidth().height(220.dp), contentAlignment = Alignment.Center) {
            AnimatedContent(
                targetState = state,
                transitionSpec = {
                    // Crossfade-like with custom timing: new fades in while old fades out
                    fadeIn(animationSpec = tween(350)) with fadeOut(animationSpec = tween(250))
                }
            ) { target ->
                when (target) {
                    ScreenState.Loading -> {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("🔄  Cargando...", modifier = Modifier.padding(8.dp))
                        }
                    }
                    ScreenState.Content -> {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("✅ Contenido cargado correctamente", modifier = Modifier.padding(8.dp))
                            Text("Aquí iría la información principal", modifier = Modifier.padding(4.dp))
                        }
                    }
                    ScreenState.Error -> {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("❌ Ocurrió un error", modifier = Modifier.padding(8.dp))
                            Text("Intenta de nuevo más tarde", modifier = Modifier.padding(4.dp))
                        }
                    }
                }
            }
        }
    }
}
