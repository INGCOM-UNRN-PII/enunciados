# Cuenta Bancaria bajo *Tell, Don't Ask*

Implementá `CuentaBancaria` en `ar.unrn` sin `setSaldo` ni lógica de negocio expuesta hacia afuera.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class CuentaBancaria {
    + <<create>> CuentaBancaria(String, long, long)
    + depositar(long) : void
    + extraer(long) : void
    + transferirA(CuentaBancaria, long) : void
    + saldoCentavos() : long
  }
  class SaldoInsuficienteException <<exception>>
}
class RuntimeException #f4f4f4
RuntimeException <|-- SaldoInsuficienteException
```

## Contrato
- `CuentaBancaria(String numero, long saldoInicialCentavos, long descubiertoPermitidoCentavos)`:
  - `numero` obligatorio; `descubiertoPermitidoCentavos >= 0`; `saldoInicialCentavos >= -descubiertoPermitidoCentavos`.
- `void depositar(long centavos)`: `centavos > 0`.
- `void extraer(long centavos)`: `centavos > 0`. Si `saldo - centavos < -descubiertoPermitido`, lanzá `SaldoInsuficienteException`.
- `void transferirA(CuentaBancaria destino, long centavos)`:
  - `destino != null` y `destino != this` (si es la misma cuenta, `IllegalArgumentException`).
  - Extrae de `this` y deposita en `destino` manteniendo atomicidad si falla la extracción.
- `long saldoCentavos()`.
