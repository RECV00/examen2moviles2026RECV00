package com.example.examen_2_moviles_2026_recv00.core

import android.content.SharedPreferences
import androidx.compose.runtime.mutableStateOf

object FeatureFlags {
    private lateinit var prefs: SharedPreferences

    // Mutable state for UI reactivity
    val ticketCreationEnabled = mutableStateOf(true)
    val priorityUpdateEnabled = mutableStateOf(true)
    val showSupplierFilter = mutableStateOf(false)
    val adminPanelEnabled = mutableStateOf(true)

    fun initialize(preferences: SharedPreferences) {
        prefs = preferences
        // Load values from SharedPreferences on app start
        ticketCreationEnabled.value = prefs.getBoolean("TICKET_CREATION_ENABLED", true)
        priorityUpdateEnabled.value = prefs.getBoolean("PRIORITY_UPDATE_ENABLED", true)
        showSupplierFilter.value = prefs.getBoolean("SHOW_SUPPLIER_FILTER", false)
        adminPanelEnabled.value = prefs.getBoolean("ADMIN_PANEL_ENABLED", true)
    }

    fun updateTicketCreation(enabled: Boolean) {
        ticketCreationEnabled.value = enabled
        prefs.edit().putBoolean("TICKET_CREATION_ENABLED", enabled).apply()
    }

    fun updatePriorityUpdate(enabled: Boolean) {
        priorityUpdateEnabled.value = enabled
        prefs.edit().putBoolean("PRIORITY_UPDATE_ENABLED", enabled).apply()
    }

    fun updateShowSupplierFilter(enabled: Boolean) {
        showSupplierFilter.value = enabled
        prefs.edit().putBoolean("SHOW_SUPPLIER_FILTER", enabled).apply()
    }

    fun updateAdminPanel(enabled: Boolean) {
        adminPanelEnabled.value = enabled
        prefs.edit().putBoolean("ADMIN_PANEL_ENABLED", enabled).apply()
    }

    // Convenience getters
    val TICKET_CREATION_ENABLED: Boolean get() = ticketCreationEnabled.value
    val PRIORITY_UPDATE_ENABLED: Boolean get() = priorityUpdateEnabled.value
    val SHOW_SUPPLIER_FILTER: Boolean get() = showSupplierFilter.value
    val ADMIN_PANEL_ENABLED: Boolean get() = adminPanelEnabled.value
}
