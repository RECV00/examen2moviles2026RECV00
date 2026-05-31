package com.example.examen_2_moviles_2026_recv00.ui

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.examen_2_moviles_2026_recv00.PaniniApplication
import com.example.examen_2_moviles_2026_recv00.ui.screens.admin.AdminPanelViewModel
import com.example.examen_2_moviles_2026_recv00.ui.screens.create.CreateTicketViewModel
import com.example.examen_2_moviles_2026_recv00.ui.screens.detail.TicketDetailViewModel
import com.example.examen_2_moviles_2026_recv00.ui.screens.login.LoginViewModel
import com.example.examen_2_moviles_2026_recv00.ui.screens.tickets.TicketListViewModel

object AppViewModelProvider {
    val Factory = viewModelFactory {
        initializer {
            LoginViewModel(paniniApplication().container.authRepository)
        }
        initializer {
            TicketListViewModel(paniniApplication().container.ticketRepository)
        }
        initializer {
            CreateTicketViewModel(paniniApplication().container.ticketRepository)
        }
        initializer {
            TicketDetailViewModel(paniniApplication().container.ticketRepository)
        }
        initializer {
            AdminPanelViewModel()
        }
    }
}

fun CreationExtras.paniniApplication(): PaniniApplication =
    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as PaniniApplication)
