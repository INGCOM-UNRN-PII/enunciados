# TPI 2026 - Anexo de Dominio: Operación de Red Telecom (sin agenda)

Este anexo se rige por `TPI-2026-UNIFICADO.md`, en **Línea B - Sin Agenda**.

## Modelo del dominio

- `MultiGestorTelecom`: administra multiples regiones.
- `RegionRed`: unidad operativa con nodos y enlaces.
- `IncidenciaRed`: item operativo con ID, impacto y estado.
- `Nodo`: actor técnico del sistema (ID único).
- `EventoRed`: historial inmutable de diagnóstico y recuperación.

### 🧩 Diagrama de clases

```plantuml
:caption: Modelo del dominio del anexo, según los roles de la consigna unificada: el gestor administra las unidades, cada unidad tiene sus ítems operativos y cada ítem su historial de eventos.
:name: diagrama-clases
hide empty members
set separator none
skinparam shadowing false
skinparam classAttributeIconSize 0
class MultiGestorTelecom <<gestor>>
class RegionRed <<unidad>>
class IncidenciaRed <<ítem>>
class Nodo <<actor>>
class EventoRed <<evento>>
MultiGestorTelecom "1" o-- "*" RegionRed : administra
RegionRed "1" *-- "*" IncidenciaRed
IncidenciaRed "*" --> "1" Nodo
IncidenciaRed "1" *-- "*" EventoRed : historial
```

## Casos de uso mínimos

1. Crear y eliminar region.
2. Registrar y cerrar incidencias.
3. Registrar y desactivar nodos.
4. Buscar incidencia por ID y nodo por ID.
5. Listar incidencias por impacto y antigüedad.
6. Registrar eventos (detección, escalamiento, mitigación, cierre).
7. Obtener métricas por region y globales.
8. Limpiar region sin afectar otras.

## Reglas de negocio obligatorias

- No duplicar incidencias por ID.
- No cerrar incidencias sin causa raíz registrada.
- [Complejidad extra] Enrutamiento alternativo automático ante caída de enlace.
- Cambios operativos deben quedar auditados.
- Historial de red append-only.

## Métricas mínimas

- MTTR por tipo de incidencia.
- Disponibilidad por region.
- Incidencias repetidas por nodo.

## Patrones sugeridos para este dominio

- Nivel A: `Adapter` para integrar fuentes de monitoreo heterogéneas.
- Nivel B: `State` (ciclo de incidencia), `Strategy` (recuperación/enrutamiento), `Observer` (alertas NOC).

## Validación especifica

- Tests de transiciónes de estado válidas/inválidas.
- Tests de conmutación por enlace caído.
- Tests de persistencia de incidencias y eventos.

## Reutilización obligatoria (sin agenda)

- Reutilizar al menos 2 componentes de TP8.
- Reutilizar al menos 1 componente transversal de TP9.
