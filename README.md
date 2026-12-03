# PAM Tugas Mandiri

Aplikasi Kotlin Multiplatform untuk latihan sebelum Pertemuan 5. Form laporan memakai state hoisting, ViewModel/StateFlow, validasi, dan penyimpanan daftar laporan.

- [Catatan Pertemuan 3](docs/pertemuan-3.md)
- [Catatan Pertemuan 5](docs/pertemuan-5.md)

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

Tangkapan layar UI bersama yang dijalankan pada target desktop/JVM; tampilan Android memakai UI yang sama.

![Form laporan KMP berjalan di desktop](screenshots/app-desktop.png)

## Implementasi platform

- Deklarasi bersama: `shared/src/commonMain/kotlin/com/jetbrains/kmpapp/Platform.kt`
- Implementasi Android: `shared/src/androidMain/kotlin/com/jetbrains/kmpapp/Platform.android.kt`
- Implementasi desktop/JVM: `shared/src/jvmMain/kotlin/com/jetbrains/kmpapp/Platform.jvm.kt`
- Activity Android: `androidApp/src/main/kotlin/com/jetbrains/kmpapp/MainActivity.kt`
- UI bersama: `shared/src/commonMain/kotlin/com/jetbrains/kmpapp/App.kt`
