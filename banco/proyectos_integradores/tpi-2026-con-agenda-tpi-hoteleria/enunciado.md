# TPI 2026 - Anexo de Dominio: Hotelería

Este anexo se rige por `TPI-2026-UNIFICADO.md`. Todas las reglas de TP8 y TP9 son obligatorias y deben reutilizarse.

## Modelo del dominio

- `MultiGestorHoteles`: administra multiples hoteles.
- `Hotel`: unidad operativa con habitaciónes y políticas.
- `Reserva`: item operativo con ID, fechas, estado y tarifa.
- `Huesped`: actor principal (DNI o pasaporte único).
- `EventoReserva`: historial inmutable del ciclo de reserva.

Cada `Hotel` debe incorporar una agenda reutilizada de TP9 para huéspedes y contactos operativos.

### 🧩 Diagrama de clases

```plantuml
:caption: Modelo del dominio del anexo, según los roles de la consigna unificada: el gestor administra las unidades, cada unidad tiene sus ítems operativos y cada ítem su historial de eventos.
:name: diagrama-clases
hide empty members
set separator none
skinparam shadowing false
skinparam classAttributeIconSize 0
class MultiGestorHoteles <<gestor>>
class Hotel <<unidad>>
class Reserva <<ítem>>
class Huesped <<actor>>
class EventoReserva <<evento>>
MultiGestorHoteles "1" o-- "*" Hotel : administra
Hotel "1" *-- "*" Reserva
Reserva "*" --> "1" Huesped
Reserva "1" *-- "*" EventoReserva : historial
class "Agenda (TP9)" as Agenda #f4f4f4
Hotel *-- Agenda
```

## Casos de uso mínimos

1. Crear y eliminar hotel.
2. Registrar habitaciónes y su categoria.
3. Crear, confirmar, cancelar y cerrar reservas.
4. Asociar huésped a reserva.
5. Buscar reserva por ID y huésped por identificador.
6. Listar reservas por check-in y por estado.
7. Registrar eventos de reserva (check-in, cambio, no-show, check-out).
8. Obtener métricas por hotel y globales.
9. Limpiar hotel sin afectar otros.

## Reglas de negocio obligatorias

- No duplicar reserva por ID.
- No permitir solapamiento de reservas en la misma habitación.
- [Complejidad extra] Overbooking controlado por porcentaje con reasignación obligatoria.
- Penalidad automática por cancelación tardía y no-show.
- Historial de reserva append-only.

## Métricas mínimas

- Ocupación promedio por periodo.
- Ingreso proyectado y efectivo.
- Tasa de cancelación y no-show.

## Patrones sugeridos para este dominio

- Nivel A: `Adapter` para integrar Agenda TP9 con huéspedes.
- Nivel B: `Strategy` (tarifas), `State` (ciclo de reserva), `Observer` (alertas de ocupación).

## Validación especifica

- Tests de solapamientos y overbooking.
- Tests de penalidades por cancelación y no-show.
- Tests de persistencia de reservas y eventos.
