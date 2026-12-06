package com.jetbrains.kmpapp

import com.jetbrains.kmpapp.data.SumberLaporanPalsu
import kotlinx.coroutines.ExperimentalCoroutinesApi
import com.jetbrains.kmpapp.model.Laporan
import com.jetbrains.kmpapp.presentation.DaftarUiState
import com.jetbrains.kmpapp.presentation.DaftarViewModel
import kotlinx.coroutines.test.advanceUntilIdle
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

@OptIn(ExperimentalCoroutinesApi::class)
class DaftarUiStateTest {
    @Test
    fun keadaanAwalMemuat() {
        val viewModel = DaftarViewModel(SumberLaporanPalsu())

        assertEquals(DaftarUiState.Memuat, viewModel.uiState.value)
    }

    @Test
    fun sumberBerisiLaporanMenghasilkanBerhasil() = runWithMain {
        val laporan = listOf(Laporan("LP-001", "Lampu mati", "GKU-1", "Koridor gelap"))
        val viewModel = DaftarViewModel(SumberLaporanPalsu(laporan))

        viewModel.muat()
        advanceUntilIdle()

        assertEquals(laporan, assertIs<DaftarUiState.Berhasil>(viewModel.uiState.value).laporan)
    }

    @Test
    fun sumberKosongMenghasilkanKosong() = runWithMain {
        val viewModel = DaftarViewModel(SumberLaporanPalsu())

        viewModel.muat()
        advanceUntilIdle()

        assertEquals(DaftarUiState.Kosong, viewModel.uiState.value)
    }

    @Test
    fun sumberGagalMenghasilkanGagal() = runWithMain {
        val viewModel = DaftarViewModel(
            SumberLaporanPalsu(kesalahan = IllegalStateException("Data tidak tersedia")),
        )

        viewModel.muat()
        advanceUntilIdle()

        assertEquals(
            "Data tidak tersedia",
            assertIs<DaftarUiState.Gagal>(viewModel.uiState.value).pesan,
        )
    }
}
