# TPI 2026 - Anexo de Dominio: Proyectos

Este anexo se rige por `TPI-2026-UNIFICADO.md`. Todas las reglas de TP8 y TP9 son obligatorias y deben reutilizarse.

## Modelo del dominio

- `MultiGestorProyectos`: administra multiples proyectos.
- `Proyecto`: unidad operativa con objetivo y fechas.
- `Tarea`: item operativo con prioridad, estado y vencimiento.
- `Colaborador`: actor principal (legajo único).
- `EventoTarea`: historial inmutable de cambios de estado/asignación.

Cada `Proyecto` debe incorporar una agenda reutilizada de TP9 para gestionar colaboradores y contactos relevantes del proyecto.

## Casos de uso mínimos

1. Crear y eliminar proyecto.
2. Agregar, eliminar y buscar tarea por ID o titulo.
3. Asignar y desasignar colaborador a tarea.
4. Buscar colaborador por legajo y listar sus tareas.
5. Listar tareas por prioridad y fecha límite.
6. Registrar eventos de tarea (cambio de estado, reasignación, bloqueo).
7. Obtener métricas por proyecto y globales.
8. Limpiar proyecto sin afectar otros.

## Reglas de negocio obligatorias

- No duplicar tareas por ID dentro del proyecto.
- Una tarea completada no puede volver a `PENDIENTE` sin evento explicito.
- [Complejidad extra] Soportar dependencias entre tareas y bloquear inicio si dependencias no están completas.
- Estados mínimos: `PENDIENTE`, `EN_PROCESO`, `BLOQUEADA`, `COMPLETADA`.
- Historial de eventos append-only.

## Métricas mínimas

- Cantidad total de tareas y porcentaje completado.
- Tiempo promedio hasta finalización por prioridad.
- Capacidad por colaborador (tareas activas por persona).

## Patrones sugeridos para este dominio

- Nivel A: `Factory Method`/`Abstract Factory` para tareas con variantes.
- Nivel B: `State` (ciclo de tarea), `Observer` (notificaciónes), `Strategy` (priorización/planificación).

## Validación especifica

- Tests de dependencias bloqueantes.
- Tests de transiciónes de estado inválidas.
- Tests de persistencia de historial y reconstrucción del proyecto.
