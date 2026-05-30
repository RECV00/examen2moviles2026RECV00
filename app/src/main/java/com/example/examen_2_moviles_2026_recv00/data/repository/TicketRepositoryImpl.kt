package com.example.examen_2_moviles_2026_recv00.data.repository

import com.example.examen_2_moviles_2026_recv00.data.remote.ApiService
import com.example.examen_2_moviles_2026_recv00.data.remote.model.TicketCreateDto
import com.example.examen_2_moviles_2026_recv00.domain.model.Priority
import com.example.examen_2_moviles_2026_recv00.domain.model.Status
import com.example.examen_2_moviles_2026_recv00.domain.model.Ticket

class TicketRepositoryImpl(
    private val apiService: ApiService
) : TicketRepository {

    override suspend fun getTickets(): List<Ticket> {
        return apiService.getTickets().map { dto ->
            Ticket(
                id = dto.id,
                title = dto.title,
                description = dto.description,
                priority = Priority.valueOf(dto.priority),
                status = Status.valueOf(dto.status),
                supplier = dto.supplier,
                category = dto.category,
                createdAt = dto.createdAt
            )
        }
    }

    override suspend fun createTicket(
        title: String,
        description: String,
        supplier: String,
        category: String,
        priority: Priority
    ): Ticket {
        val dto = TicketCreateDto(
            title = title,
            description = description,
            supplier = supplier,
            category = category,
            priority = priority.name
        )
        val response = apiService.createTicket(dto)
        return Ticket(
            id = response.id,
            title = response.title,
            description = response.description,
            priority = Priority.valueOf(response.priority),
            status = Status.valueOf(response.status),
            supplier = response.supplier,
            category = response.category,
            createdAt = response.createdAt
        )
    }

    override suspend fun updatePriority(ticketId: String, priority: Priority) {
        apiService.updatePriority(ticketId, mapOf("priority" to priority.name))
    }

    override suspend fun updateStatus(ticketId: String, status: Status) {
        apiService.updateStatus(ticketId, mapOf("status" to status.name))
    }
}
