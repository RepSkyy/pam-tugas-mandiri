package com.jetbrains.kmpapp

import com.jetbrains.kmpapp.data.LaporanDto
import com.jetbrains.kmpapp.model.artiStatus
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue

private val jsonStrict = Json { ignoreUnknownKeys = false }

class NetworkModelTest {
    @Test
    fun status301BerartiPengalihan() {
        assertEquals("Pengalihan", artiStatus(301))
    }

    @Test
    fun fieldJsonTambahanDitolakJikaIgnoreUnknownKeysMati() {
        val json = """{"userId":1,"id":1,"title":"Uji","body":"Isi","extra":"nilai"}"""

        val error = assertFailsWith<SerializationException> {
            jsonStrict.decodeFromString<LaporanDto>(json)
        }

        println("Error ignoreUnknownKeys=false: ${error.message}")
        assertTrue(error.message.orEmpty().contains("extra"))
    }
}
