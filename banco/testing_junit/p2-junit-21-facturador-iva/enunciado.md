# Calculador de factura con IVA por categoría y medio de pago

Implementá en el paquete `ar.unrn`:

1. Enum `CategoriaProducto`: `ALIMENTOS` (IVA 10.5%), `ELECTRONICA` (IVA 21%), `LIBROS` (IVA 0%).
2. Enum `MedioPago`: `EFECTIVO` (-5% sobre total con IVA), `DEBITO` (0%), `CREDITO` (+10% sobre total con IVA).
3. `CalculadorFactura`:
   - `public double calcularTotal(double neto, CategoriaProducto categoria, MedioPago medioPago)`:
     - Si `neto <= 0` o algún enum es `null`, lanza `IllegalArgumentException`.
     - Primero aplica el IVA de la categoría al `neto`, y sobre ese monto aplica el ajuste del medio de pago.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class CalculadorFactura {
    + calcularTotal(double, CategoriaProducto, MedioPago) : double
  }
  enum CategoriaProducto {
    ALIMENTOS
    ELECTRONICA
    LIBROS
  }
  enum MedioPago {
    EFECTIVO
    DEBITO
    CREDITO
  }
}
CalculadorFactura ..> CategoriaProducto
CalculadorFactura ..> MedioPago
```
