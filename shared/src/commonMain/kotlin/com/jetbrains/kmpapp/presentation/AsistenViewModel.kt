package com.jetbrains.kmpapp.presentation

import com.jetbrains.kmpapp.data.Asisten
import com.jetbrains.kmpapp.data.SaranLaporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

sealed interface AsistenUiState {
    data object Siap : AsistenUiState
    data object Memuat : AsistenUiState
    data class Berhasil(val saran: SaranLaporan) : AsistenUiState
    data class Gagal(val pesan: String) : AsistenUiState
}

class AsistenViewModel(private val asisten: Asisten) {
    private val _uiState = MutableStateFlow<AsistenUiState>(AsistenUiState.Siap)
    val uiState: StateFlow<AsistenUiState> = _uiState.asStateFlow()

    suspend fun mintaSaran(deskripsi: String) {
        _uiState.value = AsistenUiState.Memuat
        _uiState.value = asisten.sarankan(deskripsi).fold(
            onSuccess = AsistenUiState::Berhasil,
            onFailure = { AsistenUiState.Gagal(it.message ?: "Terjadi kesalahan." ) },
        )
    }
}
