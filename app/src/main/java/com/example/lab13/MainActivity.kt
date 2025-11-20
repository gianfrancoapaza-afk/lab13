package com.example.lab13

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import com.example.lab13.ui.lab13.LabMenu
import com.example.lab13.ui.lab13.Exercise1_AnimatedVisibility
import com.example.lab13.ui.lab13.Exercise2_AnimateColor
import com.example.lab13.ui.lab13.Exercise3_SizePosition
import com.example.lab13.ui.lab13.Exercise4_AnimatedContent
import com.example.lab13.ui.lab13.ExerciseFinal_Combined
import androidx.compose.material3.MaterialTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                var screen by remember { mutableStateOf(0) } // 0 = menu
                when(screen) {
                    0 -> LabMenu(onSelect = { screen = it })
                    1 -> Exercise1_AnimatedVisibility(onBack = { screen = 0 })
                    2 -> Exercise2_AnimateColor(onBack = { screen = 0 })
                    3 -> Exercise3_SizePosition(onBack = { screen = 0 })
                    4 -> Exercise4_AnimatedContent(onBack = { screen = 0 })
                    5 -> ExerciseFinal_Combined(onBack = { screen = 0 })
                }
            }
        }
    }
}
