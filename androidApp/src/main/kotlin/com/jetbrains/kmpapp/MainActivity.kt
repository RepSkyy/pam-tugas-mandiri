package com.jetbrains.kmpapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize

import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import com.jetbrains.kmpapp.data.AsistenGemini
import com.jetbrains.kmpapp.presentation.FormLaporanViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val viewModel = ViewModelProvider(this)[FormLaporanViewModel::class.java]
        setContent {
            Column(Modifier.fillMaxSize()) {
                Box(Modifier.weight(1f)) {
                    App(
                        formViewModel = viewModel,
                        asisten = AsistenGemini(BuildConfig.GEMINI_API_KEY),
                    )
                }
                TombolFoto()
            }
        }
    }
}
