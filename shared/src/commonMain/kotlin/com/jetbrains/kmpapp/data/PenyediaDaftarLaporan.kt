package com.jetbrains.kmpapp.data

import com.jetbrains.kmpapp.model.Laporan

fun interface PenyediaDaftarLaporan {
    suspend fun semua(): List<Laporan>
}
