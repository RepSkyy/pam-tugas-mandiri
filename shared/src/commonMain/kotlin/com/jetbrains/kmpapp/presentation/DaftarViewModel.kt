package com.jetbrains.kmpapp.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jetbrains.kmpapp.data.PenyimpananLaporan
import com.jetbrains.kmpapp.data.SumberLaporanJaringan
import com.jetbrains.kmpapp.model.Laporan
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface DaftarUiState {
    data object Memuat : DaftarUiState
    data class Berhasil(val laporan: List<Laporan>) : DaftarUiState
    data class Gagal(val pesan: String) : DaftarUiState
    data object Kosong : DaftarUiState
}

class DaftarViewModel(
    private val sumber: SumberLaporanJaringan = SumberLaporanJaringan(),
) : ViewModel() {
    private val _uiState = MutableStateFlow<DaftarUiState>(DaftarUiState.Memuat)
    val uiState: StateFlow<DaftarUiState> = _uiState.asStateFlow()

    fun muat() {
        viewModelScope.launch {
            _uiState.value = DaftarUiState.Memuat
            try {
                val laporan = sumber.semua()
                PenyimpananLaporan.gantiSemua(laporan)
                _uiState.value = if (laporan.isEmpty()) {
                    DaftarUiState.Kosong
                } else {
                    DaftarUiState.Berhasil(laporan)
                }
            } catch (dibatalkan: CancellationException) {
                throw dibatalkan
            } catch (kesalahan: Exception) {
                _uiState.value = DaftarUiState.Gagal(
                    kesalahan.message ?: "Gagal memuat laporan.",
                )
            }
        }
    }
}
