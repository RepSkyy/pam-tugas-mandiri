package com.jetbrains.kmpapp.model

data class Laporan(
    val id: String,
    val judul: String,
    val lokasi: String,
    val deskripsi: String,
    val fotoUrl: String? = null,
    val status: StatusLaporan = StatusLaporan.Diajukan,
)

sealed interface StatusLaporan {
    data object Diajukan : StatusLaporan
    data object Diproses : StatusLaporan
    data object Selesai : StatusLaporan
    data class Ditolak(val alasan: String) : StatusLaporan
}

fun StatusLaporan.label(): String = when (this) {
    StatusLaporan.Diajukan -> "Diajukan"
    StatusLaporan.Diproses -> "Diproses"
    StatusLaporan.Selesai -> "Selesai"
    is StatusLaporan.Ditolak -> "Ditolak: $alasan"
}

fun Laporan.ringkas(): String = "$judul — $lokasi — ${status.label()}"

fun Laporan.adaFoto(): Boolean = !fotoUrl.isNullOrBlank()

fun artiStatus(kode: Int): String = when (kode) {
    in 200..299 -> "Berhasil"
    in 300..399 -> "Pengalihan"
    in 400..499 -> "Kesalahan permintaan"
    in 500..599 -> "Kesalahan server"
    else -> "Status tidak dikenal"
}
