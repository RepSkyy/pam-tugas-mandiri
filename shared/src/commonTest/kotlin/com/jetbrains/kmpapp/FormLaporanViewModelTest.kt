package com.jetbrains.kmpapp

import com.jetbrains.kmpapp.data.SumberLaporanPalsu
import kotlinx.coroutines.ExperimentalCoroutinesApi
import com.jetbrains.kmpapp.presentation.FormLaporanViewModel
import kotlinx.coroutines.test.advanceUntilIdle
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class FormLaporanViewModelTest {
    @Test
    fun judulKosongTidakBisaDikirim() {
        val viewModel = FormLaporanViewModel(SumberLaporanPalsu())

        assertFalse(viewModel.bisaKirim())
    }

    @Test
    fun judulSatuKarakterBisaDikirim() {
        val viewModel = FormLaporanViewModel(SumberLaporanPalsu())
        viewModel.onJudulChange("a")

        assertTrue(viewModel.bisaKirim())
    }

    @Test
    fun judulBerisiSpasiTidakBisaDikirim() {
        val viewModel = FormLaporanViewModel(SumberLaporanPalsu())
        viewModel.onJudulChange("   ")

        assertFalse(viewModel.bisaKirim())
    }

    @Test
    fun judulBerisiTeksBisaDikirim() {
        val viewModel = FormLaporanViewModel(SumberLaporanPalsu())
        viewModel.onJudulChange("Lampu rusak")

        assertTrue(viewModel.bisaKirim())
    }

    @Test
    fun kirimBerhasilMenampilkanPesanSukses() = runWithMain {
        val sumber = SumberLaporanPalsu()
        val viewModel = FormLaporanViewModel(sumber)
        viewModel.onJudulChange("Lampu rusak")
        viewModel.onLokasiChange("GKU-1")
        viewModel.onDeskripsiChange("Lampu koridor mati")

        viewModel.kirim()
        advanceUntilIdle()

        assertEquals("Laporan terkirim", viewModel.uiState.value.pesanSukses)
        assertEquals("Lampu rusak", sumber.laporanTerkirim?.judul)
    }

    @Test
    fun kirimGagalMenampilkanPesanGalat() = runWithMain {
        val viewModel = FormLaporanViewModel(
            SumberLaporanPalsu(kesalahan = IllegalStateException("Jaringan putus")),
        )
        viewModel.onJudulChange("Lampu rusak")

        viewModel.kirim()
        advanceUntilIdle()

        assertEquals("Jaringan putus", viewModel.uiState.value.pesanGalatJaringan)
        assertFalse(viewModel.uiState.value.sedangMengirim)
    }
}
