# Reserva de Hotel

Implementá `EstadoReserva` (`PENDIENTE`, `CONFIRMADA`, `CANCELADA`) y `ReservaHotel` en `ar.unrn`.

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
