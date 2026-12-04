package com.jetbrains.kmpapp.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.jetbrains.kmpapp.model.Laporan
import com.jetbrains.kmpapp.model.StatusLaporan
import com.jetbrains.kmpapp.model.ringkas

@Composable
fun PertemuanEmpatScreen() {
    var pesanAksi by remember { mutableStateOf("Belum ada aksi") }
    val laporan = remember {
        List(200) { index ->
            val status = when (index % 4) {
                0 -> StatusLaporan.Diajukan
                1 -> StatusLaporan.Diproses
                2 -> StatusLaporan.Selesai
                else -> StatusLaporan.Ditolak("Data contoh")
            }
            Laporan(
                id = "LP-${index + 1}",
                judul = "Laporan ${index + 1}",
                lokasi = "Lokasi ${index + 1}",
                deskripsi = "Deskripsi laporan ${index + 1}",
                status = status,
            )
        }
    }
    val laporanBelumSelesai = laporan
        .filter { it.status != StatusLaporan.Selesai }
        .sortedByDescending { it.id.substringAfterLast('-').toIntOrNull() ?: 0 }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text("Latihan Pertemuan 4", style = MaterialTheme.typography.headlineMedium)

        Text("Sapaan composable", style = MaterialTheme.typography.titleLarge)
        SapaanPelapor("Pelapor")

        Text("Tombol aksi", style = MaterialTheme.typography.titleLarge)
        TombolAksi { pesanAksi = it }
        Text(pesanAksi)

        Text("Deskripsi ikon", style = MaterialTheme.typography.titleLarge)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ContohIkon("+", "Tambah laporan")
            ContohIkon("⌖", "Lihat lokasi laporan")
            ContohIkon("▧", "Lihat foto laporan")
        }

        Text("Arrangement Column", style = MaterialTheme.typography.titleLarge)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Column(Modifier.weight(1f)) {
                Text("spacedBy")
                LayarDaftar(Arrangement.spacedBy(6.dp))
            }
            Column(Modifier.weight(1f)) {
                Text("SpaceBetween")
                LayarDaftar(Arrangement.SpaceBetween)
            }
            Column(Modifier.weight(1f)) {
                Text("Center")
                LayarDaftar(Arrangement.Center)
            }
        }

        Text("Weight lokasi 2f : waktu 1f", style = MaterialTheme.typography.titleLarge)
        BarisLokasi()

        Text("Box: urutan anak", style = MaterialTheme.typography.titleLarge)
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Column {
                Text("Foto lalu label")
                KartuFoto(labelDiAtas = true)
            }
            Column {
                Text("Label lalu foto")
                KartuFoto(labelDiAtas = false)
            }
        }

        Text("Urutan padding dan background", style = MaterialTheme.typography.titleLarge)
        Text(
            "padding(16) → background → padding(8)",
            modifier = Modifier
                .padding(16.dp)
                .background(Color(0xFFB3E5FC))
                .padding(8.dp),
        )

        Text("KartuLaporan: tiga cara pemanggilan", style = MaterialTheme.typography.titleLarge)
        KartuLaporan("Posisional — Lampu jalan mati") { pesanAksi = "Kartu pertama diklik" }
        KartuLaporan(ringkas = "Named — Jalan berlubang", onKlik = { pesanAksi = "Kartu kedua diklik" })
        KartuLaporan("Trailing lambda — Sampah menumpuk") {
            pesanAksi = "Kartu ketiga diklik"
        }

        Text("Belum selesai, terbaru di atas", style = MaterialTheme.typography.titleLarge)
        Text("${laporanBelumSelesai.size} dari ${laporan.size} laporan ditampilkan")
        laporanBelumSelesai.take(5).forEach { laporanItem ->
            Text(laporanItem.ringkas())
        }

        Text("Column + forEach dibanding LazyColumn (200 item)", style = MaterialTheme.typography.titleLarge)
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Card(modifier = Modifier.weight(1f)) {
                Column(Modifier.padding(12.dp)) {
                    Text("Column + forEach")
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp)
                            .verticalScroll(rememberScrollState()),
                    ) {
                        laporan.forEach { Text(it.ringkas()) }
                    }
                }
            }
            Card(modifier = Modifier.weight(1f)) {
                Column(Modifier.padding(12.dp)) {
                    Text("LazyColumn")
                    LazyColumn(Modifier.height(180.dp)) {
                        items(laporan, key = { it.id }) { laporanItem ->
                            Text(laporanItem.ringkas())
                        }
                    }
                }
            }
        }

        Text("Fungsi ulangi", style = MaterialTheme.typography.titleLarge)
        Text(hasilUlangi().joinToString())
    }
}

@Composable
fun SapaanPelapor(nama: String) {
    Text("Halo, $nama!")
}

@Composable
fun TombolAksi(onAksi: (String) -> Unit) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Button(onClick = { onAksi("Button diklik") }) { Text("Button") }
        OutlinedButton(onClick = { onAksi("OutlinedButton diklik") }) {
            Text("Outlined")
        }
        TextButton(onClick = { onAksi("TextButton diklik") }) { Text("Text") }
    }
}

@Composable
private fun ContohIkon(simbol: String, deskripsi: String) {
    Surface(
        modifier = Modifier.semantics { contentDescription = deskripsi },
        color = MaterialTheme.colorScheme.secondaryContainer,
    ) {
        Text(simbol, modifier = Modifier.padding(12.dp))
    }
}

@Composable
private fun LayarDaftar(arrangement: Arrangement.Vertical) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp)
            .border(1.dp, MaterialTheme.colorScheme.outline)
            .padding(6.dp),
        verticalArrangement = arrangement,
    ) {
        Text("Satu")
        Text("Dua")
        Text("Tiga")
    }
}

@Composable
private fun BarisLokasi() {
    Row(Modifier.fillMaxWidth()) {
        Text("Bandar Lampung", Modifier.weight(2f))
        Text("10.30", Modifier.weight(1f))
    }
}

@Composable
private fun KartuFoto(labelDiAtas: Boolean) {
    Box(Modifier.size(width = 180.dp, height = 100.dp)) {
        if (labelDiAtas) {
            FotoLaporan()
            LabelStatus("Diproses")
        } else {
            LabelStatus("Diproses")
            FotoLaporan()
        }
    }
}

@Composable
private fun FotoLaporan() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surfaceVariant),
        contentAlignment = Alignment.Center,
    ) {
        Text("Foto")
    }
}

@Composable
private fun LabelStatus(status: String) {
    Surface(color = MaterialTheme.colorScheme.primaryContainer) {
        Text(status, modifier = Modifier.padding(6.dp))
    }
}

@Composable
private fun KartuLaporan(ringkas: String, onKlik: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onKlik),
    ) {
        Text(ringkas, modifier = Modifier.padding(12.dp))
    }
}

private fun ulangi(jumlah: Int, aksi: (Int) -> Unit) {
    repeat(jumlah, aksi)
}

private fun hasilUlangi(): List<String> = buildList {
    ulangi(3) { indeks -> add("Perulangan ${indeks + 1}") }
}
