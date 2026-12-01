# OCP — Motor de descuentos extensible sin modificar el calculador

Aplicá el **Principio Abierto/Cerrado (OCP)** en `ar.unrn` para calcular descuentos sobre una compra sin usar condicionales por tipo ni modificar `CalculadorPrecio` al agregar nuevas promociones.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface ReglaDescuento {
    + calcularDescuento(Compra) : double
  }
  class CalculadorPrecio {
    + precioFinal(Compra, List<ReglaDescuento>) : double
  }
  class Compra {
    + <<create>> Compra(double, int)
    + montoBase() : double
    + cantidadUnidades() : int
  }
  class DescuentoMontoFijo {
    + <<create>> DescuentoMontoFijo(double)
    + calcularDescuento(Compra) : double
  }
  class DescuentoPorCantidad {
    + <<create>> DescuentoPorCantidad(int, double)
    + calcularDescuento(Compra) : double
  }
  class DescuentoPorcentaje {
    + <<create>> DescuentoPorcentaje(double)
    + calcularDescuento(Compra) : double
  }
}
ReglaDescuento <|.. DescuentoMontoFijo
ReglaDescuento <|.. DescuentoPorCantidad
ReglaDescuento <|.. DescuentoPorcentaje
CalculadorPrecio ..> Compra
CalculadorPrecio ..> ReglaDescuento
DescuentoMontoFijo ..> Compra
DescuentoPorCantidad ..> Compra
DescuentoPorcentaje ..> Compra
ReglaDescuento ..> Compra
```

## Especificación

1. `Compra` (clase):
   - `Compra(double montoBase, int cantidadUnidades)`
   - Validaciones: `montoBase >= 0`, `cantidadUnidades > 0`.
   - Getters: `montoBase()`, `cantidadUnidades()`.

2. `ReglaDescuento` (interfaz):
   - `double calcularDescuento(Compra compra)`: devuelve el monto a descontar (>= 0).

3. Implementaciones:
   - `DescuentoPorcentaje(double porcentaje)`: `porcentaje` entre `0` y `100`. Descuenta `montoBase * (porcentaje / 100.0)`.
   - `DescuentoMontoFijo(double monto)`: `monto >= 0`. Descuenta `Math.min(monto, compra.montoBase())`.
   - `DescuentoPorCantidad(int minimoUnidades, double porcentaje)`: si `compra.cantidadUnidades() >= minimoUnidades`, descuenta `montoBase * (porcentaje / 100.0)`, si no `0`.

4. `CalculadorPrecio` (clase):
   - `double precioFinal(Compra compra, List<ReglaDescuento> reglas)`: suma los descuentos de todas las reglas y los resta de `montoBase`, asegurando que el resultado nunca sea menor a `0.0`.
