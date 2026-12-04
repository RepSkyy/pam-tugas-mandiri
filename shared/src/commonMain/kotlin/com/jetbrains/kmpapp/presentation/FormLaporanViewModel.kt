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
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val deskripsi: String = "",
    val pesanGalatJudul: String? = null,
    val pesanGalatJaringan: String? = null,
    val pesanSukses: String? = null,
    val sedangMengirim: Boolean = false,
)

class FormLaporanViewModel(
    private val sumber: SumberLaporanJaringan = SumberLaporanJaringan(),
) : ViewModel() {
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState: StateFlow<FormLaporanUiState> = _uiState.asStateFlow()
    val daftarLaporan = PenyimpananLaporan.daftar

    fun onJudulChange(value: String) {
        _uiState.update { state ->
            state.copy(
                judul = value,
                pesanGalatJudul = if (value.trim().length >= 3) null else state.pesanGalatJudul,
                pesanGalatJaringan = null,
                pesanSukses = null,
            )
        }
    }

    fun onLokasiChange(value: String) {
        _uiState.update { it.copy(lokasi = value, pesanGalatJaringan = null, pesanSukses = null) }
    }

    fun onDeskripsiChange(value: String) {
        _uiState.update { it.copy(deskripsi = value, pesanGalatJaringan = null, pesanSukses = null) }
    }

    fun bisaKirim(): Boolean = _uiState.value.judul.trim().length >= 3

    fun kirim() {
        val state = _uiState.value
        if (!bisaKirim() || state.sedangMengirim) {
            _uiState.update {
                it.copy(pesanGalatJudul = if (!bisaKirim()) "Judul minimal tiga huruf." else null)
            }
            return
        }

        _uiState.update {
            it.copy(sedangMengirim = true, pesanGalatJaringan = null, pesanSukses = null)
        }

        viewModelScope.launch {
            try {
                val hasil = sumber.kirim(
                    Laporan(
                        id = "LP-PENDING",
                        judul = state.judul,
                        lokasi = state.lokasi,
                        deskripsi = state.deskripsi,
                    ),
                )
                if (hasil.pesan == "Laporan terkirim") {
                    hasil.laporan?.let(PenyimpananLaporan::simpanDariJaringan)
                    _uiState.value = FormLaporanUiState(pesanSukses = hasil.pesan)
                } else {
                    _uiState.update {
                        it.copy(sedangMengirim = false, pesanGalatJaringan = hasil.pesan)
                    }
                }
            } catch (dibatalkan: CancellationException) {
                throw dibatalkan
            } catch (kesalahan: Exception) {
                _uiState.update {
                    it.copy(
                        sedangMengirim = false,
                        pesanGalatJaringan = kesalahan.message ?: "Gagal mengirim laporan.",
                    )
                }
            }
        }
    }

    fun kosongkan() {
        _uiState.value = FormLaporanUiState()
    }
}
