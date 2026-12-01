# TPI 2026 - Anexo de Dominio: Monitoreo Ambiental (sin agenda)

Este anexo se rige por `TPI-2026-UNIFICADO.md`, en **Línea B - Sin Agenda**.

## Modelo del dominio

- `MultiGestorAmbiental`: administra multiples cuencas o zonas.
- `ZonaAmbiental`: unidad operativa con estaciónes de medición.
- `AlertaAmbiental`: item operativo con ID, severidad y estado.
- `Estación`: actor técnico con identificador único.
- `EventoAmbiental`: historial inmutable de medición y respuesta.

### 🧩 Diagrama de clases

```plantuml
:caption: Modelo del dominio del anexo, según los roles de la consigna unificada: el gestor administra las unidades, cada unidad tiene sus ítems operativos y cada ítem su historial de eventos.
:name: diagrama-clases
hide empty members
set separator none
skinparam shadowing false
skinparam classAttributeIconSize 0
class MultiGestorAmbiental <<gestor>>
class ZonaAmbiental <<unidad>>
class AlertaAmbiental <<ítem>>
class "Estación" as Estacion <<actor>>
class EventoAmbiental <<evento>>
MultiGestorAmbiental "1" o-- "*" ZonaAmbiental : administra
ZonaAmbiental "1" *-- "*" AlertaAmbiental
AlertaAmbiental "*" --> "1" Estacion
AlertaAmbiental "1" *-- "*" EventoAmbiental : historial
```

## Casos de uso mínimos

1. Crear y eliminar zona.
2. Registrar mediciónes y alertas.
3. Registrar y calibrar estaciónes.
4. Buscar alerta por ID y estación por ID.
5. Listar alertas por severidad y fecha.
6. Registrar eventos (lectura, validación, notificación, cierre).
7. Obtener métricas por zona y globales.
8. Limpiar zona sin afectar otras.

## Reglas de negocio obligatorias

- No duplicar alertas por ID.
- No aceptar mediciónes fuera de rango físico válido.
- [Complejidad extra] Detección de anomalías por ventanas temporales y tendencia.
- Correcciónes manuales requieren motivo y auditoria.
- Historial ambiental append-only.

## Métricas mínimas

- Cantidad de alertas por contaminante.
- Tiempo promedio de respuesta por severidad.
- Tendencia mensual de indicadores críticos.

## Patrones sugeridos para este dominio

- Nivel A: `Adapter` para proveedores de sensores.
- Nivel B: `Strategy` (detección de anomalías), `Observer` (alertas), `Command` (correcciónes auditadas).

## Validación especifica

- Tests de validación de rangos de medición.
- Tests de detección de anomalías.
- Tests de persistencia de mediciónes y alertas.

## Reutilización obligatoria (sin agenda)

- Reutilizar al menos 2 componentes de TP8.
- Reutilizar al menos 1 componente transversal de TP9.
