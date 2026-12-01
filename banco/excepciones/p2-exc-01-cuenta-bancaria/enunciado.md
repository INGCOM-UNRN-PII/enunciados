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

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class CuentaBancaria {
    + <<create>> CuentaBancaria(double)
    + saldo() : double
    + depositar(double) : void
    + extraer(double) : void
    + transferirA(CuentaBancaria, double) : void
  }
  class MontoInvalidoException <<exception>>
  class SaldoInsuficienteException <<exception>>
}
class Exception #f4f4f4
class RuntimeException #f4f4f4
Exception <|-- SaldoInsuficienteException
RuntimeException <|-- MontoInvalidoException
```
