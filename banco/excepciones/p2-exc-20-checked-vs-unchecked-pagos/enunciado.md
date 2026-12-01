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

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class ProcesadorPagos {
    + <<create>> ProcesadorPagos(double, boolean)
    + pagar(double) : void
    + intentarPagoSeguro(double) : boolean
    + saldo() : double
  }
  class CuentaBloqueadaException <<exception>>
  class FondosInsuficientesException <<exception>>
}
class Exception #f4f4f4
class RuntimeException #f4f4f4
Exception <|-- FondosInsuficientesException
RuntimeException <|-- CuentaBloqueadaException
```
