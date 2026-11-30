# PAM Tugas Mandiri

Aplikasi Kotlin Multiplatform sederhana untuk tugas sebelum Pertemuan 2.

Aplikasi menampilkan sapaan, NIM, dan platform yang terdeteksi melalui deklarasi `expect`/`actual`.

## Menjalankan aplikasi desktop

Di Windows, jalankan:

```powershell
.\gradlew.bat :desktopApp:run
```

## Tangkapan layar

![Aplikasi KMP berjalan di desktop](screenshots/app-desktop.png)

## Implementasi platform

- Deklarasi bersama: `shared/src/commonMain/kotlin/com/jetbrains/kmpapp/Platform.kt`
- Implementasi desktop/JVM: `shared/src/jvmMain/kotlin/com/jetbrains/kmpapp/Platform.jvm.kt`
- UI bersama: `shared/src/commonMain/kotlin/com/jetbrains/kmpapp/App.kt`
