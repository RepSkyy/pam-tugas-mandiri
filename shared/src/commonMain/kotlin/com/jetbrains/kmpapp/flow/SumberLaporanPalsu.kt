package com.jetbrains.kmpapp.flow

import com.jetbrains.kmpapp.model.Laporan
import com.jetbrains.kmpapp.model.StatusLaporan
import com.jetbrains.kmpapp.model.label
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map

private val laporanContoh = Laporan(
    id = "LP-002",
    judul = "Tempat sampah rusak",
    lokasi = "Halte pusat kota",
    deskripsi = "Tempat sampah di halte perlu diperbaiki.",
)

object SumberLaporanPalsu {
    fun pantau(laporan: Laporan = laporanContoh): Flow<Laporan> = flow {
        emit(laporan.copy(status = StatusLaporan.Diajukan))
        delay(250)
        emit(laporan.copy(status = StatusLaporan.Diproses))
        delay(250)
        emit(laporan.copy(status = StatusLaporan.Ditolak("Lampiran foto belum jelas")))
    }
}

fun Flow<Laporan>.labelPenolakan(): Flow<String> =
    filter { it.status is StatusLaporan.Ditolak }
        .map { it.status.label() }
