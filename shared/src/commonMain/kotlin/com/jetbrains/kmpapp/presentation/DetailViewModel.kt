package com.jetbrains.kmpapp.presentation

import androidx.lifecycle.ViewModel

import com.jetbrains.kmpapp.data.PenyimpananLaporan
import com.jetbrains.kmpapp.model.Laporan
import com.jetbrains.kmpapp.model.StatusLaporan

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow


sealed interface DetailUiState {
    data object Memuat : DetailUiState
    data class Berhasil(val laporan: Laporan) : DetailUiState
    data class Gagal(val pesan: String) : DetailUiState
}

class DetailViewModel : ViewModel() {
    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Memuat)
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    suspend fun amati(id: String) {
        _uiState.value = DetailUiState.Memuat
        PenyimpananLaporan.daftar.collect { daftar ->
            val laporan = daftar.firstOrNull { it.id == id }
            _uiState.value = if (laporan == null) {
                DetailUiState.Gagal("Laporan dengan ID $id tidak ditemukan.")
            } else {
                DetailUiState.Berhasil(laporan)
            }
        }
    }

    fun tandaiSelesai(id: String) {
        PenyimpananLaporan.perbaruiStatus(id, StatusLaporan.Selesai)
    }
}
