# Specification — Filtros combinables de productos

Implementá el patrón **Specification** en `ar.unrn` para componer reglas de filtrado (`and`, `or`, `not`) sobre productos de un catálogo.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface Especificacion<T> {
    + cumple(T) : boolean
    + and(Especificacion<T>) : Especificacion<T>
    + or(Especificacion<T>) : Especificacion<T>
    + not() : Especificacion<T>
  }
  class BuscadorProductos {
    + filtrar(List<Producto>, Especificacion<Producto>) : List<Producto>
  }
  class ConStockDisponible {
    + cumple(Producto) : boolean
  }
  class PorCategoria {
    + <<create>> PorCategoria(String)
    + cumple(Producto) : boolean
  }
  class PrecioMaximo {
    + <<create>> PrecioMaximo(double)
    + cumple(Producto) : boolean
  }
  class Producto <<record>>
}
Especificacion <|.. ConStockDisponible
Especificacion <|.. PorCategoria
Especificacion <|.. PrecioMaximo
BuscadorProductos ..> Especificacion
BuscadorProductos ..> Producto
ConStockDisponible ..> Producto
PorCategoria ..> Producto
PrecioMaximo ..> Producto
```

## Especificación

1. `Producto` (record): `(String nombre, String categoria, double precio, int stock)`.
2. `Especificacion<T>` (interfaz funcional):
   - `boolean cumple(T candidato)`
   - Métodos default: `and(Especificacion<T> otra)`, `or(Especificacion<T> otra)`, `not()`.
3. Especificaciones concretas:
   - `PorCategoria(String categoria)`
   - `PrecioMaximo(double maximo)`
   - `ConStockDisponible()` (stock > 0)
4. `BuscadorProductos`:
   - `List<Producto> filtrar(List<Producto> productos, Especificacion<Producto> spec)`
