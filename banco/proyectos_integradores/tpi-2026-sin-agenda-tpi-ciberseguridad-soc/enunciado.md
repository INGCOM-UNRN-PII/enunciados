# TPI 2026 - Anexo de Dominio: SOC de Ciberseguridad (sin agenda)

Este anexo se rige por `TPI-2026-UNIFICADO.md`, en **Línea B - Sin Agenda**.

## Modelo del dominio

- `MultiGestorSOC`: administra multiples centros SOC.
- `CentroSOC`: unidad operativa con activos y playbooks.
- `AlertaSeguridad`: item operativo con ID, criticidad y estado.
- `ActivoDigital`: actor técnico monitoreado (ID único).
- `EventoSeguridad`: historial inmutable de investigación y respuesta.

### 🧩 Diagrama de clases

```plantuml
:caption: Modelo del dominio del anexo, según los roles de la consigna unificada: el gestor administra las unidades, cada unidad tiene sus ítems operativos y cada ítem su historial de eventos.
:name: diagrama-clases
hide empty members
set separator none
skinparam shadowing false
skinparam classAttributeIconSize 0
class MultiGestorSOC <<gestor>>
class CentroSOC <<unidad>>
class AlertaSeguridad <<ítem>>
class ActivoDigital <<actor>>
class EventoSeguridad <<evento>>
MultiGestorSOC "1" o-- "*" CentroSOC : administra
CentroSOC "1" *-- "*" AlertaSeguridad
AlertaSeguridad "*" --> "1" ActivoDigital
AlertaSeguridad "1" *-- "*" EventoSeguridad : historial
```

## Casos de uso mínimos

1. Crear y eliminar centro SOC.
2. Registrar y cerrar alertas de seguridad.
3. Asociar alertas a activos digitales.
4. Buscar alerta por ID y activo por ID.
5. Listar alertas por criticidad y por antigüedad.
6. Registrar eventos (detección, análisis, contención, cierre).
7. Obtener métricas por centro y globales.
8. Limpiar centro sin afectar otros.

## Reglas de negocio obligatorias

- No duplicar alertas por ID.
- No cerrar alerta sin evidencia de acción.
- [Complejidad extra] Correlación de alertas para incidentes compuestos.
- Escalamiento obligatorio para criticidad alta.
- Historial de seguridad append-only.

## Métricas mínimas

- MTTD y MTTR por criticidad.
- Tasa de falsos positivos.
- Incidentes resueltos por playbook.

## Patrones sugeridos para este dominio

- Nivel A: `Adapter` para integrar fuentes SIEM heterogéneas.
- Nivel B: `State` (ciclo de alerta), `Command` (acciónes de respuesta), `Observer` (escalamiento).

## Validación especifica

- Tests de escalamiento por criticidad.
- Tests de correlación de alertas.
- Tests de persistencia de evidencias y eventos.

## Reutilización obligatoria (sin agenda)

- Reutilizar al menos 2 componentes de TP8.
- Reutilizar al menos 1 componente transversal de TP9.
