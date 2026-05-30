package com.example.examen_2_moviles_2026_recv00.ui.screens.tickets

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.examen_2_moviles_2026_recv00.data.repository.TicketRepository
import com.example.examen_2_moviles_2026_recv00.domain.events.TicketEvent
import com.example.examen_2_moviles_2026_recv00.domain.events.TicketEventBus
import com.example.examen_2_moviles_2026_recv00.domain.model.Ticket
import com.example.examen_2_moviles_2026_recv00.ui.core.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class TicketListViewModel(
    private val ticketRepository: TicketRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<List<Ticket>>>(UiState.Loading)
    val uiState: StateFlow<UiState<List<Ticket>>> = _uiState

    init {
        loadTickets()
        observeEvents()
    }

    fun loadTickets() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try {
                val tickets = ticketRepository.getTickets()
                _uiState.value = UiState.Success(sortTickets(tickets))
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message ?: "Error al cargar tickets")
            }
        }
    }

    private fun observeEvents() {
        viewModelScope.launch {
            TicketEventBus.events.collectLatest { event ->
                when (event) {
                    is TicketEvent.TicketCreated -> {
                        val currentList = (_uiState.value as? UiState.Success)?.data ?: emptyList()
                        _uiState.value = UiState.Success(sortTickets(listOf(event.ticket) + currentList))
                    }
                    is TicketEvent.PriorityChanged -> {
                        val currentList = (_uiState.value as? UiState.Success)?.data ?: emptyList()
                        val updatedList = currentList.map {
                            if (it.id == event.ticketId) it.copy(priority = event.newPriority) else it
                        }
                        _uiState.value = UiState.Success(sortTickets(updatedList))
                    }
                    is TicketEvent.StatusChanged -> {
                        val currentList = (_uiState.value as? UiState.Success)?.data ?: emptyList()
                        val updatedList = currentList.map {
                            if (it.id == event.ticketId) it.copy(status = event.newStatus) else it
                        }
                        _uiState.value = UiState.Success(sortTickets(updatedList))
                    }
                }
            }
        }
    }

    private fun sortTickets(tickets: List<Ticket>): List<Ticket> {
        return tickets.sortedByDescending { it.priority.level }
    }
}
