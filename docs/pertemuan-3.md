# Catatan Pertemuan 3

## Bagian 1 — Memodelkan laporan dengan aman

Model berada di `shared/src/commonMain/kotlin/com/jetbrains/kmpapp/model/Laporan.kt`.

`Laporan` memiliki `id`, `judul`, `lokasi`, `deskripsi`, `fotoUrl`, dan `status`. Semua kolom selain `fotoUrl` wajib ada. `fotoUrl` nullable (`String?`), karena laporan boleh tidak memiliki foto. `adaFoto()` menggunakan `!fotoUrl.isNullOrBlank()`, jadi tidak membutuhkan `!!` dan URL kosong juga tidak dianggap foto.

`StatusLaporan` memiliki `Diajukan`, `Diproses`, `Selesai`, dan `Ditolak(alasan)`. `label()` menangani semua varian, sementara `ringkas()` menyusun judul, lokasi, dan label status.

Untuk entitas laporan dalam tema kelompok, kolom yang boleh kosong adalah `fotoUrl`; identitas, judul, lokasi, deskripsi, dan status tetap wajib agar laporan bisa dikenali dan ditindaklanjuti.

### Error yang ditemui dan perbaikannya

1. Setelah menambahkan `Ditolak(alasan)`, kompilasi melaporkan: `'when' expression must be exhaustive. Add the 'is Ditolak' branch or an 'else' branch.` Perbaikannya: menambahkan cabang `is StatusLaporan.Ditolak` di `label()` agar alasan penolakan ikut ditampilkan.
2. Saat `map` diletakkan sebelum `filter`, kompilasi melaporkan: `Unresolved reference 'status'.` Penyebabnya, `map { it.status.label() }` mengubah elemen dari `Laporan` menjadi `String`. Perbaikannya: lakukan `filter` saat elemen masih `Laporan`, baru ubah dengan `map` menjadi `String`.

## Bagian 2 — Coroutines

Contoh berada di `shared/src/commonMain/kotlin/com/jetbrains/kmpapp/coroutines/PemuatanLaporan.kt`. `ambilRiwayat()` menunggu 1.500 ms dan `ambilRingkasan()` menunggu 300 ms.

Pengukuran tes JVM pada satu eksekusi:

- Bersamaan: **1.601 ms**
- Berurutan: **2.041 ms**

Angka aktual bisa berubah karena beban mesin. Secara teori, tugas bersamaan menunggu kira-kira durasi terlama (1.500 ms), sedangkan tugas berurutan menambahkan kedua waktu tunda (1.500 + 300 = 1.800 ms).

Bentuk satu baris yang langsung menunggu hasil adalah `val riwayat = async { ambilRiwayat() }.await()`. Jika baris seperti itu diikuti `async { ambilRingkasan() }.await()`, coroutine kedua baru dibuat setelah yang pertama selesai; karena itu durasinya kembali mendekati 1.800 ms.

`muatDetail()` menggunakan `withContext(Dispatchers.IO)`. `delay(200)` di dalamnya hanya simulasi waktu tunggu; pada implementasi nyata, isi blok tersebut diganti dengan pemanggilan repository atau I/O yang sebenarnya.

## Bagian 3 — Flow

Contoh berada di `shared/src/commonMain/kotlin/com/jetbrains/kmpapp/flow/SumberLaporanPalsu.kt`. `pantau()` memancarkan tiga salinan laporan memakai `copy(status = ...)`: `Diajukan`, `Diproses`, lalu `Ditolak("Lampiran foto belum jelas")`.

`collect` pertama dan kedua sama-sama menghasilkan:

```text
Diajukan
Diproses
Ditolak: Lampiran foto belum jelas
```

Pengukuran tes JVM: koleksi pertama **555 ms**, koleksi kedua **507 ms**. Flow yang dibuat dengan `flow {}` bersifat cold, sehingga setiap `collect` menjalankan ulang blok dan memancarkan kembali ketiga nilai.

Rantai operator yang benar untuk menghasilkan label penolakan adalah:

```kotlin
aliran
    .filter { it.status is StatusLaporan.Ditolak }
    .map { it.status.label() }
```

`filter` harus lebih dulu karena ia memeriksa `Laporan.status`. Setelah `map`, tipenya sudah `String`, sehingga `filter { it.status ... }` tidak dapat dikompilasi.

## Validasi

Tes dan pengukuran dijalankan dengan:

```bash
./gradlew :shared:jvmTest --no-daemon --info
```
