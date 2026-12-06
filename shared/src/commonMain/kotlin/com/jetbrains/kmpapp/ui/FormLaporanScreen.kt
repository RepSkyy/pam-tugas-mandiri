package com.jetbrains.kmpapp.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.jetbrains.kmpapp.presentation.FormLaporanViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun FormLaporanScreen(
    viewModel: FormLaporanViewModel = koinViewModel(),
    selesai: () -> Unit = {},
) {
    val state by viewModel.uiState.collectAsState()

    LaunchedEffect(state.pesanSukses) {
        if (state.pesanSukses == "Laporan terkirim") {
            viewModel.kosongkan()
            selesai()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Form Laporan", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = state.judul,
            onValueChange = viewModel::onJudulChange,
            label = { Text("Judul") },
        )

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = state.lokasi,
            onValueChange = viewModel::onLokasiChange,
            label = { Text("Lokasi") },
        )

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = state.deskripsi,
            onValueChange = viewModel::onDeskripsiChange,
            label = { Text("Deskripsi") },
            minLines = 3,
        )

        state.pesanGalatJudul?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        state.pesanGalatJaringan?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        state.pesanSukses?.let { Text(it, color = MaterialTheme.colorScheme.primary) }

        Button(
            onClick = viewModel::kirim,
            enabled = !state.sedangMengirim,
        ) {
            Text(if (state.sedangMengirim) "Mengirim..." else "Kirim laporan")
        }
        OutlinedButton(
            onClick = viewModel::kosongkan,
            enabled = !state.sedangMengirim,
        ) {
            Text("Kosongkan")
        }
    }
}

@Composable
fun KolomTeks(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    OutlinedTextField(
        modifier = modifier.fillMaxWidth(),
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
    )
}
