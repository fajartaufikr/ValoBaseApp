package com.example.valobase.data

import retrofit2.http.GET

interface ApiService {
    // Menambahkan &language=id-ID di bagian akhir untuk meminta respons berbahasa Indonesia
    @GET("v1/agents?isPlayableCharacter=true&language=id-ID")
    suspend fun getAgents(): AgentResponse
}