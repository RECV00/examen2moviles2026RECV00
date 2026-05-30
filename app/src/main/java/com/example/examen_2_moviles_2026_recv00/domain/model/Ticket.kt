package com.example.examen_2_moviles_2026_recv00.domain.model

data class Ticket(
    val id: String,
    val title: String,
    val description: String,
    val priority: Priority,
    val status: Status,
    val supplier: String,
    val category: String,
    val createdAt: String
)
