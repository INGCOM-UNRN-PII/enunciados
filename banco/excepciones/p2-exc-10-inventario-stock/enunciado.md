# Control de inventario con excepciones de stock

Implementá en el paquete `ar.unrn`:

1. `ProductoNoEncontradoException` (unchecked) y `StockInsuficienteException` (checked, con `disponible()` y `solicitado()`).
2. `Inventario` con:
   - `public void agregar(String sku, int cantidad)` (`sku` no nulo/blanco, `cantidad > 0`; suma al stock existente).
   - `public void descontar(String sku, int cantidad) throws StockInsuficienteException` (`cantidad > 0`; si `sku` no existe -> `ProductoNoEncontradoException`; si `cantidad > disponible` -> `StockInsuficienteException`).
   - `public int stockDe(String sku)` (si no existe -> `ProductoNoEncontradoException`).

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class Inventario {
    + agregar(String, int) : void
    + descontar(String, int) : void
    + stockDe(String) : int
  }
  class ProductoNoEncontradoException <<exception>>
  class StockInsuficienteException <<exception>>
}
class Exception #f4f4f4
class RuntimeException #f4f4f4
Exception <|-- StockInsuficienteException
RuntimeException <|-- ProductoNoEncontradoException
```
