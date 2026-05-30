package com.example.examen_2_moviles_2026_recv00.domain.events

import com.example.examen_2_moviles_2026_recv00.domain.model.Priority
import com.example.examen_2_moviles_2026_recv00.domain.model.Status
import com.example.examen_2_moviles_2026_recv00.domain.model.Ticket
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow

sealed class TicketEvent {
    data class TicketCreated(val ticket: Ticket) : TicketEvent()
    data class PriorityChanged(val ticketId: String, val newPriority: Priority) : TicketEvent()
    data class StatusChanged(val ticketId: String, val newStatus: Status) : TicketEvent()
}

object TicketEventBus {
    private val _events = MutableSharedFlow<TicketEvent>()
    val events = _events.asSharedFlow()

    suspend fun emit(event: TicketEvent) {
        _events.emit(event)
    }
}
