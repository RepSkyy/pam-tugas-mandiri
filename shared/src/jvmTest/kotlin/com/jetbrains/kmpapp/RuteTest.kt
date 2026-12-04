package com.jetbrains.kmpapp

import kotlinx.serialization.serializer
import kotlin.test.Test
import kotlin.test.assertEquals

class RuteTest {
    @Test
    fun semuaRuteBisaDiserialisasiUntukNavigation() {
        val serializers = listOf(
            serializer<Rute.Daftar>(),
            serializer<Rute.Detail>(),
            serializer<Rute.Lapor>(),
            serializer<Rute.Profil>(),
            serializer<Rute.Demo>(),
        )

        assertEquals(5, serializers.size)
    }
}
