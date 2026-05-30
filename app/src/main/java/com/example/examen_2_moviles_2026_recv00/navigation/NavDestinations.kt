package com.example.examen_2_moviles_2026_recv00.navigation

sealed class NavDestinations(val route: String) {
    object Login : NavDestinations("login")
    object TicketList : NavDestinations("tickets")
    object TicketDetail : NavDestinations("ticket/{ticketId}") {
        fun createRoute(ticketId: String) = "ticket/$ticketId"
    }
    object CreateTicket : NavDestinations("create_ticket")
}
