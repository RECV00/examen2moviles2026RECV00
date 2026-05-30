# Documentación Técnica

Sistema de Tickets de Soporte Panini — Álbum FIFA World Cup 2026
PoC Interno — Equipo Mobile

---

## Documentos

| Archivo | Contenido |
|---|---|
| [architecture.md](architecture.md) | Decisiones arquitectónicas, estructura de paquetes, inyección de dependencias, estrategia mock, navegación |
| [events.md](events.md) | Comunicación basada en eventos con SharedFlow, ambos escenarios con ejemplos de código |
| [feature-flags.md](feature-flags.md) | Implementación de feature flags, flags activos, guía de extensión |
| [system-flow.md](system-flow.md) | Flujos end-to-end: login, listado de tickets, creación, actualización de prioridad |

Los contratos de API se encuentran en `/contracts/tickets-api.yaml`.

---

## Stack Tecnológico

| Área | Solución |
|---|---|
| UI | Jetpack Compose + Material 3 |
| Arquitectura | MVVM + arquitectura limpia en capas |
| Navegación | Jetpack Navigation Compose |
| Red | Retrofit 2 + OkHttp (interceptor mock para PoC) |
| Almacenamiento local | Room |
| Estado reactivo | StateFlow + SharedFlow (Kotlin Coroutines) |
| Inyección de dependencias | AppContainer manual (sin framework) |

---

## Principios de Diseño Clave

- Cada capa solo depende de la capa directamente debajo de ella.
- Ninguna pantalla contiene lógica de negocio. Eso pertenece al ViewModel.
- El Repositorio es la única fuente de verdad para todos los datos.
- Reemplazar datos mock con un backend real requiere cambios solo en `data/remote` y `data/repository`.
- Los feature flags están centralizados en un archivo. Activar o desactivar una función es un cambio de una línea.
- Los eventos fluyen a través de `TicketEventBus` (SharedFlow). Los ViewModels no están acoplados entre sí.
