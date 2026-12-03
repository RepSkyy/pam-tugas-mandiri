# Catatan Pertemuan 5 — State, Event, dan MVVM

Kode latihan ada di `shared/src/commonMain/kotlin/com/jetbrains/kmpapp/ui/StateContoh.kt`, `ui/FormLaporanScreen.kt`, `presentation/FormLaporanViewModel.kt`, dan `data/PenyimpananLaporan.kt`.

## Bagian 1 — State

### 1. Variabel biasa dan keluaran `println`

`FormLaporanVariabelBiasa()` memakai variabel lokal biasa. Saat mengetik `AC`, callback menerima dan mencetak nilai baru, biasanya `A` lalu `AC`; tetapi nilai itu bukan state Compose yang diamati, jadi teks tidak bertahan ketika komposisi digambar ulang.

```kotlin
var judul = ""
OutlinedTextField(
    value = judul,
    onValueChange = {
        println(it)
        judul = it
    },
    label = { Text("Judul") },
)
```

### 2. `remember` dan `mutableStateOf`

```kotlin
var judul by remember { mutableStateOf("") }
```

Jika `remember` dihapus, `mutableStateOf("")` dibuat ulang pada setiap recomposition. Nilai kembali kosong dan input hilang.

### 3. Rotasi: `remember` vs `rememberSaveable`

```kotlin
var judulBiasa by remember { mutableStateOf("") }
var judulTersimpan by rememberSaveable { mutableStateOf("") }
```

Setelah rotasi Activity dibuat ulang: nilai `remember` hilang, sedangkan `rememberSaveable` dipulihkan. Pada form utama, `FormLaporanViewModel` menampung state agar tetap ada saat rotasi.

### 4. Tiga gaya menulis state

```kotlin
// Delegasi
var judulA by remember { mutableStateOf("") }

// Mengakses MutableState.value
val judulB = remember { mutableStateOf("") }
judulB.value = "Teks baru"

// Destructuring
val (judulC, ubahJudulC) = remember { mutableStateOf("") }
ubahJudulC("Teks baru")
```

## Bagian 2 — State turun, event naik

### 1. `KolomTeks` stateless

```kotlin
@Composable
fun KolomTeks(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
    )
}
```

Pemakaian di form:

```kotlin
KolomTeks("Judul", state.judul, viewModel::onJudulChange)
KolomTeks("Lokasi", state.lokasi, viewModel::onLokasiChange)
KolomTeks("Deskripsi", state.deskripsi, viewModel::onDeskripsiChange)
```

### 2. Tombol `Kosongkan`

```kotlin
OutlinedButton(onClick = viewModel::kosongkan) {
    Text("Kosongkan")
}
```

`kosongkan()` mengganti `FormLaporanUiState` dengan state awal, sehingga semua kolom kembali kosong.

### 3. Contoh kesalahan dan perbaikan

Kesalahan: event perubahan tidak diteruskan ke pemilik state.

```kotlin
KolomTeks(label = "Judul", value = judul, onValueChange = {})
```

Perbaikan: teruskan nilai baru ke state milik parent/ViewModel.

```kotlin
KolomTeks(label = "Judul", value = judul, onValueChange = viewModel::onJudulChange)
```

Kesalahan akan membuat kolom tampak bisa diketik, tetapi nilainya tidak berubah. Emulator Android tidak tersedia di lingkungan ini, jadi tangkapan layar emulator belum dapat dibuat.

### 4. Diagram alur

```text
FormLaporan / ViewModel
  state judul, lokasi, deskripsi
           │ nilai turun
           ▼
       KolomTeks
           │ onValueChange(nilai baru) naik
           ▼
FormLaporan / ViewModel memperbarui state
```

## Bagian 3 — ViewModel dan MVVM

### 1. UiState, ViewModel, dan Screen

- `presentation/FormLaporanViewModel.kt`: `FormLaporanUiState` dan `FormLaporanViewModel`.
- `ui/FormLaporanScreen.kt`: screen mengamati `StateFlow` dengan `collectAsState()`.
- `androidApp/.../MainActivity.kt`: mengambil ViewModel melalui `ViewModelProvider`, sehingga instance yang sama dipakai kembali saat rotasi.

### 2. Validasi judul

```kotlin
fun bisaKirim(): Boolean = _uiState.value.judul.trim().length >= 3
```

Jika hasilnya `false`, `kirim()` mengisi `pesanGalatJudul` dengan `"Judul minimal tiga huruf."`, lalu screen menampilkan pesan tersebut di bawah kolom judul.

### 3. Contoh StateFlow untuk Kotlin Playground

```kotlin
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

fun main() = runBlocking {
    val status = MutableStateFlow("Baru")
    val pengamat = launch {
        status.take(3).collect { println(it) }
    }

    yield()
    status.value = "Diproses"
    yield()
    status.value = "Selesai"
    pengamat.join()
}
```

Keluaran: `Baru`, `Diproses`, `Selesai`. Jika dua nilai terakhir ditukar, keluarannya menjadi `Baru`, `Selesai`, `Diproses`.

### 4. Penyimpanan laporan

`data/PenyimpananLaporan.kt` menyimpan daftar sebagai `StateFlow<List<Laporan>>`. Saat tombol kirim ditekan, ViewModel memanggil `PenyimpananLaporan.simpan(...)`; screen mengamati daftar itu dan menampilkan laporan yang tersimpan.

## Validasi

Tes JVM dijalankan dengan `./gradlew :shared:jvmTest --no-daemon`. Uji rotasi Android perlu dijalankan pada emulator/perangkat setelah Android SDK tersedia.
