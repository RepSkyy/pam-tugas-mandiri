package com.jetbrains.kmpapp

import com.jetbrains.kmpapp.data.Asisten
import com.jetbrains.kmpapp.data.AsistenPalsu
import com.jetbrains.kmpapp.data.PengirimLaporan
import com.jetbrains.kmpapp.data.PenyediaDaftarLaporan
import com.jetbrains.kmpapp.data.SumberLaporanPalsu
import com.jetbrains.kmpapp.di.uiModule
import com.jetbrains.kmpapp.presentation.AsistenViewModel
import com.jetbrains.kmpapp.presentation.FormLaporanViewModel
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.dsl.module
import kotlin.test.Test
import kotlin.test.assertNotNull

class ModulAplikasiTest {
    @Test
    fun modulUjiMenyediakanViewModel() {
        val modulUji = module {
            single { SumberLaporanPalsu() }
            single<PenyediaDaftarLaporan> { get<SumberLaporanPalsu>() }
            single<PengirimLaporan> { get<SumberLaporanPalsu>() }
            single<Asisten> { AsistenPalsu() }
        }
        val aplikasi = startKoin {
            modules(modulUji, uiModule())
        }

        try {
            assertNotNull(aplikasi.koin.get<FormLaporanViewModel>())
            assertNotNull(aplikasi.koin.get<AsistenViewModel>())
        } finally {
            stopKoin()
        }
    }
}
