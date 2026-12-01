# Reserva de Hotel

Implementá `EstadoReserva` (`PENDIENTE`, `CONFIRMADA`, `CANCELADA`) y `ReservaHotel` en `ar.unrn`.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  enum EstadoReserva {
    PENDIENTE
    CONFIRMADA
    CANCELADA
  }
  class ReservaHotel {
    + <<create>> ReservaHotel(String, int, int, LocalDate, LocalDate, long)
    + confirmar() : void
    + cancelar() : void
    + cambiarHuespedes(int) : void
    + costoTotalCentavos() : long
    + estado() : EstadoReserva
  }
}
ReservaHotel ..> EstadoReserva
```

## Contrato
- `ReservaHotel(String huesped, int capacidadMaxima, int cantidadHuespedes, LocalDate ingreso, LocalDate egreso, long tarifaPorNocheCentavos)`:
  - `huesped` obligatorio, `capacidadMaxima > 0`, `1 <= cantidadHuespedes <= capacidadMaxima`.
  - `ingreso != null`, `egreso != null`, `egreso.isAfter(ingreso)` (mínimo 1 noche).
  - `tarifaPorNocheCentavos > 0`.
  - Inicia en estado `PENDIENTE`.
- `void confirmar()`: solo desde `PENDIENTE`.
- `void cancelar()`: desde `PENDIENTE` o `CONFIRMADA` (si ya está `CANCELADA`, `IllegalStateException`).
- `void cambiarHuespedes(int nuevaCantidad)`: solo si está `PENDIENTE` y `1 <= nuevaCantidad <= capacidadMaxima`.
- `long costoTotalCentavos()`: `noches * tarifaPorNocheCentavos`.
- `EstadoReserva estado()`.
