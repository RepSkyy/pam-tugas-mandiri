package com.jetbrains.kmpapp.data

import kotlinx.serialization.Serializable

@Serializable
data class Skema(
    val type: String,
    val properties: Map<String, Skema>? = null,
    val required: List<String>? = null,
    val description: String? = null,
)

val SKEMA_SARAN = Skema(
    type = "OBJECT",
    properties = mapOf(
        "judul" to Skema("STRING", description = "Judul singkat yang sesuai untuk laporan."),
        "kategori" to Skema("STRING", description = "Kategori masalah yang paling sesuai."),
        "saran" to Skema("STRING", description = "Saran langkah aman dan praktis."),
        "catatan" to Skema("STRING", description = "Informasi yang masih perlu diverifikasi."),
    ),
    required = listOf("judul", "kategori", "saran", "catatan"),
)

@Serializable
data class SaranLaporan(
    val judul: String,
    val kategori: String,
    val saran: String,
    val catatan: String,
)

@Serializable
data class GeminiDto(
    val candidates: List<GeminiCandidate> = emptyList(),
)

@Serializable
data class GeminiCandidate(
    val content: GeminiContent? = null,
)

@Serializable
data class GeminiContent(
    val parts: List<GeminiPart> = emptyList(),
)

@Serializable
data class GeminiPart(
    val text: String? = null,
)

@Serializable
data class GeminiRequest(
    val contents: List<GeminiContent>,
    val generationConfig: GeminiGenerationConfig,
)

@Serializable
data class GeminiGenerationConfig(
    val responseMimeType: String,
    val responseSchema: Skema,
)
