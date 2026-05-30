package com.example.examen_2_moviles_2026_recv00.ui.screens.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.examen_2_moviles_2026_recv00.core.FeatureFlags
import com.example.examen_2_moviles_2026_recv00.domain.model.Priority
import com.example.examen_2_moviles_2026_recv00.domain.model.Status
import com.example.examen_2_moviles_2026_recv00.domain.model.Ticket
import com.example.examen_2_moviles_2026_recv00.ui.core.UiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TicketDetailScreen(
    viewModel: TicketDetailViewModel,
    ticket: Ticket,
    onNavigateBack: () -> Unit
) {
    var selectedPriority by remember { mutableStateOf(ticket.priority) }
    var selectedStatus by remember { mutableStateOf(ticket.status) }
    
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.setTicket(ticket)
    }

    LaunchedEffect(uiState) {
        if (uiState is UiState.Success) {
            val updatedTicket = (uiState as UiState.Success<Ticket>).data
            selectedPriority = updatedTicket.priority
            selectedStatus = updatedTicket.status
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalles del Ticket") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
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
                    val currentTicket = state.data
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        // ID
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surfaceVariant
                            )
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text("ID", style = MaterialTheme.typography.labelSmall)
                                Text(currentTicket.id, style = MaterialTheme.typography.bodyMedium)
                            }
                        }

                        // Title
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text("Título", style = MaterialTheme.typography.labelSmall)
                                Text(
                                    currentTicket.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        // Description
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text("Descripción", style = MaterialTheme.typography.labelSmall)
                                Text(
                                    currentTicket.description,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }

                        // Supplier and Category
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Card(
                                modifier = Modifier
                                    .weight(1f)
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Text("Proveedor", style = MaterialTheme.typography.labelSmall)
                                    Text(
                                        currentTicket.supplier,
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }
                            }
                            Card(
                                modifier = Modifier
                                    .weight(1f)
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Text("Categoría", style = MaterialTheme.typography.labelSmall)
                                    Text(
                                        currentTicket.category,
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }
                            }
                        }

                        // Created date
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text("Creado", style = MaterialTheme.typography.labelSmall)
                                Text(
                                    currentTicket.createdAt,
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }

                        Divider(modifier = Modifier.padding(vertical = 8.dp))

                        // Priority selector
                        if (FeatureFlags.PRIORITY_UPDATE_ENABLED) {
                            Card(modifier = Modifier.fillMaxWidth()) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Text(
                                        "Prioridad",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(top = 8.dp),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Priority.values().forEach { p ->
                                            FilterChip(
                                                selected = selectedPriority == p,
                                                onClick = {
                                                    selectedPriority = p
                                                    viewModel.updatePriority(currentTicket.id, p)
                                                },
                                                label = { Text(p.name) },
                                                modifier = Modifier.weight(1f)
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        // Status selector
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    "Estado",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(top = 8.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Status.values().forEach { s ->
                                        ElevatedFilterChip(
                                            selected = selectedStatus == s,
                                            onClick = {
                                                selectedStatus = s
                                                viewModel.updateStatus(currentTicket.id, s)
                                            },
                                            label = {
                                                Text(
                                                    s.name,
                                                    modifier = Modifier.fillMaxWidth()
                                                )
                                            },
                                            modifier = Modifier.fillMaxWidth()
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }
                is UiState.Error -> {
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = state.message,
                            color = MaterialTheme.colorScheme.error
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(onClick = onNavigateBack) {
                            Text("Volver")
                        }
                    }
                }
                null -> {}
            }
        }
    }
}
