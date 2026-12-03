package com.jetbrains.kmpapp

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import com.jetbrains.kmpapp.presentation.FormLaporanViewModel
import com.jetbrains.kmpapp.ui.FormLaporanScreen

@Composable
fun App() {
    val viewModel = remember { FormLaporanViewModel() }
    MaterialTheme {
        FormLaporanScreen(viewModel)
    }
}
