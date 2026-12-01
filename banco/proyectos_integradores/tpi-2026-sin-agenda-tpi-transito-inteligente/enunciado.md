# TPI 2026 - Anexo de Dominio: Transito Inteligente (sin agenda)

Este anexo se rige por `TPI-2026-UNIFICADO.md`, en **Línea B - Sin Agenda**.

## Modelo del dominio

- `MultiGestorTransito`: administra multiples ciudades.
- `Ciudad`: unidad operativa con red de intersecciónes.
- `Incidente`: item operativo con ID, severidad y estado.
- `Semaforo`: actor técnico del sistema (ID único).
- `EventoTransito`: historial inmutable de cambios y decisiónes.

### 🧩 Diagrama de clases

```plantuml
:caption: Modelo del dominio del anexo, según los roles de la consigna unificada: el gestor administra las unidades, cada unidad tiene sus ítems operativos y cada ítem su historial de eventos.
:name: diagrama-clases
hide empty members
set separator none
skinparam shadowing false
skinparam classAttributeIconSize 0
class MultiGestorTransito <<gestor>>
class Ciudad <<unidad>>
class Incidente <<ítem>>
class Semaforo <<actor>>
class EventoTransito <<evento>>
MultiGestorTransito "1" o-- "*" Ciudad : administra
Ciudad "1" *-- "*" Incidente
Incidente "*" --> "1" Semaforo
Incidente "1" *-- "*" EventoTransito : historial
```

## Casos de uso mínimos

1. Crear y eliminar ciudad.
2. Registrar y resolver incidentes por zona.
3. Crear, actualizar y desactivar semáforos.
4. Buscar incidente por ID y semáforo por ID.
5. Listar incidentes por severidad y por tiempo de resolución.
6. Registrar eventos (detección, desvío, normalización).
7. Obtener métricas por ciudad y globales.
8. Limpiar ciudad sin afectar otras.

## Reglas de negocio obligatorias

- No duplicar incidentes por ID.
- No permitir estados inválidos en el ciclo del incidente.
- [Complejidad extra] Ajuste adaptativo de semáforos por flujo en tiempo real.
- Cada acción de control debe quedar auditada.
- Historial de transito append-only.

## Métricas mínimas

- Tiempo promedio de resolución por severidad.
- Tasa de incidentes por zona.
- Variación de fluidez antes/después de acciónes.

## Patrones sugeridos para este dominio

- Nivel A: `Adapter` para integrar sensores heterogéneos.
- Nivel B: `Strategy` (plan de semaforización), `State` (ciclo del incidente), `Observer` (alertas).

## Validación especifica

- Tests de transiciónes de estado de incidente.
- Tests de estrategias de control con escenarios repetibles.
- Tests de persistencia de eventos y auditoria.

## Reutilización obligatoria (sin agenda)

- Reutilizar al menos 2 componentes de TP8.
- Reutilizar al menos 1 componente transversal de TP9.
