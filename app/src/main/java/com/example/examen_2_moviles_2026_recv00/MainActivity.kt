package com.example.examen_2_moviles_2026_recv00

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.examen_2_moviles_2026_recv00.domain.model.Ticket
import com.example.examen_2_moviles_2026_recv00.navigation.NavDestinations
import com.example.examen_2_moviles_2026_recv00.ui.AppViewModelProvider
import com.example.examen_2_moviles_2026_recv00.ui.screens.admin.AdminPanelScreen
import com.example.examen_2_moviles_2026_recv00.ui.screens.create.CreateTicketScreen
import com.example.examen_2_moviles_2026_recv00.ui.screens.detail.TicketDetailScreen
import com.example.examen_2_moviles_2026_recv00.ui.screens.login.LoginScreen
import com.example.examen_2_moviles_2026_recv00.ui.screens.tickets.TicketListScreen
import com.example.examen_2_moviles_2026_recv00.ui.theme.Examen2moviles2026RECV00Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Examen2moviles2026RECV00Theme {
                PaniniApp()
            }
        }
    }
}

@Composable
fun PaniniApp() {
    val navController = rememberNavController()
    val selectedTicket = remember { mutableStateOf<Ticket?>(null) }

    NavHost(
        navController = navController,
        startDestination = NavDestinations.Login.route
    ) {
        composable(NavDestinations.Login.route) {
            LoginScreen(
                viewModel = viewModel(factory = AppViewModelProvider.Factory),
                onLoginSuccess = {
                    navController.navigate(NavDestinations.TicketList.route) {
                        popUpTo(NavDestinations.Login.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(NavDestinations.TicketList.route) {
            TicketListScreen(
                viewModel = viewModel(factory = AppViewModelProvider.Factory),
                onCreateTicket = {
                    navController.navigate(NavDestinations.CreateTicket.route)
                },
                onTicketDetail = { ticket ->
                    selectedTicket.value = ticket
                    navController.navigate("ticket_detail")
                },
                onAdminClick = {
                    navController.navigate("admin_panel")
                }
            )
        }
        
        composable(NavDestinations.CreateTicket.route) {
            CreateTicketScreen(
                viewModel = viewModel(factory = AppViewModelProvider.Factory),
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable("ticket_detail") {
            selectedTicket.value?.let { ticket ->
                TicketDetailScreen(
                    viewModel = viewModel(factory = AppViewModelProvider.Factory),
                    ticket = ticket,
                    onNavigateBack = {
                        selectedTicket.value = null
                        navController.popBackStack()
                    }
                )
            }
        }

        composable("admin_panel") {
            AdminPanelScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
