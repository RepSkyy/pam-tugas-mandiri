package com.jetbrains.kmpapp.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import com.jetbrains.kmpapp.model.label
import com.jetbrains.kmpapp.model.ringkas
import com.jetbrains.kmpapp.presentation.DaftarUiState
import com.jetbrains.kmpapp.presentation.DaftarViewModel
import com.jetbrains.kmpapp.presentation.DetailUiState
import com.jetbrains.kmpapp.presentation.DetailViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun LayarDaftarLaporan(
    viewModel: DaftarViewModel = koinViewModel(),
    onPilihLaporan: (String) -> Unit,
    onBukaDemo: () -> Unit,
) {
    val state by viewModel.uiState.collectAsState()

    LaunchedEffect(viewModel) {
        viewModel.muat()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("LaporKampus", style = MaterialTheme.typography.headlineMedium)
        Button(onClick = { onPilihLaporan("LP-007") }) {
            Text("Buka Detail 7")
        }
        Button(onClick = { onPilihLaporan("LP-999") }) {
            Text("Uji ID yang tidak ada")
        }
        Button(onClick = onBukaDemo) {
            Text("Demo Pertemuan 4")
        }
        Text("Daftar laporan", style = MaterialTheme.typography.titleLarge)

        when (val daftar = state) {
            DaftarUiState.Memuat -> Text("Memuat laporan...")
            DaftarUiState.Kosong -> Text("Belum ada laporan.")
            is DaftarUiState.Gagal -> {
                Text("Gagal memuat: ${daftar.pesan}", color = MaterialTheme.colorScheme.error)
                Button(onClick = viewModel::muat) { Text("Coba lagi") }
            }

            is DaftarUiState.Berhasil -> LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                items(daftar.laporan, key = { it.id }) { laporan ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 4.dp),
                        onClick = { onPilihLaporan(laporan.id) },
                    ) {
                        Column(Modifier.padding(12.dp)) {
                            Text(laporan.ringkas())
                            Text("ID: ${laporan.id}")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun LayarDetail(
    id: String,
    viewModel: DetailViewModel = koinViewModel(),
) {
    val state by viewModel.uiState.collectAsState()

    LaunchedEffect(id, viewModel) {
        viewModel.amati(id)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Detail laporan", style = MaterialTheme.typography.headlineMedium)
        when (val detail = state) {
            DetailUiState.Memuat -> Text("Memuat laporan...")
            is DetailUiState.Gagal -> Text(detail.pesan, color = MaterialTheme.colorScheme.error)
            is DetailUiState.Berhasil -> {
                Text("ID: ${detail.laporan.id}")
                Text("Judul: ${detail.laporan.judul}")
                Text("Lokasi: ${detail.laporan.lokasi}")
                Text("Deskripsi: ${detail.laporan.deskripsi}")
                Text("Status: ${detail.laporan.status.label()}")
                Button(onClick = { viewModel.tandaiSelesai(id) }) {
                    Text("Tandai selesai")
                }
            }
        }
    }
}

@Composable
fun LayarProfil() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text("Profil", style = MaterialTheme.typography.headlineMedium)
        Text("Profil pengguna LaporKampus")
    }
}
