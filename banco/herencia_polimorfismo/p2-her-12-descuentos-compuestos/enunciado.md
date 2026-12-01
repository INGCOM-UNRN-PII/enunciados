# Reglas de Descuento Polimórficas

Implementá la interfaz `ReglaDescuento` (`double aplicar(double precio);`) en `ar.unrn`:
- `DescuentoPorcentaje(double porcentaje)`: `0 <= porcentaje <= 100`.
- `DescuentoMontoFijo(double monto)`: `monto >= 0`; el resultado nunca es menor a `0.0`.
- `DescuentoCompuesto(List<ReglaDescuento> reglas)`: aplica las reglas en orden secuencial sobre el precio resultante de la anterior.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface ReglaDescuento {
    + aplicar(double) : double
  }
  class DescuentoCompuesto {
    + <<create>> DescuentoCompuesto(List<ReglaDescuento>)
    + aplicar(double) : double
  }
  class DescuentoMontoFijo {
    + <<create>> DescuentoMontoFijo(double)
    + aplicar(double) : double
  }
  class DescuentoPorcentaje {
    + <<create>> DescuentoPorcentaje(double)
    + aplicar(double) : double
  }
}
ReglaDescuento <|.. DescuentoCompuesto
ReglaDescuento <|.. DescuentoMontoFijo
ReglaDescuento <|.. DescuentoPorcentaje
```
