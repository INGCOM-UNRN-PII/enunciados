# TPI 2026 - Anexo de Dominio: Manufactura (sin agenda)

Este anexo se rige por `TPI-2026-UNIFICADO.md`, en **Línea B - Sin Agenda**.

## Modelo del dominio

- `MultiGestorPlantas`: administra multiples plantas.
- `Planta`: unidad operativa con líneas de producción.
- `OrdenProducción`: item operativo con ID, prioridad y estado.
- `Maquina`: actor técnico con capacidad y disponibilidad.
- `EventoProducción`: historial inmutable de ejecución y fallas.

### 🧩 Diagrama de clases

```plantuml
:caption: Modelo del dominio del anexo, según los roles de la consigna unificada: el gestor administra las unidades, cada unidad tiene sus ítems operativos y cada ítem su historial de eventos.
:name: diagrama-clases
hide empty members
set separator none
skinparam shadowing false
skinparam classAttributeIconSize 0
class MultiGestorPlantas <<gestor>>
class Planta <<unidad>>
class "OrdenProducción" as OrdenProduccion <<ítem>>
class Maquina <<actor>>
class "EventoProducción" as EventoProduccion <<evento>>
MultiGestorPlantas "1" o-- "*" Planta : administra
Planta "1" *-- "*" OrdenProduccion
OrdenProduccion "*" --> "1" Maquina
OrdenProduccion "1" *-- "*" EventoProduccion : historial
```

## Casos de uso mínimos

1. Crear y eliminar planta.
2. Registrar y cancelar órdenes de producción.
3. Asignar y desasignar máquinas a ordenes.
4. Buscar orden por ID y máquina por ID.
5. Listar órdenes por prioridad y por retraso.
6. Registrar eventos (inicio, pausa, falla, cierre).
7. Obtener métricas por planta y globales.
8. Limpiar planta sin afectar otras.

## Reglas de negocio obligatorias

- No duplicar orden por ID.
- No asignar una maquina a dos ordenes simultaneas.
- [Complejidad extra] Replanificación automática ante falla crítica de máquina.
- No cerrar orden con unidades producidas inconsistentes.
- Historial de producción append-only.

## Métricas mínimas

- Eficiencia por línea (planificado vs. producido).
- Tiempo promedio de ciclo por tipo de orden.
- Tasa de fallas por máquina.

## Patrones sugeridos para este dominio

- Nivel A: `Abstract Factory` para órdenes por tipo de producto.
- Nivel B: `Command` (acciónes auditables), `Strategy` (planificación), `Observer` (fallas).

## Validación especifica

- Tests de asignación exclusiva de maquinas.
- Tests de replanificación por falla.
- Tests de persistencia de órdenes y eventos.

## Reutilización obligatoria (sin agenda)

- Reutilizar al menos 2 componentes de TP8.
- Reutilizar al menos 1 componente transversal de TP9.
