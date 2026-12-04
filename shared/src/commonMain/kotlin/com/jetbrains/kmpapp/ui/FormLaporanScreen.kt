package com.jetbrains.kmpapp.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.jetbrains.kmpapp.presentation.FormLaporanViewModel

@Composable
fun FormLaporanScreen(viewModel: FormLaporanViewModel) {
    val state by viewModel.uiState.collectAsState()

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
