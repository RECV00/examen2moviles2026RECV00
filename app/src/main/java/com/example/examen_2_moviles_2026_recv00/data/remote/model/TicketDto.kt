package com.example.examen_2_moviles_2026_recv00.data.remote.model

data class TicketDto(
    val id: String,
    val title: String,
    val description: String,
    val priority: String,
    val status: String,
    val supplier: String,
    val category: String,
    val createdAt: String
)

data class TicketCreateDto(
    val title: String,
    val description: String,
    val supplier: String,
    val category: String,
    val priority: String
)
