# TPI 2026 - Anexo de Dominio: Recursos Humanos

Este anexo se rige por `TPI-2026-UNIFICADO.md`. Todas las reglas de TP8 y TP9 son obligatorias y deben reutilizarse.

## Modelo del dominio

- `MultiGestorRRHH`: administra multiples areas o sedes.
- `Area`: unidad operativa con políticas y equipos.
- `ProcesoRRHH`: item operativo con ID, tipo y estado.
- `Empleado`: actor principal (legajo único).
- `EventoProceso`: historial inmutable de acciónes de RRHH.

Cada `Area` debe incorporar una agenda reutilizada de TP9 para empleados y referentes.

## Casos de uso mínimos

1. Crear y eliminar area.
2. Registrar y desvincular empleados.
3. Crear y cerrar procesos (licencia, evaluación, reclutamiento, capacitación).
4. Asociar empleado a proceso.
5. Buscar proceso por ID y empleado por legajo.
6. Listar procesos por fecha y por estado.
7. Registrar eventos de proceso (apertura, revisión, aprobación, cierre).
8. Obtener métricas por área y globales.
9. Limpiar área sin afectar otras.

## Reglas de negocio obligatorias

- No duplicar proceso por ID.
- No permitir superposición de licencias incompatibles para un mismo empleado.
- [Complejidad extra] Flujo de aprobación multinivel configurable por tipo de proceso.
- Acciónes sensibles deben quedar auditadas con actor y motivo.
- Historial de proceso append-only.

## Métricas mínimas

- Tiempo promedio de resolución por tipo de proceso.
- Cantidad de procesos abiertos por área.
- Tasa de aprobación en primera revisión.

## Patrones sugeridos para este dominio

- Nivel A: `Adapter` para integrar Agenda TP9 con empleados.
- Nivel B: `Command` (acciónes auditables), `State` (ciclo de proceso), `Strategy` (reglas de aprobación).

## Validación especifica

- Tests de aprobación multinivel.
- Tests de superposición de licencias.
- Tests de persistencia de procesos y auditoria.
