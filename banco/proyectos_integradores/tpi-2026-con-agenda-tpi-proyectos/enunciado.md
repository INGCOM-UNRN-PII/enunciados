# TPI 2026 - Anexo de Dominio: Proyectos

Este anexo se rige por `TPI-2026-UNIFICADO.md`. Todas las reglas de TP8 y TP9 son obligatorias y deben reutilizarse.

## Modelo del dominio

- `MultiGestorProyectos`: administra multiples proyectos.
- `Proyecto`: unidad operativa con objetivo y fechas.
- `Tarea`: item operativo con prioridad, estado y vencimiento.
- `Colaborador`: actor principal (legajo único).
- `EventoTarea`: historial inmutable de cambios de estado/asignación.

Cada `Proyecto` debe incorporar una agenda reutilizada de TP9 para gestionar colaboradores y contactos relevantes del proyecto.

### 🧩 Diagrama de clases

```plantuml
:caption: Modelo del dominio del anexo, según los roles de la consigna unificada: el gestor administra las unidades, cada unidad tiene sus ítems operativos y cada ítem su historial de eventos.
:name: diagrama-clases
hide empty members
set separator none
skinparam shadowing false
skinparam classAttributeIconSize 0
class MultiGestorProyectos <<gestor>>
class Proyecto <<unidad>>
class Tarea <<ítem>>
class Colaborador <<actor>>
class EventoTarea <<evento>>
MultiGestorProyectos "1" o-- "*" Proyecto : administra
Proyecto "1" *-- "*" Tarea
Tarea "*" --> "1" Colaborador
Tarea "1" *-- "*" EventoTarea : historial
class "Agenda (TP9)" as Agenda #f4f4f4
Proyecto *-- Agenda
```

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
