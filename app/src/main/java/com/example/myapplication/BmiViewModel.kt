package com.example.myapplication

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class BmiViewModel : ViewModel() {
    var heightInput by mutableStateOf("")
    var weightInput by mutableStateOf("")

    val bmi: Float
        get() {
            val height = heightInput.replace(',', '.').toFloatOrNull() ?: 0.0f
            val weight = weightInput.replace(',', '.').toFloatOrNull() ?: 0.0f
            return if (weight > 0 && height > 0) weight / (height * height) else 0.0f
        }
}
