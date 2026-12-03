package com.jetbrains.kmpapp.presentation

import androidx.lifecycle.ViewModel
import com.jetbrains.kmpapp.data.PenyimpananLaporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val deskripsi: String = "",
    val pesanGalatJudul: String? = null,
    val pesanSukses: String? = null,
)

class FormLaporanViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState: StateFlow<FormLaporanUiState> = _uiState.asStateFlow()
    val daftarLaporan = PenyimpananLaporan.daftar

    fun onJudulChange(value: String) {
        _uiState.update { state ->
            state.copy(
                judul = value,
                pesanGalatJudul = if (value.trim().length >= 3) null else state.pesanGalatJudul,
                pesanSukses = null,
            )
        }
    }

    fun onLokasiChange(value: String) {
        _uiState.update { it.copy(lokasi = value, pesanSukses = null) }
    }

    fun onDeskripsiChange(value: String) {
        _uiState.update { it.copy(deskripsi = value, pesanSukses = null) }
    }

    fun bisaKirim(): Boolean = _uiState.value.judul.trim().length >= 3

    fun kirim() {
        val state = _uiState.value
        if (!bisaKirim()) {
            _uiState.update {
                it.copy(pesanGalatJudul = "Judul minimal tiga huruf.", pesanSukses = null)
            }
            return
        }

        PenyimpananLaporan.simpan(
            judul = state.judul,
            lokasi = state.lokasi,
            deskripsi = state.deskripsi,
        )
        _uiState.value = FormLaporanUiState(pesanSukses = "Laporan berhasil disimpan.")
    }

    fun kosongkan() {
        _uiState.value = FormLaporanUiState()
    }
}
