# Flujo del Sistema

## Inicio de la Aplicación

```
PaniniApplication.onCreate()
    -> AppContainer instanciado (base de datos, retrofit, repositorios, bus de eventos)
    -> MainActivity lanzado
        -> AppNavHost renderizado
            -> NavHost inicia en LoginScreen
```

---

## Flujo de Autenticación

```
LoginScreen
    -> El usuario ingresa credenciales
    -> LoginViewModel.login(email, password)
        -> AuthRepository.login()  [mock: siempre tiene éxito]
        -> AuthSession.save(token, userId)
        -> emite LoginSuccess
    -> NavHost navega a TicketListScreen
```

`AuthSession` mantiene la sesión activa en memoria. Si la sesión es nula, el NavHost
redirige a `LoginScreen` al iniciar.

---

## Flujo de Listado de Tickets

```
TicketListScreen aparece
    -> TicketListViewModel.init()
        -> repository.getTickets()  [retorna lista mock ordenada por prioridad]
        -> uiState = Success(tickets)
        -> se suscribe a TicketEventBus
    -> LazyColumn renderiza tarjetas de tickets
    -> El usuario toca una tarjeta
        -> NavHost navega a TicketDetailScreen(ticketId)
    -> El usuario toca el FAB (si TICKET_CREATION_ENABLED)
        -> NavHost navega a CreateTicketScreen
```

---

## Flujo de Creación de Tickets

```
CreateTicketScreen
    -> El usuario completa: título, descripción, proveedor, categoría, prioridad
    -> CreateTicketViewModel.submit()
        -> valida campos
        -> repository.createTicket(dto)  [mock: genera ID, retorna ticket]
        -> TicketEventBus.emit(TicketCreated(ticket))
        -> NavHost popBackStack (regresa a la lista)

TicketListViewModel (ejecutándose en background)
    -> recibe evento TicketCreated
    -> prepende ticket a la lista actual
    -> uiState = Success(updatedList)
    -> LazyColumn se recompone
```

---

## Flujo de Actualización de Prioridad

```
TicketDetailScreen
    -> Muestra información completa del ticket
    -> El usuario selecciona nueva prioridad (si PRIORITY_UPDATE_ENABLED)
    -> TicketDetailViewModel.updatePriority(ticketId, newPriority)
        -> repository.updatePriority()  [mock: actualiza almacén en memoria]
        -> TicketEventBus.emit(PriorityChanged(ticketId, newPriority))

TicketListViewModel (ejecutándose en background)
    -> recibe evento PriorityChanged
    -> actualiza la prioridad del ticket en la lista
    -> reordena la lista: HIGH -> MEDIUM -> LOW
    -> uiState = Success(sortedList)
    -> LazyColumn se recompone con nuevo orden
```

---

## Resumen del Flujo de Datos

```
Capa de UI (Composables)
    |   observa StateFlow mediante collectAsStateWithLifecycle()
    v
ViewModel
    |   llama funciones del repositorio
    |   emite/recibe eventos de TicketEventBus
    v
Repositorio
    |   decide fuente: remota (mock) o local (caché Room)
    v
Remote (MockInterceptor / future real API)
Local  (Room database, used for offline cache)
```

The Repository is the only component that accesses both data sources.
ViewModels never call DAO or ApiService directly.

---

## Error Handling

Each ViewModel wraps repository calls in a try-catch inside `viewModelScope.launch`.
On exception, `uiState` is set to `Error(message)`.
The Composable renders an error card with a retry button that re-calls the ViewModel function.

Loading state is set to `Loading` before the repository call and replaced by
`Success` or `Error` on completion.
