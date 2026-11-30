# Objeto Valor Inmutable `Dinero`

Implementá `Moneda` (`ARS`, `USD`, `EUR`) y la clase inmutable `Dinero` en `ar.unrn`, evitando `double` para representar importes monetarios.

## Contratos e invariantes
- `Dinero.deCentavos(long centavos, Moneda moneda)`:
  - `moneda != null` (si no, `IllegalArgumentException`).
  - `centavos >= 0` (si no, `IllegalArgumentException`).
- `long centavos()` y `Moneda moneda()`.
- `Dinero sumar(Dinero otro)` y `Dinero restar(Dinero otro)`:
  - Precondición: `otro != null` y misma `Moneda` (si difieren, `IllegalArgumentException`).
  - En `restar`: si `this.centavos < otro.centavos`, lanzá `IllegalArgumentException`.
- `Dinero multiplicar(int factor)`: `factor >= 0`.
- Implementá `equals` y `hashCode` basados en `centavos` y `moneda`.
