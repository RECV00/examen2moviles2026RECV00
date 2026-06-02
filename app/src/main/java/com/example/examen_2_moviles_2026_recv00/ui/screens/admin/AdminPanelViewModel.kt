package com.example.examen_2_moviles_2026_recv00.ui.screens.admin

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.examen_2_moviles_2026_recv00.core.FeatureFlags

class AdminPanelViewModel : ViewModel() {
    
    val ticketCreationEnabled = mutableStateOf(FeatureFlags.TICKET_CREATION_ENABLED)
    val priorityUpdateEnabled = mutableStateOf(FeatureFlags.PRIORITY_UPDATE_ENABLED)
    val showSupplierFilter = mutableStateOf(FeatureFlags.SHOW_SUPPLIER_FILTER)
    val adminPanelEnabled = mutableStateOf(FeatureFlags.ADMIN_PANEL_ENABLED)

    fun toggleTicketCreation() {
        ticketCreationEnabled.value = !ticketCreationEnabled.value
        FeatureFlags.updateTicketCreation(ticketCreationEnabled.value)
    }

    fun togglePriorityUpdate() {
        priorityUpdateEnabled.value = !priorityUpdateEnabled.value
        FeatureFlags.updatePriorityUpdate(priorityUpdateEnabled.value)
    }

    fun toggleShowSupplierFilter() {
        showSupplierFilter.value = !showSupplierFilter.value
        FeatureFlags.updateShowSupplierFilter(showSupplierFilter.value)
    }

    fun toggleAdminPanel() {
        adminPanelEnabled.value = !adminPanelEnabled.value
        FeatureFlags.updateAdminPanel(adminPanelEnabled.value)
    }
}
