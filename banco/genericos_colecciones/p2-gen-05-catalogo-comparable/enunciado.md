# Catálogo Ordenable

Implementá `Producto` (`Comparable<Producto>` por `codigo` ascendente) y `Catalogo` en `ar.unrn`:
- `Producto(String codigo, String nombre, double precio)`: `codigo` y `nombre` obligatorios, `precio > 0`.
- `Catalogo`:
  - `void agregar(Producto p)`
  - `List<Producto> ordenadosPorCodigo()` (orden natural)
  - `List<Producto> ordenadosPorPrecioAscLuegoNombre()` (usando `Comparator`)

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class Catalogo {
    + agregar(Producto) : void
    + ordenadosPorCodigo() : List<Producto>
    + ordenadosPorPrecioAscLuegoNombre() : List<Producto>
  }
  class Producto <<record>> {
    + compareTo(Producto) : int
  }
}
interface Comparable #f4f4f4
Comparable <|.. Producto
Catalogo ..> Producto
```
