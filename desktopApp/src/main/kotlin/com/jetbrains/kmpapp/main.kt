package com.jetbrains.kmpapp

import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowState
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Demo PAM — Pertemuan 4",
        state = WindowState(width = 1100.dp, height = 900.dp),
    ) {
        App()
    }
}
