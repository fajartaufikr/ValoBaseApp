package com.example.valobase.data

data class AgentResponse(
    val data: List<Agent>
)

data class Agent(
    val displayName: String,
    val description: String,
    val role: Role?,
    // Menangkap gambar
    val displayIcon: String?,
    val fullPortrait: String?
)

data class Role(
    val displayName: String
)