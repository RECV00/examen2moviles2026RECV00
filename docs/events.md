# Estrategia Basada en Eventos - Panini Support

## Objetivo
Lograr una interfaz reactiva donde los cambios realizados en una pantalla se reflejen automáticamente en otras, sin necesidad de recargas manuales o acoplamiento directo entre ViewModels.

## Implementación: TicketEventBus
Se utiliza un `SharedFlow` global para propagar eventos de dominio.

```kotlin
sealed class TicketEvent {
    data class TicketCreated(val ticket: Ticket) : TicketEvent()
    data class PriorityChanged(val ticketId: String, val newPriority: Priority) : TicketEvent()
}
```

## Escenarios Implementados
1.  **Creación de Tickets**: Al guardar un ticket en `CreateTicketScreen`, se emite `TicketCreated`. El `TicketListViewModel` recibe el evento y actualiza su lista en tiempo real.
2.  **Actualización de Prioridad**: Al cambiar la prioridad en el detalle, se emite `PriorityChanged`. El listado principal reacciona, actualiza el item y re-ordena la lista (Prioridad Alta primero).

## Beneficios
- **Desacoplamiento**: La pantalla de creación no conoce a la pantalla de listado.
- **Reactividad**: La UI siempre está sincronizada con el estado global de la aplicación.
- **Simplicidad**: Evita el uso de callbacks complejos o paso de datos manual entre rutas de navegación.
