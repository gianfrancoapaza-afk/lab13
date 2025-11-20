package com.example.lab13.ui.lab13

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.abs

@Composable
fun ExerciseFinal_Combined(onBack: () -> Unit) {

    var playing by remember { mutableStateOf(true) }
    var hit by remember { mutableStateOf(false) }
    var score by remember { mutableStateOf(0) }

    val scope = rememberCoroutineScope()
    val density = LocalDensity.current

    // jugador
    val playerSize = 50.dp
    val jumpAnim = remember { Animatable(0f) }  // <-- ARREGLADO: usar Float, no Dp

    // enemigo
    val enemyX = remember { Animatable(800f) }

    // movimiento del enemigo
    LaunchedEffect(playing) {
        while (playing) {
            enemyX.snapTo(800f)
            enemyX.animateTo(
                targetValue = -200f,
                animationSpec = tween(2000, easing = LinearEasing)
            )
        }
    }

    // colisiones
    LaunchedEffect(playing, enemyX.value, jumpAnim.value) {

        if (!playing) return@LaunchedEffect

        val playerXpx = with(density) { 40.dp.toPx() }
        val playerWidthPx = with(density) { playerSize.toPx() }
        val playerYpx = jumpAnim.value

        val dist = abs(enemyX.value - playerXpx)

        if (dist < (playerWidthPx + 30) && playerYpx < 30f) {
            hit = true
            score = (score - 1).coerceAtLeast(0)
            scope.launch {
                delay(350)
                hit = false
            }
        } else if (enemyX.value < -150f) {
            score += 1
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0F0F0F)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {

        Text("Score: $score", color = Color.White, modifier = Modifier.padding(16.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(16.dp),
            contentAlignment = Alignment.BottomStart
        ) {

            // jugador
            Box(
                Modifier
                    .offset(
                        x = 40.dp,
                        y = (-jumpAnim.value).dp   // <-- convertir px -> dp
                    )
                    .size(playerSize)
                    .background(
                        if (hit) Color.Red else Color.Cyan,
                        RoundedCornerShape(10.dp)
                    )
                    .clickable {
                        if (playing && jumpAnim.value == 0f) {
                            scope.launch {
                                // subir
                                jumpAnim.animateTo(
                                    with(density) { 140.dp.toPx() },
                                    tween(300, easing = FastOutSlowInEasing)
                                )
                                // bajar
                                jumpAnim.animateTo(
                                    0f,
                                    tween(300, easing = FastOutSlowInEasing)
                                )
                            }
                        }
                    }
            )

            // enemigo
            Box(
                Modifier
                    .offset(x = enemyX.value.dp, y = 0.dp)
                    .size(45.dp)
                    .background(Color.Magenta, RoundedCornerShape(6.dp))
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = { playing = !playing }) {
                Text(if (playing) "Pausar" else "Reanudar")
            }
            Button(onClick = {
                score = 0
                playing = true
                scope.launch {
                    enemyX.snapTo(800f)
                    jumpAnim.snapTo(0f)
                }
            }) { Text("Reiniciar") }

            Button(onClick = onBack) { Text("Volver") }
        }
    }
}
