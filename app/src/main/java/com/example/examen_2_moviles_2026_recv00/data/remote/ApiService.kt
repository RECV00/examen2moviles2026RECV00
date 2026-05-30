package com.example.examen_2_moviles_2026_recv00.data.remote

import com.example.examen_2_moviles_2026_recv00.data.remote.model.TicketCreateDto
import com.example.examen_2_moviles_2026_recv00.data.remote.model.TicketDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PATCH
import retrofit2.http.Path

interface ApiService {
    @GET("tickets")
    suspend fun getTickets(): List<TicketDto>

    @POST("tickets")
    suspend fun createTicket(@Body ticket: TicketCreateDto): TicketDto

    @PATCH("tickets/{id}/priority")
    suspend fun updatePriority(
        @Path("id") id: String,
        @Body priorityUpdate: Map<String, String>
    )

    @PATCH("tickets/{id}/status")
    suspend fun updateStatus(
        @Path("id") id: String,
        @Body statusUpdate: Map<String, String>
    )
}
