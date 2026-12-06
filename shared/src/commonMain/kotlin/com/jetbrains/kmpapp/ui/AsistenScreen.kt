package com.jetbrains.kmpapp.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.jetbrains.kmpapp.presentation.AsistenUiState
import com.jetbrains.kmpapp.presentation.AsistenViewModel
import org.koin.compose.viewmodel.koinViewModel
import kotlinx.coroutines.launch

@Composable
fun AsistenScreen(viewModel: AsistenViewModel = koinViewModel()) {
    val uiState by viewModel.uiState.collectAsState()
    val scope = rememberCoroutineScope()
    var deskripsi by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Asisten laporan", style = MaterialTheme.typography.headlineSmall)
        Text("Masukkan deskripsi masalah fasilitas umum tanpa data pribadi.")
        OutlinedTextField(
            value = deskripsi,
            onValueChange = { deskripsi = it },
            label = { Text("Deskripsi masalah") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3,
        )
        Button(
            onClick = { scope.launch { viewModel.mintaSaran(deskripsi) } },
            enabled = deskripsi.isNotBlank() && uiState !is AsistenUiState.Memuat,
        ) {
            Text("Minta saran")
        }

        when (val state = uiState) {
            AsistenUiState.Kosong -> Text("Saran akan ditampilkan di sini.")
            AsistenUiState.Memuat -> {
                CircularProgressIndicator()
                Text("Menyusun saran…")
            }
            is AsistenUiState.Saran -> Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text(state.saran.judul, style = MaterialTheme.typography.titleMedium)
                    Text("Kategori: ${state.saran.kategori}")
                    Spacer(Modifier.height(8.dp))
                    Text(state.saran.saran)
                    Spacer(Modifier.height(8.dp))
                    Text("Perlu diverifikasi: ${state.saran.catatan}")
                }
            }
            is AsistenUiState.Gagal -> Text(
                text = "Gagal: ${state.pesan}",
                color = MaterialTheme.colorScheme.error,
            )
        }
    }
}
