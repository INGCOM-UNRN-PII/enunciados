# Cuenta Corriente con Descubierto

Implementá la clase `CuentaCorriente` en `ar.unrn` que modele una cuenta bancaria con límite de descubierto autorizado.

## Requisitos
- Constructor `CuentaCorriente(String titular, double saldoInicial, double limiteDescubierto)`:
  - `titular` no nulo ni en blanco (`IllegalArgumentException`).
  - `saldoInicial >= 0` y `limiteDescubierto >= 0` (`IllegalArgumentException`).
- `void depositar(double monto)`: `monto > 0`, si no `IllegalArgumentException`.
- `void extraer(double monto)`: `monto > 0` (`IllegalArgumentException`). Si `monto > saldo + limiteDescubierto`, lanzá `IllegalStateException`.
- `double saldo()`, `double limiteDescubierto()`, `String titular()`.
- `double disponibleTotal()`: retorna `saldo + limiteDescubierto`.
- `boolean estaEnDescubierto()`: retorna `true` si `saldo < 0`.
