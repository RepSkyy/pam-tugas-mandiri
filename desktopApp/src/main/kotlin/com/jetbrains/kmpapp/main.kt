package com.jetbrains.kmpapp

import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowState
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Form Laporan",
        state = WindowState(width = 480.dp, height = 600.dp),
    ) {
        App()
    }
}
