package com.jetbrains.kmpapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize

import androidx.compose.ui.Modifier
import com.jetbrains.kmpapp.data.AsistenGemini

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            Column(Modifier.fillMaxSize()) {
                Box(Modifier.weight(1f)) {
                    App(asisten = AsistenGemini(BuildConfig.GEMINI_API_KEY))
                }
                TombolFoto()
            }
        }
    }
}
