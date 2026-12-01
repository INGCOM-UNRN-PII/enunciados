# Cuenta Corriente con Descubierto

Implementá la clase `CuentaCorriente` en `ar.unrn` que modele una cuenta bancaria con límite de descubierto autorizado.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class CuentaCorriente {
    + <<create>> CuentaCorriente(String, double, double)
    + depositar(double) : void
    + extraer(double) : void
    + saldo() : double
    + limiteDescubierto() : double
    + titular() : String
    + disponibleTotal() : double
    + estaEnDescubierto() : boolean
  }
}
```

## Requisitos
- Constructor `CuentaCorriente(String titular, double saldoInicial, double limiteDescubierto)`:
  - `titular` no nulo ni en blanco (`IllegalArgumentException`).
  - `saldoInicial >= 0` y `limiteDescubierto >= 0` (`IllegalArgumentException`).
- `void depositar(double monto)`: `monto > 0`, si no `IllegalArgumentException`.
- `void extraer(double monto)`: `monto > 0` (`IllegalArgumentException`). Si `monto > saldo + limiteDescubierto`, lanzá `IllegalStateException`.
- `double saldo()`, `double limiteDescubierto()`, `String titular()`.
- `double disponibleTotal()`: retorna `saldo + limiteDescubierto`.
- `boolean estaEnDescubierto()`: retorna `true` si `saldo < 0`.
