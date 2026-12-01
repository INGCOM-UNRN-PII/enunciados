# Excepciones checked vs unchecked en procesador de pagos

Implementá en el paquete `ar.unrn`:

1. `FondosInsuficientesException` (checked, hereda de `Exception`): representa una condición recuperable de negocio.
2. `CuentaBloqueadaException` (unchecked, hereda de `RuntimeException`): representa un estado ilegal operativo.
3. `ProcesadorPagos`:
   - Constructor `public ProcesadorPagos(double saldoInicial, boolean bloqueada)` (si `saldoInicial < 0`, lanza `IllegalArgumentException`).
   - `public void pagar(double monto) throws FondosInsuficientesException`:
     - Si `monto <= 0`, lanza `IllegalArgumentException`.
     - Si la cuenta está bloqueada, lanza `CuentaBloqueadaException`.
     - Si `monto > saldo`, lanza `FondosInsuficientesException`.
     - Caso contrario descuenta `monto` del saldo.
   - `public boolean intentarPagoSeguro(double monto)`:
     - Llama a `pagar(monto)`: si tiene éxito devuelve `true`; si lanza `FondosInsuficientesException` devuelve `false`. NO debe capturar `IllegalArgumentException` ni `CuentaBloqueadaException`.
   - `public double saldo()`
