package com.example.examen_2_moviles_2026_recv00.ui.screens.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.examen_2_moviles_2026_recv00.data.repository.TicketRepository
import com.example.examen_2_moviles_2026_recv00.domain.events.TicketEvent
import com.example.examen_2_moviles_2026_recv00.domain.events.TicketEventBus
import com.example.examen_2_moviles_2026_recv00.domain.model.Priority
import com.example.examen_2_moviles_2026_recv00.domain.model.Status
import com.example.examen_2_moviles_2026_recv00.domain.model.Ticket
import com.example.examen_2_moviles_2026_recv00.ui.core.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class TicketDetailViewModel(
    private val ticketRepository: TicketRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<Ticket>?>(null)
    val uiState: StateFlow<UiState<Ticket>?> = _uiState

    fun updatePriority(ticketId: String, priority: Priority) {
        viewModelScope.launch {
            try {
                ticketRepository.updatePriority(ticketId, priority)
                val currentTicket = (_uiState.value as? UiState.Success)?.data
                if (currentTicket != null) {
                    _uiState.value = UiState.Success(currentTicket.copy(priority = priority))
                    TicketEventBus.emit(TicketEvent.PriorityChanged(ticketId, priority))
                }
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message ?: "Error al actualizar prioridad")
            }
        }
    }

    fun updateStatus(ticketId: String, status: Status) {
        viewModelScope.launch {
            try {
                ticketRepository.updateStatus(ticketId, status)
                val currentTicket = (_uiState.value as? UiState.Success)?.data
                if (currentTicket != null) {
                    _uiState.value = UiState.Success(currentTicket.copy(status = status))
                    TicketEventBus.emit(TicketEvent.StatusChanged(ticketId, status))
                }
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message ?: "Error al actualizar estado")
            }
        }
    }

    fun setTicket(ticket: Ticket) {
        _uiState.value = UiState.Success(ticket)
    }
}
