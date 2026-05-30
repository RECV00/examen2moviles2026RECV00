package com.example.examen_2_moviles_2026_recv00.ui.screens.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.examen_2_moviles_2026_recv00.data.repository.AuthRepository
import com.example.examen_2_moviles_2026_recv00.ui.core.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class LoginViewModel(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<String>>(UiState.Success(""))
    val uiState: StateFlow<UiState<String>> = _uiState

    fun login(email: String, password: String, onSuccess: () -> Unit) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            val result = authRepository.login(email, password)
            if (result.isSuccess) {
                _uiState.value = UiState.Success(result.getOrThrow())
                onSuccess()
            } else {
                _uiState.value = UiState.Error(result.exceptionOrNull()?.message ?: "Error desconocido")
            }
        }
    }
}
