# TPI 2026 - Anexo de Dominio: Riesgo Crediticio (sin agenda)

Este anexo se rige por `TPI-2026-UNIFICADO.md`, en **Línea B - Sin Agenda**.

## Modelo del dominio

- `MultiGestorRiesgo`: administra multiples carteras.
- `Cartera`: unidad operativa con políticas de riesgo.
- `SolicitudCredito`: item operativo con ID, monto y estado.
- `PerfilCliente`: actor del sistema con ID único.
- `EventoRiesgo`: historial inmutable de evaluación y decisión.

### 🧩 Diagrama de clases

```plantuml
:caption: Modelo del dominio del anexo, según los roles de la consigna unificada: el gestor administra las unidades, cada unidad tiene sus ítems operativos y cada ítem su historial de eventos.
:name: diagrama-clases
hide empty members
set separator none
skinparam shadowing false
skinparam classAttributeIconSize 0
class MultiGestorRiesgo <<gestor>>
class Cartera <<unidad>>
class SolicitudCredito <<ítem>>
class PerfilCliente <<actor>>
class EventoRiesgo <<evento>>
MultiGestorRiesgo "1" o-- "*" Cartera : administra
Cartera "1" *-- "*" SolicitudCredito
SolicitudCredito "*" --> "1" PerfilCliente
SolicitudCredito "1" *-- "*" EventoRiesgo : historial
```

## Casos de uso mínimos

1. Crear y eliminar cartera.
2. Registrar y resolver solicitudes de crédito.
3. Asociar solicitud a perfil cliente.
4. Buscar solicitud por ID y perfil por ID.
5. Listar solicitudes por score y por estado.
6. Registrar eventos (ingreso, scoring, revisión, aprobación/rechazo).
7. Obtener métricas por cartera y globales.
8. Limpiar cartera sin afectar otras.

## Reglas de negocio obligatorias

- No duplicar solicitudes por ID.
- No aprobar solicitudes sin score calculado.
- [Complejidad extra] Motor de reglas combinadas (score, deuda, historial) con trazabilidad.
- Cambios de decisión requieren motivo auditado.
- Historial de riesgo append-only.

## Métricas mínimas

- Tasa de aprobación por segmento.
- Riesgo promedio de cartera.
- Tiempo promedio de decisión por solicitud.

## Patrones sugeridos para este dominio

- Nivel A: `Facade` para integrar fuentes de datos crediticios.
- Nivel B: `Strategy` (scoring), `Command` (decisión auditada), `State` (ciclo de solicitud).

## Validación especifica

- Tests de reglas de aprobación/rechazo.
- Tests de recalculo de score ante cambios de datos.
- Tests de persistencia de decisiónes y auditoria.

## Reutilización obligatoria (sin agenda)

- Reutilizar al menos 2 componentes de TP8.
- Reutilizar al menos 1 componente transversal de TP9.
