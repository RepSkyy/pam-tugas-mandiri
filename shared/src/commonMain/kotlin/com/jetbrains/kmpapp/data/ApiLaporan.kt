package com.jetbrains.kmpapp.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class ApiLaporan(
    private val client: HttpClient,
    private val baseUrl: String = "https://jsonplaceholder.typicode.com",
) {
    suspend fun getSemua(): List<LaporanDto> =
        client.get("$baseUrl/posts").body()

    suspend fun getSatu(id: Int): LaporanDto =
        client.get("$baseUrl/posts/$id").body()

    suspend fun post(laporan: LaporanDto): LaporanDto =
        client.post("$baseUrl/posts") {
            contentType(ContentType.Application.Json)
            setBody(laporan)
        }.body()
}
