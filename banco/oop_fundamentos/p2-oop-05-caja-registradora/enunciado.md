# Caja Registradora

Implementá la clase `CajaRegistradora` en `ar.unrn` que controle apertura, ventas, devoluciones y cierre de caja.

## Requisitos
- Inicia cerrada con saldo `0.0`.
- `void abrir(double fondoInicial)`: `fondoInicial >= 0` (`IllegalArgumentException`). Si ya está abierta, lanzá `IllegalStateException`.
- `void registrarVenta(double monto)`: requiere caja abierta (`IllegalStateException`) y `monto > 0` (`IllegalArgumentException`).
- `void registrarDevolucion(double monto)`: requiere caja abierta (`IllegalStateException`), `monto > 0` (`IllegalArgumentException`), y `monto <= saldoActual()` (si no, `IllegalStateException`).
- `double cerrar()`: requiere caja abierta (`IllegalStateException`). Cierra la caja y retorna el saldo final (dejando la caja lista para una nueva apertura, con `saldoActual() == 0`).
- `boolean estaAbierta()`, `double saldoActual()`, `int cantidadOperaciones()`.
