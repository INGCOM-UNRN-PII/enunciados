# TPI 2026 - Anexo de Dominio: Vuelos (MultiFly)

Este anexo se rige por `TPI-2026-UNIFICADO.md`. Todas las reglas de TP8 y TP9 son obligatorias y deben reutilizarse.

## Modelo del dominio

- `MultiGestorReservas`: administra multiples aerolíneas.
- `Aerolinea`: unidad operativa con código IATA.
- `Vuelo`: item operativo con número, ruta, capacidad y precio base.
- `Pasajero`: actor principal (DNI único).
- `EventoVuelo`: historial inmutable del vuelo (apertura, cierre, embarque, cancelación).

Cada `Aerolinea` debe incorporar una agenda reutilizada de TP9 para pasajeros y contactos operativos.

### 🧩 Diagrama de clases

```plantuml
:caption: Modelo del dominio del anexo, según los roles de la consigna unificada: el gestor administra las unidades, cada unidad tiene sus ítems operativos y cada ítem su historial de eventos.
:name: diagrama-clases
hide empty members
set separator none
skinparam shadowing false
skinparam classAttributeIconSize 0
class MultiGestorReservas <<gestor>>
class Aerolinea <<unidad>>
class Vuelo <<ítem>>
class Pasajero <<actor>>
class EventoVuelo <<evento>>
MultiGestorReservas "1" o-- "*" Aerolinea : administra
Aerolinea "1" *-- "*" Vuelo
Vuelo "*" --> "1" Pasajero
Vuelo "1" *-- "*" EventoVuelo : historial
class "Agenda (TP9)" as Agenda #f4f4f4
Aerolinea *-- Agenda
```

## Casos de uso mínimos

1. Crear y eliminar aerolínea.
2. Programar y cancelar vuelo.
3. Registrar y remover pasajero en vuelo.
4. Buscar vuelo por número y pasajero por DNI.
5. Listar vuelos por precio y ocupación.
6. Listar pasajeros por millas/prioridad de abordaje.
7. Registrar eventos de ciclo de vida del vuelo.
8. Obtener métricas por aerolínea y globales.
9. Resetear aerolínea sin afectar otras.

## Reglas de negocio obligatorias

- No sobreventa: cupo máximo estricto.
- DNI único por vuelo.
- [Complejidad extra] Reprogramación de vuelo preservando pasajeros, historial y auditoria.
- Acumulación de millas solo en vuelos efectivamente cerrados.
- Historial del vuelo append-only.

## Métricas mínimas

- Recaudación proyectada y efectiva.
- Ocupación promedio por aerolínea.
- Puntualidad (vuelos en horario vs. demorados/cancelados).

## Patrones sugeridos para este dominio

- Nivel A: `Adapter`/`Facade` para integrar Agenda TP9 con pasajeros.
- Nivel B: `State` (ciclo de vuelo), `Observer` (notificaciónes), `Strategy` (pricing/prioridad de embarque).

## Validación especifica

- Tests de sobreventa y duplicación de DNI.
- Tests de reprogramación sin perdida de consistencia.
- Tests de persistencia de historial y millas acumuladas.
