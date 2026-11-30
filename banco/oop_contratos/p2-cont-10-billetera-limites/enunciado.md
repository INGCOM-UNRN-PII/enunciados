# Billetera Virtual con Límite Diario

Implementá `RelojFecha` (`LocalDate hoy();`) y `BilleteraVirtual` en `ar.unrn`.

## Contrato
- `BilleteraVirtual(long limiteDiarioCentavos, RelojFecha reloj)`: `limiteDiarioCentavos > 0`, `reloj != null`.
- `void acreditar(long centavos)`: `centavos > 0`.
- `void pagar(long centavos)`:
  - `centavos > 0`.
  - Si `centavos > saldo`, lanzá `IllegalStateException` ("Saldo insuficiente").
  - Si lo gastado en la fecha `reloj.hoy()` + `centavos` supera `limiteDiarioCentavos`, lanzá `IllegalStateException` ("Límite diario superado").
  - Al cambiar de día (`reloj.hoy()`), el cupo diario se reinicia automáticamente.
- `long saldoCentavos()` y `long cupoDisponibleHoy()`.
