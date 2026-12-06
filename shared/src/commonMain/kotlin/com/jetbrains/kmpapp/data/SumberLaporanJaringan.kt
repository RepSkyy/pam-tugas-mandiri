package com.jetbrains.kmpapp.data

import com.jetbrains.kmpapp.model.Laporan

data class PesanUntuk(
    val pesan: String,
    val laporan: Laporan? = null,
)

class SumberLaporanJaringan(
    private val api: ApiLaporan = ApiLaporan(buatClient()),
) : PenyediaDaftarLaporan {
    override suspend fun semua(): List<Laporan> =
        api.getSemua().map { it.keLaporan() }

    suspend fun satu(id: String): Laporan {
        val nomor = id.substringAfterLast('-').toIntOrNull()
            ?: throw IllegalArgumentException("ID laporan tidak valid: $id")
        return api.getSatu(nomor).keLaporan()
    }

    suspend fun kirim(laporan: Laporan): PesanUntuk {
        val tersimpan = api.post(
            LaporanDto(
                userId = 1,
                title = laporan.judul,
                body = "Lokasi: ${laporan.lokasi}\n${laporan.deskripsi}",
            ),
        ).keLaporan()
        return PesanUntuk("Laporan terkirim", tersimpan)
    }
}
