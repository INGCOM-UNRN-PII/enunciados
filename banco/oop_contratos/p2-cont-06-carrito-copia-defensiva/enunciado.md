# Orden de Compra con Copias Defensivas

Implementá `ItemOrden` y `OrdenCompra` en `ar.unrn` protegiendo la lista interna de ítems contra mutaciones externas.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class ItemOrden <<record>> {
    + subtotalCentavos() : long
  }
  class OrdenCompra {
    + <<create>> OrdenCompra(List<ItemOrden>)
    + items() : List<ItemOrden>
    + totalCentavos() : long
  }
}
OrdenCompra ..> ItemOrden
```

## Especificación
- `ItemOrden(String producto, int cantidad, long precioUnitarioCentavos)`:
  - `producto` no nulo/vacío, `cantidad > 0`, `precioUnitarioCentavos > 0`.
  - `long subtotalCentavos()`.
- `OrdenCompra(List<ItemOrden> items)`:
  - `items` no nulo y no vacío (si está vacío, `IllegalArgumentException`).
  - Debe realizar **copia defensiva** al construir y devolver una vista inmutable en `items()`.
  - `long totalCentavos()`.
