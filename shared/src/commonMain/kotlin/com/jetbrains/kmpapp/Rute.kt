package com.jetbrains.kmpapp

import kotlinx.serialization.Serializable

sealed interface Rute {
    @Serializable
    data object Daftar : Rute

    @Serializable
    data class Detail(val id: String) : Rute

    @Serializable
    data object Lapor : Rute

    @Serializable
    data object Profil : Rute

    @Serializable
    data object Demo : Rute

    @Serializable
    data object Asisten : Rute
}
