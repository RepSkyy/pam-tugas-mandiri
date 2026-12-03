package com.jetbrains.kmpapp.coroutines

import com.jetbrains.kmpapp.model.Laporan
import com.jetbrains.kmpapp.model.StatusLaporan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import kotlin.time.TimeSource

data class HasilPemuatan(
    val riwayat: List<Laporan>,
    val ringkasan: String,
)

data class PerbandinganWaktu(
    val bersamaanMillis: Long,
    val berurutanMillis: Long,
)

suspend fun ambilRiwayat(): List<Laporan> {
    delay(1_500)
    return listOf(
        Laporan(
            id = "LP-001",
            judul = "Lampu jalan mati",
            lokasi = "Dekat taman kota",
            deskripsi = "Lampu jalan di dekat taman tidak menyala.",
            status = StatusLaporan.Diproses,
        ),
    )
}

private suspend fun ambilRingkasan(): String {
    delay(300)
    return "1 laporan sedang diproses"
}

suspend fun muatBersamaan(): HasilPemuatan = coroutineScope {
    val riwayat = async { ambilRiwayat() }
    val ringkasan = async { ambilRingkasan() }
    HasilPemuatan(riwayat = riwayat.await(), ringkasan = ringkasan.await())
}

suspend fun muatBerurutan(): HasilPemuatan = coroutineScope {
    val riwayat = async { ambilRiwayat() }.await()
    val ringkasan = async { ambilRingkasan() }.await()
    HasilPemuatan(riwayat = riwayat, ringkasan = ringkasan)
}

suspend fun ukurPemuatan(): PerbandinganWaktu {
    val mulaiBersamaan = TimeSource.Monotonic.markNow()
    muatBersamaan()
    val bersamaanMillis = mulaiBersamaan.elapsedNow().inWholeMilliseconds

    val mulaiBerurutan = TimeSource.Monotonic.markNow()
    muatBerurutan()
    val berurutanMillis = mulaiBerurutan.elapsedNow().inWholeMilliseconds

    return PerbandinganWaktu(
        bersamaanMillis = bersamaanMillis,
        berurutanMillis = berurutanMillis,
    )
}

suspend fun muatDetail(id: String): Laporan = withContext(Dispatchers.IO) {
    delay(200)
    Laporan(
        id = id,
        judul = "Detail laporan $id",
        lokasi = "Lampung",
        deskripsi = "Data contoh yang nantinya diganti dengan hasil repository.",
        status = StatusLaporan.Diproses,
    )
}
