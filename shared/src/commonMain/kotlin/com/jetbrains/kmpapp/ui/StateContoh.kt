package com.jetbrains.kmpapp.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun FormLaporanVariabelBiasa() {
    var judul = ""
    var lokasi = ""
    var deskripsi = ""

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedTextField(judul, { println(it); judul = it }, label = { Text("Judul") })
        OutlinedTextField(lokasi, { println(it); lokasi = it }, label = { Text("Lokasi") })
        OutlinedTextField(deskripsi, { println(it); deskripsi = it }, label = { Text("Deskripsi") })
    }
}

@Composable
fun FormLaporanDenganRemember() {
    var judul by remember { mutableStateOf("") }
    var lokasi by remember { mutableStateOf("") }
    var deskripsi by remember { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedTextField(judul, { judul = it }, label = { Text("Judul") })
        OutlinedTextField(lokasi, { lokasi = it }, label = { Text("Lokasi") })
        OutlinedTextField(deskripsi, { deskripsi = it }, label = { Text("Deskripsi") })
    }
}

@Composable
fun FormLaporanTanpaRemember() {
    var judul by mutableStateOf("")

    OutlinedTextField(
        value = judul,
        onValueChange = { judul = it },
        label = { Text("Judul tanpa remember") },
        modifier = Modifier.padding(8.dp),
    )
}

@Composable
fun FormLaporanUjiRotasi() {
    var judulRemember by remember { mutableStateOf("") }
    var judulSaveable by rememberSaveable { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedTextField(
            value = judulRemember,
            onValueChange = { judulRemember = it },
            label = { Text("remember") },
        )
        OutlinedTextField(
            value = judulSaveable,
            onValueChange = { judulSaveable = it },
            label = { Text("rememberSaveable") },
        )
    }
}

@Composable
fun TigaGayaPenulisanState() {
    var gayaDelegasi by remember { mutableStateOf("") }
    val gayaMutableState = remember { mutableStateOf("") }
    val (gayaDestructuring, ubahGayaDestructuring) = remember { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedTextField(gayaDelegasi, { gayaDelegasi = it }, label = { Text("Delegasi") })
        OutlinedTextField(
            gayaMutableState.value,
            { gayaMutableState.value = it },
            label = { Text("MutableState.value") },
        )
        OutlinedTextField(
            gayaDestructuring,
            ubahGayaDestructuring,
            label = { Text("Destructuring") },
        )
    }
}

@Composable
fun KolomTeksContohRusak() {
    var judul by remember { mutableStateOf("") }

    KolomTeks(
        label = "Judul (onValueChange kosong)",
        value = judul,
        onValueChange = {},
    )
}

@Composable
fun KolomTeksContohBenar() {
    var judul by remember { mutableStateOf("") }

    KolomTeks(
        label = "Judul",
        value = judul,
        onValueChange = { judul = it },
    )
}
