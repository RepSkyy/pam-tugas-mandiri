package com.jetbrains.kmpapp.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.jetbrains.kmpapp.model.ringkas
import com.jetbrains.kmpapp.presentation.FormLaporanViewModel

@Composable
fun FormLaporanScreen(viewModel: FormLaporanViewModel) {
    val state by viewModel.uiState.collectAsState()
    val daftarLaporan by viewModel.daftarLaporan.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Form Laporan", style = MaterialTheme.typography.headlineMedium)
        Text("Isi laporan untuk diteruskan ke daftar.")

        KolomTeks(
            label = "Judul",
            value = state.judul,
            onValueChange = viewModel::onJudulChange,
            isError = state.pesanGalatJudul != null,
        )
        state.pesanGalatJudul?.let { pesan ->
            Text(pesan, color = MaterialTheme.colorScheme.error)
        }

        KolomTeks(
            label = "Lokasi",
            value = state.lokasi,
            onValueChange = viewModel::onLokasiChange,
        )
        KolomTeks(
            label = "Deskripsi",
            value = state.deskripsi,
            onValueChange = viewModel::onDeskripsiChange,
            minLines = 3,
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Button(
                modifier = Modifier.weight(1f),
                onClick = viewModel::kirim,
            ) {
                Text("Kirim")
            }
            OutlinedButton(
                modifier = Modifier.weight(1f),
                onClick = viewModel::kosongkan,
            ) {
                Text("Kosongkan")
            }
        }

        state.pesanSukses?.let { pesan ->
            Text(pesan, color = MaterialTheme.colorScheme.primary)
        }

        Spacer(Modifier.height(8.dp))
        Text("Daftar laporan", style = MaterialTheme.typography.titleLarge)
        if (daftarLaporan.isEmpty()) {
            Text("Belum ada laporan tersimpan.")
        } else {
            daftarLaporan.forEach { laporan ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Text(laporan.ringkas(), fontWeight = FontWeight.SemiBold)
                        Text(laporan.deskripsi)
                    }
                }
            }
        }
    }
}

@Composable
fun KolomTeks(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    minLines: Int = 1,
    isError: Boolean = false,
) {
    OutlinedTextField(
        modifier = modifier.fillMaxWidth(),
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        minLines = minLines,
        isError = isError,
    )
}
