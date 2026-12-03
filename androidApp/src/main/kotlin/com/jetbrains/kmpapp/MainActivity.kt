package com.jetbrains.kmpapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.lifecycle.ViewModelProvider
import com.jetbrains.kmpapp.presentation.FormLaporanViewModel
import com.jetbrains.kmpapp.ui.FormLaporanScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val viewModel = ViewModelProvider(this)[FormLaporanViewModel::class.java]
        setContent {
            MaterialTheme {
                FormLaporanScreen(viewModel)
            }
        }
    }
}
