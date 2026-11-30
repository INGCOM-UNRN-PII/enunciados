# Cuenta bancaria con excepciones checked y unchecked

Implementá en el paquete `ar.unrn`:

1. `SaldoInsuficienteException` (checked, hereda de `Exception`), ya provista.
2. `MontoInvalidoException` (unchecked, hereda de `RuntimeException`), ya provista.
3. `CuentaBancaria` con:
   - Constructor `public CuentaBancaria(double saldoInicial)` (si `saldoInicial < 0`, lanzá `MontoInvalidoException`).
   - `public double saldo()`
   - `public void depositar(double monto)` (si `monto <= 0`, lanzá `MontoInvalidoException`).
   - `public void extraer(double monto) throws SaldoInsuficienteException` (si `monto <= 0`, lanzá `MontoInvalidoException`; si `monto > saldo`, lanzá `SaldoInsuficienteException`).
   - `public void transferirA(CuentaBancaria destino, double monto) throws SaldoInsuficienteException` (si `destino == null`, lanzá `IllegalArgumentException`; si `extraer(monto)` tiene éxito, deposita en `destino`).
