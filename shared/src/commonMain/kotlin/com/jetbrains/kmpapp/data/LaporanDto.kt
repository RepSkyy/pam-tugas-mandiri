package com.jetbrains.kmpapp.data

import com.jetbrains.kmpapp.model.Laporan
import kotlinx.serialization.Serializable

@Serializable
data class LaporanDto(
    val userId: Int = 1,
    val id: Int? = null,
    val title: String,
    val body: String,
)

fun LaporanDto.keLaporan(): Laporan {
    val barisLokasi = body.substringBefore('\n')
    val lokasiTersimpan = barisLokasi
        .takeIf { it.startsWith("Lokasi: ") }
        ?.removePrefix("Lokasi: ")

    return Laporan(
        id = "LP-${requireNotNull(id).toString().padStart(3, '0')}",
        judul = title,
        lokasi = lokasiTersimpan ?: "Pengguna $userId",
        deskripsi = if (lokasiTersimpan == null) body else body.substringAfter('\n', ""),
    )
}
