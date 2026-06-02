package com.example.examen_2_moviles_2026_recv00.ui.screens.admin

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminPanelScreen(
    viewModel: AdminPanelViewModel = viewModel(),
    onBackClick: () -> Unit
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Panel de Administración") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Atrás")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Text(
                "Configuración de Feature Flags",
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            // Feature Flag: Creación de Tickets
            FeatureFlagToggle(
                label = "Creación de Tickets",
                description = "Habilitar/deshabilitar la capacidad de crear nuevos tickets",
                isEnabled = viewModel.ticketCreationEnabled.value,
                onToggle = { viewModel.toggleTicketCreation() }
            )

            // Feature Flag: Actualizar Prioridad
            FeatureFlagToggle(
                label = "Actualizar Prioridad",
                description = "Habilitar/deshabilitar la capacidad de actualizar la prioridad del ticket",
                isEnabled = viewModel.priorityUpdateEnabled.value,
                onToggle = { viewModel.togglePriorityUpdate() }
            )

            // Feature Flag: Filtro de Proveedor
            FeatureFlagToggle(
                label = "Filtro de Proveedor",
                description = "Mostrar/ocultar filtro de proveedor en la lista de tickets",
                isEnabled = viewModel.showSupplierFilter.value,
                onToggle = { viewModel.toggleShowSupplierFilter() }
            )

            // Feature Flag: Acceso a Panel de Admin
            FeatureFlagToggle(
                label = "Acceso a Panel de Admin",
                description = "Habilitar/deshabilitar acceso al panel de administración",
                isEnabled = viewModel.adminPanelEnabled.value,
                onToggle = { viewModel.toggleAdminPanel() }
            )

            Text(
                "Los cambios se guardan automáticamente",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.outline,
                modifier = Modifier.padding(top = 16.dp)
            )
        }
    }
}

@Composable
private fun FeatureFlagToggle(
    label: String,
    description: String,
    isEnabled: Boolean,
    onToggle: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(end = 16.dp)
        ) {
            Text(
                label,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
            )
            Text(
                description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.outline,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
        Switch(
            checked = isEnabled,
            onCheckedChange = { onToggle() }
        )
    }
}
