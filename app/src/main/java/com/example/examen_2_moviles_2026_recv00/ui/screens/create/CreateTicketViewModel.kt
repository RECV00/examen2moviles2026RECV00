package com.example.examen_2_moviles_2026_recv00.ui.screens.create

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.examen_2_moviles_2026_recv00.data.repository.TicketRepository
import com.example.examen_2_moviles_2026_recv00.domain.events.TicketEvent
import com.example.examen_2_moviles_2026_recv00.domain.events.TicketEventBus
import com.example.examen_2_moviles_2026_recv00.domain.model.Priority
import com.example.examen_2_moviles_2026_recv00.ui.core.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CreateTicketViewModel(
    private val ticketRepository: TicketRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<Unit>?>(null)
    val uiState: StateFlow<UiState<Unit>?> = _uiState

    fun createTicket(
        title: String,
        description: String,
        supplier: String,
        category: String,
        priority: Priority,
        onSuccess: () -> Unit
    ) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try {
                val ticket = ticketRepository.createTicket(title, description, supplier, category, priority)
                TicketEventBus.emit(TicketEvent.TicketCreated(ticket))
                _uiState.value = UiState.Success(Unit)
                // Wait for the event to be processed in observeEvents()
                kotlinx.coroutines.delay(200)
                onSuccess()
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message ?: "Error al crear el ticket")
            }
        }
    }
}
