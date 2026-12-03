package com.jetbrains.kmpapp.data

import com.jetbrains.kmpapp.model.Laporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

object PenyimpananLaporan {
    private var nomorBerikutnya = 1
    private val _daftar = MutableStateFlow<List<Laporan>>(emptyList())

    val daftar: StateFlow<List<Laporan>> = _daftar.asStateFlow()

    fun simpan(judul: String, lokasi: String, deskripsi: String) {
        val laporan = Laporan(
            id = "LP-${nomorBerikutnya++}",
            judul = judul.trim(),
            lokasi = lokasi.trim(),
            deskripsi = deskripsi.trim(),
        )
        _daftar.update { daftarLama -> daftarLama + laporan }
    }
}
