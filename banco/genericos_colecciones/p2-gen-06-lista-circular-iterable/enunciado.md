# Buffer Circular `BufferFijo<T>` con `Iterable<T>`

Implementá `BufferFijo<T> implements Iterable<T>` en `ar.unrn` con capacidad máxima fija (`capacidad > 0`):
- `void agregar(T elemento)`: agrega el elemento; si el buffer está lleno, sobrescribe el más antiguo.
- `int tamanio()`: cantidad actual de elementos (`<= capacidad`).
- `Iterator<T> iterator()`: recorre los elementos desde el más antiguo al más reciente, lanzando `NoSuchElementException` si no hay más elementos.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class BufferFijo<T> {
    + <<create>> BufferFijo(int)
    + agregar(T) : void
    + tamanio() : int
    + iterator() : Iterator<T>
  }
}
interface Iterable #f4f4f4
Iterable <|.. BufferFijo
```
