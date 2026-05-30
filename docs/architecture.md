# Arquitectura Técnica - Panini Support

## Decisiones Arquitectónicas
Se implementa una arquitectura **MVVM (Model-View-ViewModel)** con una separación clara de responsabilidades en capas para garantizar mantenibilidad y escalabilidad.

### Capas del Sistema
1.  **Capa de UI (Presentación)**:
    - **Jetpack Compose**: Para la construcción de interfaces declarativas.
    - **ViewModels**: Gestionan el estado de la UI y la lógica de presentación.
2.  **Capa de Dominio (Lógica de Negocio)**:
    - Modelos de datos puros (`Ticket`, `Priority`).
    - Lógica de comunicación entre pantallas mediante eventos (`TicketEventBus`).
3.  **Capa de Datos (Infraestructura)**:
    - **Repository Pattern**: Única fuente de verdad para la aplicación.
    - **Retrofit**: Preparado para consumo de APIs (actualmente con Mock Integration).

## Estructura de Proyecto
- `core/`: Feature Flags y constantes globales.
- `data/`: DTOs, API Service y Repositorios.
- `domain/`: Modelos de negocio y Bus de Eventos.
- `ui/`: Pantallas, componentes y ViewModels.

## Inyección de Dependencias
Se utiliza un **AppContainer** manual para proveer dependencias (repositorios y bus de eventos) de forma centralizada, facilitando la transición futura a Hilt o Koin sin añadir complejidad innecesaria en esta PoC.
