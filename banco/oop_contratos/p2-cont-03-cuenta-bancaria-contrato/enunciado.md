# Cuenta Bancaria bajo *Tell, Don't Ask*

Implementá `CuentaBancaria` en `ar.unrn` sin `setSaldo` ni lógica de negocio expuesta hacia afuera.

## Contrato
- `CuentaBancaria(String numero, long saldoInicialCentavos, long descubiertoPermitidoCentavos)`:
  - `numero` obligatorio; `descubiertoPermitidoCentavos >= 0`; `saldoInicialCentavos >= -descubiertoPermitidoCentavos`.
- `void depositar(long centavos)`: `centavos > 0`.
- `void extraer(long centavos)`: `centavos > 0`. Si `saldo - centavos < -descubiertoPermitido`, lanzá `SaldoInsuficienteException`.
- `void transferirA(CuentaBancaria destino, long centavos)`:
  - `destino != null` y `destino != this` (si es la misma cuenta, `IllegalArgumentException`).
  - Extrae de `this` y deposita en `destino` manteniendo atomicidad si falla la extracción.
- `long saldoCentavos()`.
