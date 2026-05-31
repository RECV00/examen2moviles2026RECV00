package com.example.examen_2_moviles_2026_recv00.ui.screens.tickets

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.examen_2_moviles_2026_recv00.core.FeatureFlags
import com.example.examen_2_moviles_2026_recv00.domain.model.Ticket
import com.example.examen_2_moviles_2026_recv00.ui.components.TicketItem
import com.example.examen_2_moviles_2026_recv00.ui.core.UiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TicketListScreen(
    viewModel: TicketListViewModel,
    onCreateTicket: () -> Unit,
    onTicketDetail: (Ticket) -> Unit,
    onAdminClick: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tickets de Soporte") },
                actions = {
                    if (FeatureFlags.ADMIN_PANEL_ENABLED) {
                        IconButton(onClick = onAdminClick) {
                            Icon(Icons.Default.Settings, contentDescription = "Panel de Administración")
                        }
                    }
                }
            )
        },
        floatingActionButton = {
            if (FeatureFlags.TICKET_CREATION_ENABLED) {
                FloatingActionButton(onClick = onCreateTicket) {
                    Icon(Icons.Default.Add, contentDescription = "Nuevo Ticket")
                }
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
        ) {
            when (val state = uiState) {
                is UiState.Loading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }
                is UiState.Success -> {
                    if (state.data.isEmpty()) {
                        Text(
                            text = "No hay tickets registrados",
                            modifier = Modifier.align(Alignment.Center)
                        )
                    } else {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(16.dp)
                        ) {
                            items(state.data) { ticket ->
                                TicketItem(
                                    ticket = ticket,
                                    onClick = { onTicketDetail(ticket) }
                                )
                            }
                        }
                    }
                }
                is UiState.Error -> {
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(text = state.message, color = MaterialTheme.colorScheme.error)
                        Button(onClick = { viewModel.loadTickets() }) {
                            Text("Reintentar")
                        }
                    }
                }
            }
        }
    }
}
