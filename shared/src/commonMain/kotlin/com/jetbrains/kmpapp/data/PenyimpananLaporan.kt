package com.jetbrains.kmpapp.data

import com.jetbrains.kmpapp.model.Laporan
import com.jetbrains.kmpapp.model.StatusLaporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

object PenyimpananLaporan {
    private var nomorBerikutnya = 8
    private val _daftar = MutableStateFlow(
        (1..7).map { nomor ->
            Laporan(
                id = "LP-${nomor.toString().padStart(3, '0')}",
                judul = "Laporan contoh $nomor",
                lokasi = "Lampung",
                deskripsi = "Data contoh untuk latihan navigasi.",
            )
        },
    )

    val daftar: StateFlow<List<Laporan>> = _daftar.asStateFlow()

    fun simpan(judul: String, lokasi: String, deskripsi: String) {
        val nomor = nomorBerikutnya++
        val laporan = Laporan(
            id = "LP-${nomor.toString().padStart(3, '0')}",
            judul = judul.trim(),
            lokasi = lokasi.trim(),
            deskripsi = deskripsi.trim(),
        )
        _daftar.update { daftarLama -> daftarLama + laporan }
    }

    fun gantiSemua(laporanBaru: List<Laporan>) {
        _daftar.value = laporanBaru
    }

    fun simpanDariJaringan(laporanBaru: Laporan) {
        _daftar.update { daftarLama ->
            if (daftarLama.any { it.id == laporanBaru.id }) {
                daftarLama.map { if (it.id == laporanBaru.id) laporanBaru else it }
            } else {
                daftarLama + laporanBaru
            }
        }
    }

    fun perbaruiStatus(id: String, status: StatusLaporan) {
        _daftar.update { daftarLama ->
            daftarLama.map { laporan ->
                if (laporan.id == id) laporan.copy(status = status) else laporan
            }
        }
    }
}
