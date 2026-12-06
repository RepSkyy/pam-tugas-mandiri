package com.jetbrains.kmpapp.data

import com.jetbrains.kmpapp.model.Laporan

class SumberLaporanPalsu(
    private val daftar: List<Laporan> = emptyList(),
    var kesalahan: Exception? = null,
) : PenyediaDaftarLaporan, PengirimLaporan {
    var laporanTerkirim: Laporan? = null
        private set

    override suspend fun semua(): List<Laporan> {
        kesalahan?.let { throw it }
        return daftar
    }

    override suspend fun kirim(laporan: Laporan): PesanUntuk {
        kesalahan?.let { throw it }
        laporanTerkirim = laporan
        return PesanUntuk("Laporan terkirim", laporan)
    }
}
