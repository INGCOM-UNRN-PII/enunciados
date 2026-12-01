# Cupón de Descuento

Implementá la clase `CuponDescuento` en `ar.unrn` que controle vencimiento, límite de usos y aplicación de descuento.

## Contratos e invariantes
- Constructor `CuponDescuento(String codigo, int porcentajeDescuento, int usosMaximos, LocalDate fechaVencimiento)`:
  - `codigo` no nulo ni en blanco (`IllegalArgumentException`).
  - `porcentajeDescuento` en `[1, 100]` (`IllegalArgumentException`).
  - `usosMaximos >= 1` (`IllegalArgumentException`).
  - `fechaVencimiento != null` (`IllegalArgumentException`).
- `boolean esValidoEn(LocalDate fecha)`: `fecha != null` (`IllegalArgumentException`). Retorna `true` si `!fecha.isAfter(fechaVencimiento)` y `usosRestantes() > 0`.
- `long aplicar(long montoCentavos, LocalDate fecha)`:
  - `montoCentavos >= 0` y `fecha != null` (`IllegalArgumentException`).
  - Si `!esValidoEn(fecha)`, lanzá `IllegalStateException`.
  - Consume 1 uso y retorna `montoCentavos - (montoCentavos * porcentajeDescuento) / 100`.
- `String codigo()`, `int porcentajeDescuento()`, `int usosRestantes()`, `LocalDate fechaVencimiento()`.
