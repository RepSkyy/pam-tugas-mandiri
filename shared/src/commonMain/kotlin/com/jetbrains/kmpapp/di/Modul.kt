package com.jetbrains.kmpapp.di

import com.jetbrains.kmpapp.data.Asisten
import com.jetbrains.kmpapp.data.AsistenPalsu
import com.jetbrains.kmpapp.data.PengirimLaporan
import com.jetbrains.kmpapp.data.PengirimLaporanJaringan
import com.jetbrains.kmpapp.data.PenyediaDaftarLaporan

import com.jetbrains.kmpapp.data.SumberLaporanJaringan
import com.jetbrains.kmpapp.presentation.AsistenViewModel
import com.jetbrains.kmpapp.presentation.DaftarViewModel
import com.jetbrains.kmpapp.presentation.DetailViewModel
import com.jetbrains.kmpapp.presentation.FormLaporanViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

fun dataModule(asisten: Asisten = AsistenPalsu()) = module {
    single { SumberLaporanJaringan() }
    single<PenyediaDaftarLaporan> { get<SumberLaporanJaringan>() }
    single<PengirimLaporan> { PengirimLaporanJaringan(get()) }
    single<Asisten> { asisten }
}

fun uiModule() = module {
    viewModel { DaftarViewModel(get()) }
    viewModel { DetailViewModel() }
    viewModel { FormLaporanViewModel(get()) }
    viewModel { AsistenViewModel(get()) }
}
