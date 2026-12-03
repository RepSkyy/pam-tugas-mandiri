# PAM Tugas Mandiri

Aplikasi Kotlin Multiplatform untuk latihan sebelum Pertemuan 3. UI menampilkan sapaan, NIM, dan platform melalui deklarasi `expect`/`actual`; latihan model laporan, coroutine, dan Flow ada di modul `shared`.

Catatan pengerjaan dan hasil pengukuran: [docs/pertemuan-3.md](docs/pertemuan-3.md).

## Menjalankan aplikasi Android

Di Windows, hubungkan perangkat Android dengan USB debugging atau jalankan emulator, lalu jalankan:

```powershell
.\gradlew.bat :androidApp:installDebug
```

Untuk hanya membuat APK debug:

```powershell
.\gradlew.bat :androidApp:assembleDebug
```

Target desktop/JVM tetap tersedia sebagai target alternatif:

```powershell
.\gradlew.bat :desktopApp:run
```

## Tangkapan layar

Berikut tangkapan layar aplikasi yang dijalankan pada target desktop/JVM; UI Android menggunakan UI bersama yang sama.

![Aplikasi KMP berjalan di desktop](screenshots/app-desktop.png)

## Implementasi platform

- Deklarasi bersama: `shared/src/commonMain/kotlin/com/jetbrains/kmpapp/Platform.kt`
- Implementasi Android: `shared/src/androidMain/kotlin/com/jetbrains/kmpapp/Platform.android.kt`
- Implementasi desktop/JVM: `shared/src/jvmMain/kotlin/com/jetbrains/kmpapp/Platform.jvm.kt`
- Activity Android: `androidApp/src/main/kotlin/com/jetbrains/kmpapp/MainActivity.kt`
- UI bersama: `shared/src/commonMain/kotlin/com/jetbrains/kmpapp/App.kt`
