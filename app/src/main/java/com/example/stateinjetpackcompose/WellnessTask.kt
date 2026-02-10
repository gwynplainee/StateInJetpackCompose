package com.example.stateinjetpackcompose

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

class WellnessTask(
    val id: Int,
    val label: String,
    var initialChecked: Boolean = false
){
    var checked by mutableStateOf(false)
}
