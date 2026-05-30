# Feature Flags - Panini Support

## Propósito
Permitir la activación/desactivación de funcionalidades en tiempo real sin modificar la lógica central del negocio ni realizar nuevos despliegues. Ideal para pruebas internas y control de estabilidad.

## Implementación
Centralizado en el objeto `FeatureFlags`. Se utilizan constantes booleanas que la UI consulta antes de renderizar componentes o permitir acciones.

| Flag | Estado | Descripción |
|---|---|---|
| `TICKET_CREATION_ENABLED` | Activo | Habilita el botón flotante y el formulario de creación. |
| `PRIORITY_UPDATE_ENABLED` | Activo | Habilita el selector de prioridad en el detalle del ticket. |

## Ejemplo de uso en UI
```kotlin
if (FeatureFlags.TICKET_CREATION_ENABLED) {
    FloatingActionButton(...)
}
```

## Ejemplo de uso en ViewModel
```kotlin
fun updatePriority(...) {
    if (!FeatureFlags.PRIORITY_UPDATE_ENABLED) return
    // ... lógica
}
```

## Evolución
Para escalar a un sistema de configuración remota (ej. Firebase Remote Config), solo es necesario modificar el objeto `FeatureFlags` para que obtenga los valores del servicio externo; los puntos de llamada en la aplicación permanecen intactos.
