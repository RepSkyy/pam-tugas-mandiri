package com.jetbrains.kmpapp.data

import com.jetbrains.kmpapp.model.Laporan

fun interface PengirimLaporan {
    suspend fun kirim(laporan: Laporan): PesanUntuk
}

class PengirimLaporanJaringan(
    private val sumber: SumberLaporanJaringan,
) : PengirimLaporan {
    override suspend fun kirim(laporan: Laporan): PesanUntuk = sumber.kirim(laporan)
}
