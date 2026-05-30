package com.example.examen_2_moviles_2026_recv00.data.repository

import com.example.examen_2_moviles_2026_recv00.domain.model.Priority
import com.example.examen_2_moviles_2026_recv00.domain.model.Status
import com.example.examen_2_moviles_2026_recv00.domain.model.Ticket
import kotlinx.coroutines.flow.Flow

interface TicketRepository {
    suspend fun getTickets(): List<Ticket>
    suspend fun createTicket(title: String, description: String, supplier: String, category: String, priority: Priority): Ticket
    suspend fun updatePriority(ticketId: String, priority: Priority)
    suspend fun updateStatus(ticketId: String, status: Status)
}
