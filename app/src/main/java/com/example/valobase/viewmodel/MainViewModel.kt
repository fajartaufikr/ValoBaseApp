package com.example.valobase.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.valobase.data.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<AgentState>(AgentState.Loading)
    val uiState: StateFlow<AgentState> = _uiState.asStateFlow()

    init {
        fetchAgents()
    }

    private fun fetchAgents() {
        viewModelScope.launch {
            _uiState.value = AgentState.Loading
            try {
                val response = RetrofitClient.apiService.getAgents()
                _uiState.value = AgentState.Success(response.data)
            } catch (e: Exception) {
                _uiState.value = AgentState.Error("Gagal memuat data: ${e.localizedMessage}")
            }
        }
    }
}