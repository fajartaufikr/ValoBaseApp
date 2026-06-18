package com.example.valobase.viewmodel

import com.example.valobase.data.Agent

sealed class AgentState {
    object Loading : AgentState()
    data class Success(val data: List<Agent>) : AgentState()
    data class Error(val message: String) : AgentState()
}