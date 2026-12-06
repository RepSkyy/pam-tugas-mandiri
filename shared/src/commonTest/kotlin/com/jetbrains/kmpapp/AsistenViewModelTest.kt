package com.jetbrains.kmpapp

import com.jetbrains.kmpapp.data.AsistenGagal
import com.jetbrains.kmpapp.data.AsistenPalsu
import com.jetbrains.kmpapp.data.SaranLaporan
import com.jetbrains.kmpapp.presentation.AsistenUiState
import com.jetbrains.kmpapp.presentation.AsistenViewModel
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class AsistenViewModelTest {
    @Test
    fun keadaanAwalKosong() {
        val viewModel = AsistenViewModel(AsistenPalsu())

        assertEquals(AsistenUiState.Kosong, viewModel.uiState.value)
    }

    @Test
    fun berhasilMenghasilkanSaran() = runTest {
        val viewModel = AsistenViewModel(AsistenPalsu())

        viewModel.mintaSaran("Lampu koridor mati")

        assertEquals(
            SaranLaporan(
                judul = "Perbaikan fasilitas umum",
                kategori = "Fasilitas umum",
                saran = "Dokumentasikan lokasi dan kondisi, lalu teruskan laporan ke petugas terkait.",
                catatan = "Petugas perlu memeriksa kondisi di lokasi.",
            ),
            assertIs<AsistenUiState.Saran>(viewModel.uiState.value).saran,
        )
    }

    @Test
    fun gagalMenghasilkanKeadaanGagal() = runTest {
        val viewModel = AsistenViewModel(AsistenGagal())

        viewModel.mintaSaran("Lampu koridor mati")

        assertEquals(
            "Asisten sedang tidak tersedia.",
            assertIs<AsistenUiState.Gagal>(viewModel.uiState.value).pesan,
        )
    }
}
