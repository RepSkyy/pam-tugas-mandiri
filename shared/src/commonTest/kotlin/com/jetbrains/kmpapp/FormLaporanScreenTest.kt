package com.jetbrains.kmpapp

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.test.ExperimentalTestApi

import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.v2.runComposeUiTest
import com.jetbrains.kmpapp.data.SumberLaporanPalsu
import com.jetbrains.kmpapp.presentation.FormLaporanViewModel
import com.jetbrains.kmpapp.ui.FormLaporanScreen
import kotlin.test.Test

class FormLaporanScreenTest {
    @OptIn(ExperimentalTestApi::class)
    @Test
    fun judulKosongMenampilkanPesanValidasi() = runComposeUiTest {
        val viewModel = FormLaporanViewModel(SumberLaporanPalsu())

        setContent {
            MaterialTheme {
                FormLaporanScreen(viewModel = viewModel)
            }
        }

        onNodeWithText("Kirim laporan").performClick()
        onNodeWithText("Judul wajib diisi.").assertExists()
    }
}
