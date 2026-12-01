# Objeto Valor Inmutable `Dinero`

Implementá `Moneda` (`ARS`, `USD`, `EUR`) y la clase inmutable `Dinero` en `ar.unrn`, evitando `double` para representar importes monetarios.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class Dinero {
    + {static} deCentavos(long, Moneda) : Dinero
    + centavos() : long
    + moneda() : Moneda
    + sumar(Dinero) : Dinero
    + restar(Dinero) : Dinero
    + multiplicar(int) : Dinero
  }
  enum Moneda {
    ARS
    USD
    EUR
  }
}
Dinero ..> Moneda
```

## Contratos e invariantes
- `Dinero.deCentavos(long centavos, Moneda moneda)`:
  - `moneda != null` (si no, `IllegalArgumentException`).
  - `centavos >= 0` (si no, `IllegalArgumentException`).
- `long centavos()` y `Moneda moneda()`.
- `Dinero sumar(Dinero otro)` y `Dinero restar(Dinero otro)`:
  - Precondición: `otro != null` y misma `Moneda` (si difieren, `IllegalArgumentException`).
  - En `restar`: si `this.centavos < otro.centavos`, lanzá `IllegalArgumentException`.
- `Dinero multiplicar(int factor)`: `factor >= 0`.
- Implementá `equals` y `hashCode` basados en `centavos` y `moneda`.
