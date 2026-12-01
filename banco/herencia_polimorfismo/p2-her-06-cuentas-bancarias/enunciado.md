# Cuentas Bancarias Polimórficas

Implementá `Cuenta` (abstracta) en `ar.unrn` con `depositar`, `extraer` (abstracto), `aplicarCierreMensual()` (abstracto) y `saldo()`.
Subclases:
- `CajaAhorro(double saldoInicial, int extraccionesGratis)`: permite hasta `extraccionesGratis` por mes sin cargo; cada extracción adicional cobra `$100` de comisión (descontado junto con el monto si alcanza el saldo). En `aplicarCierreMensual()` reinicia el contador de extracciones y acredita 1% de interés sobre el saldo.
- `CuentaCorriente(double saldoInicial, double descubierto)`: permite saldo negativo hasta `-descubierto`. En `aplicarCierreMensual()`, si el saldo es negativo cobra 5% de interés sobre el monto descubierto (dejando el saldo aún más negativo).

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class CajaAhorro {
    + <<create>> CajaAhorro(double, int)
    + extraer(double) : void
    + aplicarCierreMensual() : void
  }
  abstract class Cuenta {
    + <<create>> Cuenta(double)
    + depositar(double) : void
    + saldo() : double
    + {abstract} extraer(double) : void
    + {abstract} aplicarCierreMensual() : void
  }
  class CuentaCorriente {
    + <<create>> CuentaCorriente(double, double)
    + extraer(double) : void
    + aplicarCierreMensual() : void
  }
}
Cuenta <|-- CajaAhorro
Cuenta <|-- CuentaCorriente
```
