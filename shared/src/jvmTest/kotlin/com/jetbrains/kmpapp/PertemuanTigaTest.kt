package com.jetbrains.kmpapp

import com.jetbrains.kmpapp.coroutines.muatDetail
import com.jetbrains.kmpapp.coroutines.ukurPemuatan
import com.jetbrains.kmpapp.flow.SumberLaporanPalsu
import com.jetbrains.kmpapp.flow.labelPenolakan
import com.jetbrains.kmpapp.model.Laporan
import com.jetbrains.kmpapp.model.StatusLaporan
import com.jetbrains.kmpapp.model.adaFoto
import com.jetbrains.kmpapp.model.label
import com.jetbrains.kmpapp.model.ringkas
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue
import kotlin.time.TimeSource

class PertemuanTigaTest {
    @Test
    fun laporanMerepresentasikanFotoOpsionalDanStatusDitolak() {
        val laporan = Laporan(
            id = "LP-TEST",
            judul = "Jalan berlubang",
            lokasi = "Depan taman kota",
            deskripsi = "Ada lubang di depan taman.",
            fotoUrl = null,
            status = StatusLaporan.Ditolak("Lokasi tidak lengkap"),
        )

        assertFalse(laporan.adaFoto())
        assertTrue(laporan.copy(fotoUrl = "https://example.test/foto.jpg").adaFoto())
        assertEquals("Ditolak: Lokasi tidak lengkap", laporan.status.label())
        assertEquals("Jalan berlubang — Depan taman kota — Ditolak: Lokasi tidak lengkap", laporan.ringkas())
    }

    @Test
    fun flowMengulangTigaEmisiPadaSetiapCollect() = runBlocking {
        val aliran = SumberLaporanPalsu.pantau()
        val keluaranPertama = mutableListOf<String>()
        val mulaiPertama = TimeSource.Monotonic.markNow()
        aliran.collect { keluaranPertama += it.status.label() }
        val waktuPertama = mulaiPertama.elapsedNow().inWholeMilliseconds

        val keluaranKedua = mutableListOf<String>()
        val mulaiKedua = TimeSource.Monotonic.markNow()
        aliran.collect { keluaranKedua += it.status.label() }
        val waktuKedua = mulaiKedua.elapsedNow().inWholeMilliseconds

        val statusHarapan = listOf(
            "Diajukan",
            "Diproses",
            "Ditolak: Lampiran foto belum jelas",
        )
        assertEquals(statusHarapan, keluaranPertama)
        assertEquals(statusHarapan, keluaranKedua)
        assertTrue(waktuPertama >= 450)
        assertTrue(waktuKedua >= 450)
        println("collect pertama: $keluaranPertama ($waktuPertama ms)")
        println("collect kedua: $keluaranKedua ($waktuKedua ms)")
    }

    @Test
    fun filterSebelumMapMenyaringLaporanYangDitolak() = runBlocking {
        val labelDitolak = SumberLaporanPalsu.pantau().labelPenolakan().toList()

        assertEquals(listOf("Ditolak: Lampiran foto belum jelas"), labelDitolak)
    }

    @Test
    fun muatDetailMengembalikanIdYangDiminta() = runBlocking {
        val detail = muatDetail("LP-099")

        assertEquals("LP-099", detail.id)
        assertEquals(StatusLaporan.Diproses, detail.status)
    }

    @Test
    fun pemuatanBersamaanLebihCepatDaripadaBerurutan() = runBlocking {
        val waktu = ukurPemuatan()

        println("bersamaan: ${waktu.bersamaanMillis} ms")
        println("berurutan: ${waktu.berurutanMillis} ms")
        assertTrue(waktu.berurutanMillis > waktu.bersamaanMillis)
        assertTrue(waktu.berurutanMillis >= 1_750)
    }
}
